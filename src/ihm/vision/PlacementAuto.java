package src.ihm.vision;

import static src.ihm.vision.ConstantesVision.ECART_MIN;
import static src.ihm.vision.ConstantesVision.ECART_X;
import static src.ihm.vision.ConstantesVision.ECART_Y;
import static src.ihm.vision.ConstantesVision.MARGE;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class PlacementAuto
{
	private static final int NB_PASSES = 4;

	private PlacementAuto()
	{
	}


	public static boolean estMalPlace( List<Rectangle> lstRect )
	{
		List<Rectangle> lstTries = new ArrayList<Rectangle>( lstRect );
		Collections.sort( lstTries, new TriParX() );

		for ( int i = 0; i < lstTries.size(); i++ )
		{
			Rectangle zone = new Rectangle( lstTries.get( i ) );
			zone.grow( ECART_MIN, ECART_MIN );

			for ( int j = i + 1; j < lstTries.size() && lstTries.get( j ).x < zone.x + zone.width; j++ )
				if ( zone.intersects( lstTries.get( j ) ) )
					return true;
		}

		return false;
	}


	public static List<Point> calculer( List<Dimension> lstTailles, List<int[]> lstHierarchie, List<int[]> lstAutres, int largeurVisible )
	{
		int n = lstTailles.size();

		List<List<Integer>> meres = PlacementAuto.listesVides( n );
		List<List<Integer>> filles = PlacementAuto.listesVides( n );
		List<List<Integer>> voisins = PlacementAuto.listesVides( n );

		for ( int[] lien : lstHierarchie )
		{
			if ( lien[0] == lien[1] )
				continue;

			meres.get( lien[0] ).add( lien[1] );
			filles.get( lien[1] ).add( lien[0] );
			voisins.get( lien[0] ).add( lien[1] );
			voisins.get( lien[1] ).add( lien[0] );
		}

		for ( int[] lien : lstAutres )
		{
			if ( lien[0] == lien[1] )
				continue;

			voisins.get( lien[0] ).add( lien[1] );
			voisins.get( lien[1] ).add( lien[0] );
		}

		double surface = 0;
		for ( Dimension d : lstTailles )
			surface += (double) (d.width + ECART_X) * (d.height + ECART_Y);

		int largeurMax = Math.max( largeurVisible - 2 * MARGE, (int) Math.sqrt( surface * 1.6 ) );

		int[] niveaux = PlacementAuto.niveauxHierarchie( meres, filles );

		List<Groupe> lstGroupes = new ArrayList<Groupe>();
		boolean[] vus = new boolean[n];

		for ( int i = 0; i < n; i++ )
		{
			if ( vus[i] )
				continue;

			List<Integer> membres = PlacementAuto.composante( i, voisins, vus );
			PlacementAuto.completerNiveaux( membres, voisins, niveaux );
			List<List<Integer>> couches = PlacementAuto.ordonner( membres, voisins, niveaux );

			lstGroupes.add( PlacementAuto.disposerGroupe( couches, lstTailles, largeurMax ) );
		}

		return PlacementAuto.assembler( lstGroupes, n, largeurMax );
	}


	private static List<List<Integer>> listesVides( int n )
	{
		List<List<Integer>> listes = new ArrayList<List<Integer>>( n );
		for ( int i = 0; i < n; i++ )
			listes.add( new ArrayList<Integer>() );

		return listes;
	}


	private static int[] niveauxHierarchie( List<List<Integer>> meres, List<List<Integer>> filles )
	{
		int n = meres.size();
		int[] niveaux = new int[n];
		int[] attente = new int[n];
		boolean[] traite = new boolean[n];
		List<Integer> file = new ArrayList<Integer>();

		for ( int i = 0; i < n; i++ )
		{
			attente[i] = meres.get( i ).size();
			niveaux[i] = (meres.get( i ).isEmpty() && filles.get( i ).isEmpty()) ? -1 : 0;
			if ( attente[i] == 0 )
			{
				file.add( i );
				traite[i] = true;
			}
		}

		int tete = 0;
		int suivant = 0;
		while ( tete < n )
		{
			if ( tete == file.size() )
			{
				while ( traite[suivant] )
					suivant++;

				file.add( suivant );
				traite[suivant] = true;
			}

			int mere = file.get( tete++ );
			for ( int fille : filles.get( mere ) )
			{
				if ( traite[fille] )
					continue;

				niveaux[fille] = Math.max( niveaux[fille], niveaux[mere] + 1 );
				if ( --attente[fille] == 0 )
				{
					file.add( fille );
					traite[fille] = true;
				}
			}
		}

		return niveaux;
	}


	private static List<Integer> composante( int depart, List<List<Integer>> voisins, boolean[] vus )
	{
		List<Integer> membres = new ArrayList<Integer>();
		membres.add( depart );
		vus[depart] = true;

		for ( int tete = 0; tete < membres.size(); tete++ )
			for ( int v : voisins.get( membres.get( tete ) ) )
				if ( !vus[v] )
				{
					vus[v] = true;
					membres.add( v );
				}

		return membres;
	}


	private static void completerNiveaux( List<Integer> membres, List<List<Integer>> voisins, int[] niveaux )
	{
		List<Integer> file = new ArrayList<Integer>();
		for ( int i : membres )
			if ( niveaux[i] >= 0 )
				file.add( i );

		boolean sansHierarchie = file.isEmpty();
		if ( sansHierarchie )
		{
			int centre = membres.get( 0 );
			for ( int i : membres )
				if ( voisins.get( i ).size() > voisins.get( centre ).size() )
					centre = i;

			niveaux[centre] = 0;
			file.add( centre );
		}

		for ( int tete = 0; tete < file.size(); tete++ )
		{
			int i = file.get( tete );
			for ( int v : voisins.get( i ) )
				if ( niveaux[v] < 0 )
				{
					niveaux[v] = sansHierarchie ? niveaux[i] + 1 : niveaux[i];
					file.add( v );
				}
		}
	}


	private static List<List<Integer>> ordonner( List<Integer> membres, List<List<Integer>> voisins, int[] niveaux )
	{
		List<List<Integer>> couches = new ArrayList<List<Integer>>();
		for ( int i : membres )
		{
			while ( couches.size() <= niveaux[i] )
				couches.add( new ArrayList<Integer>() );

			couches.get( niveaux[i] ).add( i );
		}

		double[] rang = new double[niveaux.length];
		for ( List<Integer> couche : couches )
			PlacementAuto.noterRangs( couche, rang );

		double[] barycentre = new double[niveaux.length];
		for ( int passe = 0; passe < NB_PASSES; passe++ )
		{
			boolean descente = passe % 2 == 0;
			for ( int k = 1; k < couches.size(); k++ )
			{
				int niveau = descente ? k : couches.size() - 1 - k;
				int reference = descente ? niveau - 1 : niveau + 1;
				List<Integer> couche = couches.get( niveau );

				for ( int i : couche )
				{
					double somme = 0;
					int nb = 0;
					for ( int v : voisins.get( i ) )
						if ( niveaux[v] == reference )
						{
							somme += rang[v];
							nb++;
						}

					barycentre[i] = nb == 0 ? rang[i] : somme / nb;
				}

				Collections.sort( couche, new TriParValeur( barycentre ) );
				PlacementAuto.noterRangs( couche, rang );
			}
		}

		return couches;
	}


	private static void noterRangs( List<Integer> couche, double[] rang )
	{
		for ( int k = 0; k < couche.size(); k++ )
			rang[couche.get( k )] = (k + 0.5) / couche.size();
	}


	private static Groupe disposerGroupe( List<List<Integer>> couches, List<Dimension> lstTailles, int largeurMax )
	{
		List<List<Integer>> rangees = new ArrayList<List<Integer>>();
		List<Integer> largeurs = new ArrayList<Integer>();
		Groupe groupe = new Groupe();

		for ( List<Integer> couche : couches )
		{
			List<Integer> rangee = new ArrayList<Integer>();
			int largeur = 0;

			for ( int i : couche )
			{
				int w = lstTailles.get( i ).width;
				if ( !rangee.isEmpty() && largeur + ECART_X + w > largeurMax )
				{
					rangees.add( rangee );
					largeurs.add( largeur );
					rangee = new ArrayList<Integer>();
					largeur = 0;
				}

				largeur += rangee.isEmpty() ? w : ECART_X + w;
				rangee.add( i );
			}

			if ( !rangee.isEmpty() )
			{
				rangees.add( rangee );
				largeurs.add( largeur );
			}
		}

		for ( int largeur : largeurs )
			groupe.largeur = Math.max( groupe.largeur, largeur );

		int y = 0;
		for ( int r = 0; r < rangees.size(); r++ )
		{
			int x = (groupe.largeur - largeurs.get( r )) / 2;
			int hauteurRangee = 0;

			for ( int i : rangees.get( r ) )
			{
				groupe.membres.add( i );
				groupe.positions.add( new Point( x, y ) );
				x += lstTailles.get( i ).width + ECART_X;
				hauteurRangee = Math.max( hauteurRangee, lstTailles.get( i ).height );
			}

			y += hauteurRangee + ECART_Y;
		}

		groupe.hauteur = y - ECART_Y;

		return groupe;
	}


	private static List<Point> assembler( List<Groupe> lstGroupes, int n, int largeurMax )
	{
		Collections.sort( lstGroupes, new TriParHauteur() );

		Point[] positions = new Point[n];
		int x = 0;
		int y = 0;
		int hauteurLigne = 0;

		for ( Groupe g : lstGroupes )
		{
			if ( x > 0 && x + g.largeur > largeurMax )
			{
				x = 0;
				y += hauteurLigne + ECART_Y;
				hauteurLigne = 0;
			}

			for ( int k = 0; k < g.membres.size(); k++ )
			{
				Point p = g.positions.get( k );
				positions[g.membres.get( k )] = new Point( MARGE + x + p.x, MARGE + y + p.y );
			}

			x += g.largeur + ECART_X;
			hauteurLigne = Math.max( hauteurLigne, g.hauteur );
		}

		List<Point> resultat = new ArrayList<Point>( n );
		Collections.addAll( resultat, positions );

		return resultat;
	}


	private static class Groupe
	{
		private final List<Integer>	membres		= new ArrayList<Integer>();
		private final List<Point>	positions	= new ArrayList<Point>();
		private int					largeur;
		private int					hauteur;
	}

	private static class TriParX implements Comparator<Rectangle>
	{
		public int compare( Rectangle a, Rectangle b )
		{
			return Integer.compare( a.x, b.x );
		}
	}

	private static class TriParValeur implements Comparator<Integer>
	{
		private final double[] valeurs;

		public TriParValeur(double[] valeurs)
		{
			this.valeurs = valeurs;
		}


		public int compare( Integer a, Integer b )
		{
			return Double.compare( this.valeurs[a], this.valeurs[b] );
		}
	}

	private static class TriParHauteur implements Comparator<Groupe>
	{
		public int compare( Groupe a, Groupe b )
		{
			return Integer.compare( b.hauteur, a.hauteur );
		}
	}
}
