package src.ihm.vision;

import static src.ihm.vision.ConstantesVision.COULEUR_BLOC;
import static src.ihm.vision.ConstantesVision.COULEUR_ENTETE;
import static src.ihm.vision.ConstantesVision.COULEUR_TRAIT;
import static src.ihm.vision.ConstantesVision.PADDING;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import src.ihm.StyleOutils;

public class Bloc extends JPanel
{
	private String				nom;
	private List<String>        stereotypes;
	private List<String>        proprietes;
	private boolean				estAbstraite;
	private List<String>		lstConstantes;
	private List<String>		lstAttributs;
	private List<String>		lstConstructeurs;
	private List<String>		lstMethodes;

	private JPanel				enTete;
	private List<Compartiment>	lstCompartiments;
	private List<Zone>			lstZones;

	private int					x;
	private int					y;
	private int					largeur;
	private int					hauteur;

	public Bloc(JPanel enTete, List<List<JLabel>> lstGroupes)
	{
		this.initEtat();
		this.enTete = enTete;

		if ( lstGroupes != null )
			for ( List<JLabel> lstLbl : lstGroupes )
				this.lstCompartiments.add( new Compartiment( lstLbl ) );

		this.reconstruire();
	}


	public Bloc(JPanel enTete, List<JLabel> lstLblAttributs, List<JLabel> lstLblMethodes)
	{
		this( enTete, Bloc.groupes( lstLblAttributs, lstLblMethodes ) );
	}


	public Bloc(String nom, List<String> stereotypes, List<String> proprietes, boolean estAbstraite,
		List<String> lstConstantes, List<String> lstAttributs,
		List<String> lstConstructeurs, List<String> lstMethodes)
	{
		this.initEtat();

		this.mettreAJour( nom, stereotypes, proprietes, estAbstraite,
			lstConstantes, lstAttributs, lstConstructeurs, lstMethodes );
	}


	private void initEtat()
	{
		this.lstCompartiments = new ArrayList<Compartiment>();
		this.lstZones = new ArrayList<Zone>();

		this.setBorder( BorderFactory.createEmptyBorder( 1, 1, 1, 1 ) );
		this.setBackground( COULEUR_BLOC );
		this.setOpaque( false );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
	}


	private static List<List<JLabel>> groupes( List<JLabel> lstPremiere, List<JLabel> lstSeconde )
	{
		List<List<JLabel>> lstGroupes = new ArrayList<List<JLabel>>();

		lstGroupes.add( lstPremiere );
		lstGroupes.add( lstSeconde );

		return lstGroupes;
	}


	private JPanel creerEnTete()
	{
		JPanel panel = new JPanel();
		panel.setLayout( new BoxLayout( panel, BoxLayout.Y_AXIS ) );

		StyleOutils.setBackground( panel, null );

		// Stéréotypes
		if ( this.stereotypes != null && !this.stereotypes.isEmpty() )
		{
			JLabel lblStereotypes = new JLabel(
				"«" + String.join( "» «", this.stereotypes ) + "»"
			);

			lblStereotypes.setAlignmentX( Component.CENTER_ALIGNMENT );
			panel.add( lblStereotypes );
		}

		// Nom de la classe
		JLabel lblNom = new JLabel( this.nom );
		lblNom.setAlignmentX( Component.CENTER_ALIGNMENT );
		panel.add( lblNom );

		// Propriétés
		if ( this.proprietes != null && !this.proprietes.isEmpty() )
		{
			JLabel lblProprietes = new JLabel(
				"{ " + String.join( ", ", this.proprietes ) + " }"
			);

			lblProprietes.setAlignmentX( Component.CENTER_ALIGNMENT );
			panel.add( lblProprietes );
		}

		panel.setAlignmentX( Component.LEFT_ALIGNMENT );
		panel.setMaximumSize(
			new Dimension( Integer.MAX_VALUE, panel.getPreferredSize().height )
		);

		return panel;
	}


	public void mettreAJour( String nom, List<String> stereotypes, List<String> proprietes,
		boolean estAbstraite, List<String> lstConstantes, List<String> lstAttributs,
		List<String> lstConstructeurs, List<String> lstMethodes )
	{
		this.nom = nom;
		this.stereotypes = stereotypes;
		this.proprietes = proprietes;
		this.estAbstraite = estAbstraite;

		this.lstConstantes = lstConstantes;
		this.lstAttributs = lstAttributs;
		this.lstConstructeurs = lstConstructeurs;
		this.lstMethodes = lstMethodes;

		this.enTete = this.creerEnTete();

		this.lstCompartiments.clear();

		this.lstCompartiments.add(
			new Compartiment( Compartiment.creerLibelles( lstConstantes, lstAttributs ) )
		);

		this.lstCompartiments.add(
			new Compartiment( Compartiment.creerLibelles( lstConstructeurs, lstMethodes ) )
		);

		this.rafraichir();
	}


	public void ajouterCompartiment( List<JLabel> lstLbl )
	{
		this.lstCompartiments.add( new Compartiment( lstLbl ) );
		this.rafraichir();
	}


	public JPanel getPanel()
	{
		return this;
	}


	public int getX()
	{
		return this.x;
	}


	public int getY()
	{
		return this.y;
	}


	public int getLargeur()
	{
		return this.largeur;
	}


	public int getHauteur()
	{
		return this.hauteur;
	}


	public String getNom()
	{
		return this.nom;
	}


	public void setPosition( int x, int y )
	{
		this.x = Math.max( 0, x );
		this.y = Math.max( 0, y );
		this.setBounds( this.x, this.y, this.largeur, this.hauteur );
	}


	public boolean contient( int px, int py )
	{
		return px >= this.x && px <= this.x + this.largeur && py >= this.y && py <= this.y + this.hauteur;
	}


	public boolean estSurPoints( int px, int py )
	{
		return this.zoneEn( px, py ) != null;
	}


	public boolean basculer( int px, int py )
	{
		Zone zone = this.zoneEn( px, py );

		if ( zone == null )
			return false;

		zone.executer();
		this.rafraichir();

		return true;
	}


	public void rafraichir()
	{
		this.reconstruire();
		this.setPosition( this.x, this.y );
	}


	private void reconstruire()
	{
		this.removeAll();
		this.lstZones.clear();

		if ( this.enTete != null )
			this.add( this.enTete );

		for ( Compartiment comp : this.lstCompartiments )
			this.add( comp.construire( this.lstZones ) );

		this.revalidate();

		Dimension pref = this.getPreferredSize();
		this.largeur = pref.width;
		this.hauteur = pref.height;
		this.setBounds( this.x, this.y, this.largeur, this.hauteur );
		this.repaint();
	}


	private Zone zoneEn( int px, int py )
	{
		if ( this.lstZones.isEmpty() || this.getWidth() <= 0 )
			return null;

		int lx = px - this.x;
		int ly = py - this.y;

		for ( Zone zone : this.lstZones )
		{
			JLabel points = zone.getPoints();
			Rectangle r = SwingUtilities.convertRectangle( points.getParent(), points.getBounds(), this );
			if ( r.contains( lx, ly ) )
				return zone;
		}

		return null;
	}


	protected void paintComponent( Graphics g )
	{
		super.paintComponent( g );
		g.setColor( COULEUR_TRAIT );
		g.drawRoundRect( 0, 0, this.getWidth() - 1, this.getHeight() - 1, 0, 0 );
	}


	/*----------------------------------*/
	/* Classe interne nommée d'en-tête */
	/*----------------------------------*/

	private static class PanelEnTeteArrondi extends JPanel
	{
	}
}
