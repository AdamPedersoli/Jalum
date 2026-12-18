package src;

import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

import src.ihm.Frame;
import src.ihm.vision.PanelVision;
import src.metier.Attribut;
import src.metier.Classe;
import src.metier.ConstanteEnum;
import src.metier.Constructeur;
import src.metier.Methode;
import src.metier.Portee;
import src.metier.Projet;
import src.metier.Relation;
import src.metier.Variable;
import src.xml.EcritureXML;
import src.xml.LectureXML;

public class Controleur
{
	private Frame						frame;
	private LectureXML					lectureXML;
	private EcritureXML					ecritureXML;
	private Projet						projet;
	private int							idxClasseSelectionnee;
	private Map<Attribut, String>		multsSourceAssoc;
	private Map<Attribut, Character>	sensAssoc;

	public Controleur()
	{
		this.lectureXML = new LectureXML();
		this.ecritureXML = new EcritureXML();
		this.projet = new Projet( null );
		this.idxClasseSelectionnee = -1;
		this.multsSourceAssoc = new IdentityHashMap<Attribut, String>();
		this.sensAssoc = new IdentityHashMap<Attribut, Character>();
		this.frame = new Frame( this );
	}


	public void exporter( File path ) throws IOException
	{
		PanelVision panelVision = frame.getPanelVision();
		int padding = 20;

		Point coordDeb = new Point( panelVision.getWidth(), panelVision.getHeight() );
		Point coordFin = new Point( 0, 0 );

		for ( int cpt = 0; cpt < panelVision.getSizeBloc(); cpt++ )
		{
			int x = panelVision.getXBloc( cpt );
			int y = panelVision.getYBloc( cpt );
			int xFin = x + panelVision.getWidth( cpt );
			int yFin = y + panelVision.getHeight( cpt );

			if ( coordDeb.getX() > x )
				coordDeb.setLocation( x, coordDeb.getY() );

			if ( coordDeb.getY() > y )
				coordDeb.setLocation( coordDeb.getX(), y );

			if ( coordFin.getX() < xFin )
				coordFin.setLocation( xFin, coordFin.getY() );

			if ( coordFin.getY() < yFin )
				coordFin.setLocation( coordFin.getX(), yFin );
		}

		coordDeb.setLocation( coordDeb.getX() - padding, coordDeb.getY() - padding );
		coordFin.setLocation( coordFin.getX() + padding, coordFin.getY() + padding );

		int largeur = (int) (coordFin.getX() - coordDeb.getX());
		int hauteur = (int) (coordFin.getY() - coordDeb.getY());

		if ( largeur <= 0 || hauteur <= 0 )
		{
			throw new IOException( "Zone d'exportation invalide (largeur=" + largeur + ", hauteur=" + hauteur + ")" );
		}

		BufferedImage image = new BufferedImage( largeur, hauteur, BufferedImage.TYPE_INT_RGB );

		Graphics2D g2d = image.createGraphics();
		g2d.translate( -coordDeb.getX(), -coordDeb.getY() );
		panelVision.printAll( g2d );
		g2d.dispose();

		ByteArrayOutputStream donneesImage = new ByteArrayOutputStream();

		for ( int y = 0; y < hauteur; y++ )
		{
			for ( int x = 0; x < largeur; x++ )
			{
				int pixel = image.getRGB( x, y );

				donneesImage.write( (pixel >> 16) & 0xFF );
				donneesImage.write( (pixel >> 8) & 0xFF );
				donneesImage.write( pixel & 0xFF );
			}
		}

		byte[] pixels = donneesImage.toByteArray();

		String contenu = "q\n" + largeur + " 0 0 " + hauteur + " 0 0 cm\n" + "/Image1 Do\n" + "Q\n";

		byte[] contenuBytes = contenu.getBytes( StandardCharsets.US_ASCII );
		ByteArrayOutputStream pdf = new ByteArrayOutputStream();
		int[] positions = new int[6];

		ecrire( pdf, "%PDF-1.4\n" );

		// Objet 1 : Catalog
		positions[1] = pdf.size();
		ecrire( pdf, "1 0 obj\n" );
		ecrire( pdf, "<< /Type /Catalog /Pages 2 0 R >>\n" );
		ecrire( pdf, "endobj\n" );

		// Objet 2 : Pages
		positions[2] = pdf.size();
		ecrire( pdf, "2 0 obj\n" );
		ecrire( pdf, "<< /Type /Pages /Kids [3 0 R] /Count 1 >>\n" );
		ecrire( pdf, "endobj\n" );

		// Objet 3 : Page
		positions[3] = pdf.size();
		ecrire( pdf, "3 0 obj\n" );
		ecrire( pdf, "<< /Type /Page /Parent 2 0 R\n" );
		ecrire( pdf, "/MediaBox [0 0 " + largeur + " " + hauteur + "]\n" );
		ecrire( pdf, "/Resources << /XObject << /Image1 5 0 R >> >>\n" );
		ecrire( pdf, "/Contents 4 0 R >>\n" );
		ecrire( pdf, "endobj\n" );

		// Objet 4 : Content
		positions[4] = pdf.size();
		ecrire( pdf, "4 0 obj\n" );
		ecrire( pdf, "<< /Length " + contenuBytes.length + " >>\n" );
		ecrire( pdf, "stream\n" );
		pdf.write( contenuBytes );
		ecrire( pdf, "endstream\n" );
		ecrire( pdf, "endobj\n" );

		// Objet 5 : Image
		positions[5] = pdf.size();
		ecrire( pdf, "5 0 obj\n" );
		ecrire( pdf, "<< /Type /XObject\n" );
		ecrire( pdf, "/Subtype /Image\n" );
		ecrire( pdf, "/Width " + largeur + "\n" );
		ecrire( pdf, "/Height " + hauteur + "\n" );
		ecrire( pdf, "/ColorSpace /DeviceRGB\n" );
		ecrire( pdf, "/BitsPerComponent 8\n" );
		ecrire( pdf, "/Length " + pixels.length + " >>\n" );
		ecrire( pdf, "stream\n" );
		pdf.write( pixels );
		ecrire( pdf, "\nendstream\n" );
		ecrire( pdf, "endobj\n" );

		// Table xref
		int positionXref = pdf.size();

		ecrire( pdf, "xref\n" );
		ecrire( pdf, "0 6\n" );
		ecrire( pdf, "0000000000 65535 f \n" );

		for ( int i = 1; i <= 5; i++ )
		{
			ecrire( pdf, String.format( "%010d 00000 n \n", positions[i] ) );
		}

		// Trailer
		ecrire( pdf, "trailer\n" );
		ecrire( pdf, "<< /Size 6 /Root 1 0 R >>\n" );
		ecrire( pdf, "startxref\n" );
		ecrire( pdf, positionXref + "\n" );
		ecrire( pdf, "%%EOF" );

		try (FileOutputStream fichier = new FileOutputStream( path ))
		{
			pdf.writeTo( fichier );
		}
	}


	private static void ecrire( ByteArrayOutputStream flux, String texte ) throws IOException
	{
		flux.write( texte.getBytes( StandardCharsets.US_ASCII ) );
	}


	/*--------------------------*/
	/* Gestion des fichiers XML */
	/*--------------------------*/
	public void scannerFichier( File path )
	{
		if ( path == null || !path.isFile() || !path.getName().toLowerCase().endsWith( ".xml" ) )
			return;

		Projet projetCharge = this.lectureXML.scannerFichier( path );
		if ( projetCharge == null )
			return;

		this.projet = projetCharge;
		this.idxClasseSelectionnee = -1;
		this.multsSourceAssoc.clear();
		this.sensAssoc.clear();

		this.rafraichirVueComplete( path.getName() );

		if ( this.projet.getNbClasses() > 0 )
			this.selectionnerClasse( 0 );
		else
			this.frame.viderConfiguration();
	}


	public void enregistrer()
	{
		if ( this.projet == null || this.projet.getPath() == null )
			return;

		this.enregistrerSous( this.projet.getPath() );
	}


	public void enregistrerSous( File path )
	{
		if ( this.projet == null || path == null )
			return;

		if ( !path.getName().toLowerCase().endsWith( ".xml" ) )
			path = new File( path.getAbsolutePath() + ".xml" );

		if ( this.ecritureXML.ecrireFichier( this.projet, path ) )
			this.projet.setPath( path );
	}


	public void changerChoixLiaisons()
	{
		this.frame.changerChoixLiaisons();
	}


	public void disposerAutomatiquement()
	{
		this.frame.disposerVision( this.liensParAttributs() );
		this.frame.majTailleVision();
	}


	/*-------------------------*/
	/* Sélection & Synchronie */
	/*-------------------------*/
	public void selectionnerClasse( int idxClasse )
	{
		if ( this.projet == null || idxClasse < 0 || idxClasse >= this.projet.getNbClasses() )
			return;

		this.idxClasseSelectionnee = idxClasse;

		this.frame.selectionnerClasseVision( idxClasse );
		this.frame.selectionnerClasseInformation( idxClasse );
		this.chargerClasseConfiguration( this.projet.getClasse( idxClasse ) );
	}


	private Classe getClasseSelectionnee()
	{
		if ( this.projet == null )
			return null;

		return this.projet.getClasse( this.idxClasseSelectionnee );
	}


	private void chargerClasseConfiguration( Classe classe )
	{
		if ( classe == null )
		{
			this.frame.viderConfiguration();
			return;
		}

		char visClasse = (classe.getVisibilite() != null) ? classe.getVisibilite().getVisibilite() : '+';
		this.frame.chargerClasseConfiguration( classe.getNom(), this.determinerDeclaration( classe ), visClasse, classe.getStereotypes(),
			classe.getProprietes() );

		for ( Attribut attribut : classe.getLstAttributs() )
		{
			char vis = (attribut.getVisibilite() != null) ? attribut.getVisibilite().getVisibilite() : '-';
			this.frame.ajouterAttributConfiguration( vis, attribut.getNom(), attribut.getType(), attribut.getStereotypes(), attribut.getProprietes() );
		}

		for ( Methode methode : classe.getLstMethodes() )
		{
			char vis = (methode.getVisibilite() != null) ? methode.getVisibilite().getVisibilite() : '+';
			List<String> nomsParams = new ArrayList<String>();
			List<String> typesParams = new ArrayList<String>();

			if ( methode.getLstParametres() != null )
			{
				for ( Variable param : methode.getLstParametres() )
				{
					nomsParams.add( param.getNom() );
					typesParams.add( param.getType() );
				}
			}

			this.frame.ajouterMethodeConfiguration( vis, methode.getNom(), methode.getStereotypes(), methode.getProprietes(), nomsParams, typesParams );
		}

		for ( Constructeur constructeur : classe.getLstConstructeurs() )
		{
			char vis = (constructeur.getVisibilite() != null) ? constructeur.getVisibilite().getVisibilite() : '+';
			List<String> nomsParams = new ArrayList<String>();
			List<String> typesParams = new ArrayList<String>();

			if ( constructeur.getLstParametres() != null )
			{
				for ( Variable param : constructeur.getLstParametres() )
				{
					nomsParams.add( param.getNom() );
					typesParams.add( param.getType() );
				}
			}

			this.frame.ajouterConstructeurConfiguration( vis, constructeur.getNom(), nomsParams, typesParams );
		}

		for ( ConstanteEnum constante : classe.getLstConstantesEnum() )
		{
			this.frame.ajouterConstanteEnumConfiguration( constante.getNom(), constante.getLstParametres() );
		}
	}


	private String determinerDeclaration( Classe classe )
	{
		String stereotype = classe.getStereotypePrincipal();
		if ( stereotype != null )
		{
			if ( stereotype.equalsIgnoreCase( "interface" ) )
				return "Interface";
			if ( stereotype.equalsIgnoreCase( "enum" ) || stereotype.equalsIgnoreCase( "enumeration" ) )
				return "Enumération";
		}

		if ( classe.estAbstraite() )
			return "Classe abstraite";

		return "Classe";
	}


	private Attribut trouverAttributInverse( Classe cible, String nomSource, Map<Attribut, Boolean> dejaTraites )
	{
		if ( cible == null || nomSource == null )
			return null;

		for ( Attribut attr : cible.getLstAttributs() )
			if ( !dejaTraites.containsKey( attr ) && nomSource.equals( attr.getType() ) )
				return attr;

		return null;
	}


	private void rafraichirVueComplete( String nomFichierFallback )
	{
		this.rafraichirVision();

		List<String> lstNomsClasses = new ArrayList<String>();
		for ( Classe c : this.projet.getClasses() )
			lstNomsClasses.add( c.getNom() );

		String nomProjet = this.projet.getNom();
		if ( nomProjet == null || nomProjet.isBlank() )
			nomProjet = nomFichierFallback;

		this.frame.majProjetInformation( nomProjet, lstNomsClasses );
		this.chargerRelationsInformation();
	}


	private void rafraichirVision()
	{
		this.frame.viderVision();

		List<Classe> lstClasses = this.projet.getClasses();

		for ( Classe c : lstClasses )
		{
			this.frame.addClasseVision( c.getNom(), c.getStereotypes(), c.getProprietes(), c.estAbstraite(), c.getPosX(), c.getPosY(),
				this.formaterConstantes( c ), this.formaterAttributs( c ), this.formaterConstructeurs( c ), this.formaterMethodes( c ) );
		}

		Map<Attribut, Boolean> dejaTraites = new IdentityHashMap<Attribut, Boolean>();

		for ( int idxSource = 0; idxSource < lstClasses.size(); idxSource++ )
		{
			Classe c = lstClasses.get( idxSource );

			for ( Classe mere : c.getLstHeritages() )
			{
				int idxCible = this.projet.getIndexClasse( mere );
				if ( idxCible != -1 )
					this.frame.addLiaisonVision( idxSource, idxCible, Relation.HERITAGE.getRelation(), null, null, null, '>' );
			}

			for ( Classe inter : c.getLstImplementations() )
			{
				int idxCible = this.projet.getIndexClasse( inter );
				if ( idxCible != -1 )
					this.frame.addLiaisonVision( idxSource, idxCible, Relation.IMPLEMENTATION.getRelation(), null, null, null, '>' );
			}

			for ( Attribut a : c.getLstAttributs() )
			{
				if ( dejaTraites.containsKey( a ) )
					continue;

				Classe cible = this.trouverClasseParNom( a.getType() );
				int idxCible = this.projet.getIndexClasse( cible );
				if ( cible == null || cible == c || idxCible == -1 )
					continue;

				Attribut inverse = this.trouverAttributInverse( cible, c.getNom(), dejaTraites );

				char sensParDefaut = (inverse != null) ? '-' : '>';
				char sens = this.sensAssoc.getOrDefault( a, sensParDefaut );

				String multSource = this.multsSourceAssoc.get( a );
				if ( (multSource == null || multSource.isBlank()) && inverse != null )
					multSource = inverse.getMultiplicite();

				dejaTraites.put( a, Boolean.TRUE );
				if ( inverse != null )
					dejaTraites.put( inverse, Boolean.TRUE );

				this.frame.addLiaisonVision( idxSource, idxCible, Relation.ASSOCIATION.getRelation(), multSource, a.getMultiplicite(),
					this.formaterRole( a.getNom() ), sens );
			}
		}

		this.frame.disposerVision( this.liensParAttributs() );
		this.frame.majTailleVision();

		if ( this.idxClasseSelectionnee >= 0 && this.idxClasseSelectionnee < lstClasses.size() )
			this.frame.selectionnerClasseVision( this.idxClasseSelectionnee );
	}


	private void chargerRelationsInformation()
	{
		List<String[]> heritages = new ArrayList<String[]>();
		List<String[]> implementations = new ArrayList<String[]>();
		List<String[]> associations = new ArrayList<String[]>();

		Map<Attribut, Boolean> dejaTraites = new IdentityHashMap<Attribut, Boolean>();

		for ( Classe c : this.projet.getClasses() )
		{
			for ( Classe mere : c.getLstHeritages() )
				if ( this.projet.getIndexClasse( mere ) != -1 )
					heritages.add( new String[] {
						c.getNom(),
						mere.getNom() } );

			for ( Classe inter : c.getLstImplementations() )
				if ( this.projet.getIndexClasse( inter ) != -1 )
					implementations.add( new String[] {
						c.getNom(),
						inter.getNom() } );

			for ( Attribut a : c.getLstAttributs() )
			{
				if ( dejaTraites.containsKey( a ) )
					continue;

				Classe cible = this.trouverClasseParNom( a.getType() );
				if ( cible == null || cible == c )
					continue;

				Attribut inverse = this.trouverAttributInverse( cible, c.getNom(), dejaTraites );

				char sensParDefaut = (inverse != null) ? '-' : '>';
				char sens = this.sensAssoc.getOrDefault( a, sensParDefaut );

				String multSource = this.multsSourceAssoc.get( a );
				if ( (multSource == null || multSource.isBlank()) && inverse != null )
					multSource = inverse.getMultiplicite();

				dejaTraites.put( a, Boolean.TRUE );
				if ( inverse != null )
					dejaTraites.put( inverse, Boolean.TRUE );

				associations.add( new String[] {
					c.getNom(),
					cible.getNom(),
					a.getMultiplicite(),
					multSource,
					String.valueOf( sens ) } );
			}
		}

		this.frame.chargerRelationsInformation( heritages, implementations, associations );
	}


	private void majCompteursRelationsInformation()
	{
		int nbHeritages = 0;
		int nbImplementations = 0;
		int nbAssociations = 0;

		Map<Attribut, Boolean> dejaTraites = new IdentityHashMap<Attribut, Boolean>();

		for ( Classe c : this.projet.getClasses() )
		{
			for ( Classe mere : c.getLstHeritages() )
				if ( this.projet.getIndexClasse( mere ) != -1 )
					nbHeritages++;

			for ( Classe inter : c.getLstImplementations() )
				if ( this.projet.getIndexClasse( inter ) != -1 )
					nbImplementations++;

			for ( Attribut a : c.getLstAttributs() )
			{
				if ( dejaTraites.containsKey( a ) )
					continue;

				Classe cible = this.trouverClasseParNom( a.getType() );
				if ( cible != null && cible != c )
				{
					Attribut inverse = this.trouverAttributInverse( cible, c.getNom(), dejaTraites );
					dejaTraites.put( a, Boolean.TRUE );
					if ( inverse != null )
						dejaTraites.put( inverse, Boolean.TRUE );

					nbAssociations++;
				}
			}
		}

		this.frame.majRelationsInformation( nbHeritages, nbImplementations, nbAssociations );
	}


	/** Paires de classes liées par le type d'un attribut : sert uniquement au placement. */
	private List<int[]> liensParAttributs()
	{
		Map<String, Integer> indexParNom = new HashMap<String, Integer>();
		for ( int i = 0; i < this.projet.getNbClasses(); i++ )
			indexParNom.put( this.projet.getClasse( i ).getNom(), i );

		List<int[]> lstLiens = new ArrayList<int[]>();
		for ( int i = 0; i < this.projet.getNbClasses(); i++ )
			for ( Attribut a : this.projet.getClasse( i ).getLstAttributs() )
			{
				if ( a.getType() == null )
					continue;

				// "List<Etudiant>" ou "Etudiant[]" désignent aussi Etudiant
				for ( String mot : a.getType().split( "[<>\\[\\], ]+" ) )
					if ( indexParNom.containsKey( mot ) )
						lstLiens.add( new int[] {
							i,
							indexParNom.get( mot ) } );
			}

		return lstLiens;
	}


	private Classe trouverClasseParNom( String nom )
	{
		if ( this.projet == null || nom == null )
			return null;

		for ( Classe c : this.projet.getClasses() )
			if ( nom.equals( c.getNom() ) )
				return c;

		return null;
	}


	public void majRelations( char typeRelation, List<String> sources, List<String> cibles, List<String> multsSource, List<String> multsCible,
		List<Character> sens )
	{
		if ( this.projet == null || (typeRelation != 'H' && typeRelation != 'I' && typeRelation != 'A') )
			return;

		if ( typeRelation == 'H' || typeRelation == 'I' )
		{
			for ( Classe c : this.projet.getClasses() )
			{
				if ( typeRelation == 'H' )
					c.getLstHeritages().clear();
				else
					c.getLstImplementations().clear();
			}

			if ( sources != null && cibles != null )
			{
				int taille = Math.min( sources.size(), cibles.size() );
				for ( int i = 0; i < taille; i++ )
				{
					Classe source = this.trouverClasseParNom( sources.get( i ) );
					Classe cible = this.trouverClasseParNom( cibles.get( i ) );

					if ( source == null || cible == null || source == cible )
						continue;

					if ( typeRelation == 'H' && !source.getLstHeritages().contains( cible ) )
						source.getLstHeritages().add( cible );
					else if ( typeRelation == 'I' && !source.getLstImplementations().contains( cible ) )
						source.getLstImplementations().add( cible );
				}
			}
		}
		else if ( typeRelation == 'A' && sources != null && cibles != null )
		{
			Map<Attribut, Boolean> attributsDejaTraites = new IdentityHashMap<Attribut, Boolean>();
			int taille = Math.min( sources.size(), cibles.size() );

			for ( int i = 0; i < taille; i++ )
			{
				Classe source = this.trouverClasseParNom( sources.get( i ) );
				Classe cible = this.trouverClasseParNom( cibles.get( i ) );

				if ( source == null || cible == null || source == cible )
					continue;

				String multSource = (multsSource != null && i < multsSource.size()) ? multsSource.get( i ) : null;
				String multCible = (multsCible != null && i < multsCible.size()) ? multsCible.get( i ) : null;
				char sensVal = (sens != null && i < sens.size() && sens.get( i ) != null) ? sens.get( i ) : '>';

				List<Attribut> attributs = source.getLstAttributs();
				for ( int idxAttr = 0; idxAttr < attributs.size(); idxAttr++ )
				{
					Attribut a = attributs.get( idxAttr );
					if ( !attributsDejaTraites.containsKey( a ) && cible.getNom().equals( a.getType() ) )
					{
						source.setMultipliciteAttribut( idxAttr, multCible );

						Attribut inverse = this.trouverAttributInverse( cible, source.getNom(), attributsDejaTraites );
						if ( inverse != null )
						{
							int idxInverse = cible.getLstAttributs().indexOf( inverse );
							if ( idxInverse != -1 )
								cible.setMultipliciteAttribut( idxInverse, multSource );

							this.multsSourceAssoc.remove( a );
							attributsDejaTraites.put( inverse, Boolean.TRUE );
						}
						else
						{
							if ( multSource != null && !multSource.isBlank() )
								this.multsSourceAssoc.put( a, multSource );
							else
								this.multsSourceAssoc.remove( a );
						}

						this.sensAssoc.put( a, sensVal );
						attributsDejaTraites.put( a, Boolean.TRUE );
						break;
					}
				}
			}
		}

		this.rafraichirVision();
		this.majCompteursRelationsInformation();
	}


	private void rafraichirBlocClasseCourante()
	{
		Classe c = this.getClasseSelectionnee();

		if ( c == null )
			return;

		this.frame.majClasseVision( this.idxClasseSelectionnee, c.getNom(), c.getStereotypes(), c.getProprietes(), c.estAbstraite(),
			this.formaterConstantes( c ), this.formaterAttributs( c ), this.formaterConstructeurs( c ), this.formaterMethodes( c ) );
	}


	private String formaterRole( String nomAttribut )
	{
		if ( nomAttribut == null || nomAttribut.isBlank() )
			return null;

		String propre = nomAttribut.trim();
		return Character.toUpperCase( propre.charAt( 0 ) ) + propre.substring( 1 );
	}


	private List<String> formaterConstantes( Classe c )
	{
		List<String> lst = new ArrayList<String>();
		for ( ConstanteEnum ce : c.getLstConstantesEnum() )
			lst.add( ce.toString() );

		return lst;
	}


	private List<String> formaterAttributs( Classe c )
	{
		List<String> lst = new ArrayList<String>();

		for ( Attribut a : c.getLstAttributs() )
		{
			Classe cible = this.trouverClasseParNom( a.getType() );
			int idxCible = this.projet.getIndexClasse( cible );
			if ( cible != null && cible != c && idxCible != -1 )
				continue;

			String annotations = this.formaterAnnotations( a.getStereotypes(), a.getProprietes() );
			lst.add( a.toString() + annotations );
		}

		return lst;
	}


	private String formaterAnnotations( List<String> stereotypes, List<String> proprietes )
	{
		String resultat = "";

		if ( stereotypes != null && !stereotypes.isEmpty() )
			resultat += " «" + String.join( "» «", stereotypes ) + "»";

		if ( proprietes != null && !proprietes.isEmpty() )
			resultat += " { " + String.join( ", ", proprietes ) + " }";

		return resultat;
	}


	private List<String> formaterConstructeurs( Classe c )
	{
		List<String> lst = new ArrayList<String>();
		for ( Constructeur cst : c.getLstConstructeurs() )
			lst.add( cst.toString() );

		return lst;
	}


	private List<String> formaterMethodes( Classe c )
	{
		List<String> lst = new ArrayList<String>();

		for ( Methode m : c.getLstMethodes() )
		{
			String annotations = this.formaterAnnotations( m.getStereotypes(), m.getProprietes() );
			lst.add( m.toString() + annotations );
		}

		return lst;
	}


	/*--------------------------------*/
	/* Modification de la classe Projet */
	/*--------------------------------*/
	public void setNomProjet( String nom )
	{
		this.projet.setNom( nom );
	}


	/*--------------------------------*/
	/* Modification de la classe Classe */
	/*--------------------------------*/
	public void setPosXClasse( int idxClasse, int posX )
	{
		Classe c = this.projet.getClasse( idxClasse );
		if ( c != null )
			c.setPosX( posX );
	}


	public void setPosYClasse( int idxClasse, int posY )
	{
		Classe c = this.projet.getClasse( idxClasse );
		if ( c != null )
			c.setPosY( posY );
	}


	public void setNomClasse( String nom )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setNom( nom );
		this.frame.setNomClasseInformation( this.idxClasseSelectionnee, nom );
		this.frame.setNomClasseConfiguration( nom );
		this.rafraichirVision();
	}


	public void setVisibiliteClasse( char visibilite )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setVisibilite( visibilite );
		this.rafraichirVision();
	}


	public void addProprieteClasse( String propriete )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.addPropriete( propriete );
		this.rafraichirVision();
	}


	public void setProprieteClasse( int idxPropriete, String propriete )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setPropriete( idxPropriete, propriete );
		this.rafraichirVision();
	}


	public void removeProprieteClasse( String propriete )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.removePropriete( propriete );
		this.rafraichirVision();
	}


	public void addStereotypeClasse( String stereotype )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.addStereotype( stereotype );
		this.rafraichirVision();
	}


	public void setStereotypeClasse( int idxStereotype, String stereotype )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setStereotype( idxStereotype, stereotype );
		this.rafraichirVision();
	}


	public void removeStereotypeClasse( String stereotype )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.removeStereotype( stereotype );
		this.rafraichirVision();
	}


	/*--------------------------------------*/
	/* Modification de la classe Constructeur */
	/*--------------------------------------*/
	public void addConstructeur()
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.addConstructeur();
		this.rafraichirVision();
	}


	public void removeConstructeur( int idx )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.removeConstructeur( idx );
		this.rafraichirVision();
	}


	public void setNomConstructeur( int idxConstructeur, String nomConstructeur )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setNomConstructeur( idxConstructeur, nomConstructeur );
		this.rafraichirVision();
	}


	public void setVisibiliteConstructeur( int idxConstructeur, char visibilite )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setVisibiliteConstructeur( idxConstructeur, visibilite );
		this.rafraichirVision();
	}


	public void addParametreConstructeur( int idxConstructeur )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.addParametreConstructeur( idxConstructeur );
		this.rafraichirVision();
	}


	public void removeParametreConstructeur( int idxConstructeur, int idxParametre )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.removeParametreConstructeur( idxConstructeur, idxParametre );
		this.rafraichirVision();
	}


	public void setNomParametreConstructeur( int idxConstructeur, int idxParametre, String nomParametre )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setNomParametreConstructeur( idxConstructeur, idxParametre, nomParametre );
		this.rafraichirVision();
	}


	public void setTypeParametreConstructeur( int idxConstructeur, int idxParametre, String typeParametre )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setTypeParametreConstructeur( idxConstructeur, idxParametre, typeParametre );
		this.rafraichirVision();
	}


	/*---------------------------------*/
	/* Modification de la classe Methode */
	/*---------------------------------*/
	public void addMethode()
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.addMethode();
		this.rafraichirVision();
	}


	public void removeMethode( int idx )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.removeMethode( idx );
		this.rafraichirVision();
	}


	public void setNomMethode( int idxMethode, String nomMethode )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setNomMethode( idxMethode, nomMethode );
		this.rafraichirVision();
	}


	public void setVisibiliteMethode( int idxMethode, char visibilite )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setVisibiliteMethode( idxMethode, visibilite );
		this.rafraichirVision();
	}


	public void setPorteeMethode( int idxMethode, Portee portee )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setPorteeMethode( idxMethode, portee );
		this.rafraichirVision();
	}


	public void setTypeRetourMethode( int idxMethode, String typeRetour )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setTypeRetourMethode( idxMethode, typeRetour );
		this.rafraichirVision();
	}


	public void addParametreMethode( int idxMethode )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.addParametreMethode( idxMethode );
		this.rafraichirVision();
	}


	public void removeParametreMethode( int idxMethode, int idxParametre )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.removeParametreMethode( idxMethode, idxParametre );
		this.rafraichirVision();
	}


	public void setNomParametreMethode( int idxMethode, int idxParametre, String nomParametre )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setNomParametreMethode( idxMethode, idxParametre, nomParametre );
		this.rafraichirVision();
	}


	public void setTypeParametreMethode( int idxMethode, int idxParametre, String typeParametre )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setTypeParametreMethode( idxMethode, idxParametre, typeParametre );
		this.rafraichirVision();
	}


	public void addProprieteMethode( int idxMethode, String propriete )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.addProprieteMethode( idxMethode, propriete );
		this.rafraichirVision();
	}


	public void setProprieteMethode( int idxMethode, int idxPropriete, String propriete )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setProprieteMethode( idxMethode, idxPropriete, propriete );
		this.rafraichirVision();
	}


	public void removeProprieteMethode( int idxMethode, String propriete )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.removeProprieteMethode( idxMethode, propriete );
		this.rafraichirVision();
	}


	public void addStereotypeMethode( int idxMethode, String stereotype )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.addStereotypeMethode( idxMethode, stereotype );
		this.rafraichirVision();
	}


	public void setStereotypeMethode( int idxMethode, int idxStereotype, String stereotype )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setStereotypeMethode( idxMethode, idxStereotype, stereotype );
		this.rafraichirVision();
	}


	public void removeStereotypeMethode( int idxMethode, String stereotype )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.removeStereotypeMethode( idxMethode, stereotype );
		this.rafraichirVision();
	}


	/*----------------------------------*/
	/* Modification de la classe Attribut */
	/*----------------------------------*/
	public void addAttribut()
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.addAttribut();
		this.rafraichirVision();
	}


	public void removeAttribut( int idxAttribut )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.removeAttribut( idxAttribut );
		this.rafraichirVision();
	}


	public void setVisibiliteAttribut( int idxAttribut, char visibilite )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setVisibiliteAttribut( idxAttribut, visibilite );
		this.rafraichirVision();
	}


	public void setPorteeAttribut( int idxAttribut, Portee portee )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setPorteeAttribut( idxAttribut, portee );
		this.rafraichirVision();
	}


	public void setMultipliciteAttribut( int idxAttribut, String multiplicite )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setMultipliciteAttribut( idxAttribut, multiplicite );
		this.rafraichirVision();
		this.chargerRelationsInformation();
	}


	public void setNomAttribut( int idxAttribut, String nomAttribut )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setNomAttribut( idxAttribut, nomAttribut );
		this.rafraichirVision();
	}


	public void setTypeAttribut( int idxAttribut, String typeAttribut )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setTypeAttribut( idxAttribut, typeAttribut );
		this.rafraichirVision();
		this.chargerRelationsInformation();
	}


	public void setValeurAttribut( int idxAttribut, String valeur )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setValeurAttribut( idxAttribut, valeur );
		this.rafraichirVision();
	}


	public void addProprieteAttribut( int idxAttribut, String propriete )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.addProprieteAttribut( idxAttribut, propriete );
		this.rafraichirVision();
	}


	public void setProprieteAttribut( int idxAttribut, int idxPropriete, String propriete )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setProprieteAttribut( idxAttribut, idxPropriete, propriete );
		this.rafraichirVision();
	}


	public void removeProprieteAttribut( int idxAttribut, String propriete )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.removeProprieteAttribut( idxAttribut, propriete );
		this.rafraichirVision();
	}


	public void addStereotypeAttribut( int idxAttribut, String stereotype )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.addStereotypeAttribut( idxAttribut, stereotype );
		this.rafraichirVision();
	}


	public void setStereotypeAttribut( int idxAttribut, int idxStereotype, String stereotype )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setStereotypeAttribut( idxAttribut, idxStereotype, stereotype );
		this.rafraichirVision();
	}


	public void removeStereotypeAttribut( int idxAttribut, String stereotype )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.removeStereotypeAttribut( idxAttribut, stereotype );
		this.rafraichirVision();
	}


	/*---------------------------------------*/
	/* Modification de la classe ConstanteEnum */
	/*---------------------------------------*/
	public void addConstanteEnum()
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.addConstanteEnum();
		this.rafraichirVision();
	}


	public void removeConstanteEnum( int idx )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.removeConstanteEnum( idx );
		this.rafraichirVision();
	}


	public void setNomConstanteEnum( int idxConstante, String nomConstante )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setNomConstanteEnum( idxConstante, nomConstante );
		this.rafraichirVision();
	}


	public void addParametreConstanteEnum( int idxConstante )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.addParametreConstanteEnum( idxConstante );
		this.rafraichirVision();
	}


	public void removeParametreConstanteEnum( int idxConstante, int idxParametre )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.removeParametreConstanteEnum( idxConstante, idxParametre );
		this.rafraichirVision();
	}


	public void setNomParametreConstanteEnum( int idxConstante, int idxParametre, String nomParametre )
	{
		Classe c = this.getClasseSelectionnee();
		if ( c == null )
			return;

		c.setNomParametreConstanteEnum( idxConstante, idxParametre, nomParametre );
		this.rafraichirVision();
	}


	public static void main( String[] args )
	{
		new Controleur();
	}

}
