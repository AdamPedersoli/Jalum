package src.ihm.configuration;

import java.awt.Component;
import java.awt.Dimension;
import java.util.ArrayList;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import src.ihm.Frame;
import src.ihm.PanelTitre;
import src.ihm.StyleOutils;
import src.ihm.configuration.membre.panelMembre.PanelAttribut;
import src.ihm.configuration.membre.panelMembre.PanelConstanteEnum;
import src.ihm.configuration.membre.panelMembre.PanelConstructeur;
import src.ihm.configuration.membre.panelMembre.PanelMembre;
import src.ihm.configuration.membre.panelMembre.PanelMethode;

public class PanelConfiguration extends JPanel
{
	private Frame					frame;

	private PanelTitre				panelTitre;
	private PanelPresentation		panelPresentation;
	private PanelInfo				panelInfo;

	private ArrayList<PanelMembre>	lstPanelMembre;

	public PanelConfiguration(Frame frame)
	{
		this.frame = frame;
		this.lstPanelMembre = new ArrayList<PanelMembre>();

		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.panelTitre = new PanelTitre( "Propriété" );
		this.panelPresentation = new PanelPresentation();
		this.panelInfo = new PanelInfo( this );

		this.panelTitre.setAlignmentX( Component.LEFT_ALIGNMENT );
		this.panelPresentation.setAlignmentX( Component.LEFT_ALIGNMENT );

		JScrollPane spInfo = new JScrollPane( this.panelInfo );
		StyleOutils.addStyleScrollPane( spInfo );
		spInfo.setViewportBorder( null );
		spInfo.setHorizontalScrollBarPolicy( JScrollPane.HORIZONTAL_SCROLLBAR_NEVER );
		spInfo.setAlignmentX( Component.LEFT_ALIGNMENT );
		spInfo.setMaximumSize( new Dimension( Integer.MAX_VALUE, 220 ) );

		this.lstPanelMembre.add( new PanelAttribut( this ) );
		this.lstPanelMembre.add( new PanelMethode( this ) );
		this.lstPanelMembre.add( new PanelConstructeur( this ) );
		this.lstPanelMembre.add( new PanelConstanteEnum( this ) );

		StyleOutils.addStyleBorder( this.panelTitre, 1, 1, 1, 1 );
		StyleOutils.addStyleBorder( this.panelPresentation, 0, 1, 1, 1 );
		StyleOutils.addStyleBorder( spInfo, 0, 1, 1, 1 );

		for ( PanelMembre panelMembre : this.lstPanelMembre )
			StyleOutils.addStyleBorder( panelMembre, 0, 1, 1, 1 );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.panelTitre );
		this.add( this.panelPresentation );
		this.add( spInfo );

		for ( PanelMembre panelMembre : this.lstPanelMembre )
			this.add( panelMembre );
		this.add( Box.createVerticalGlue() );
	}


	public void closePanelMembre( PanelMembre panelMembreActif )
	{
		for ( PanelMembre panelMembre : lstPanelMembre )
			if ( panelMembre != panelMembreActif )
				panelMembre.setAttributsVisible( false );
	}


	// -------------------------------- //
	// Modification de la classe Classe //
	// -------------------------------- //


	public void setNomClasse( String nomClasse )
	{
		frame.setNomClasse( this, nomClasse );
	}


	public void setVisibiliteDeclaration( char visibilite )
	{
		this.frame.setVisibiliteClasse( this, visibilite );
	}


	public void addProprieteClasse( String propriete )
	{
		this.frame.addProprieteClasse( this, propriete );
	}


	public void setProprieteClasse( int idxPropriete, String propriete )
	{
		this.frame.setProprieteClasse( this, idxPropriete, propriete );
	}


	public void removeProprieteClasse( String propriete )
	{
		this.frame.removeProprieteClasse( this, propriete );
	}


	public void addStereotypeClasse( String stereotype )
	{
		this.frame.addStereotypeClasse( this, stereotype );
	}


	public void setStereotypeClasse( int idxStereotype, String stereotype )
	{
		this.frame.setStereotypeClasse( this, idxStereotype, stereotype );
	}


	public void removeStereotypeClasse( String stereotype )
	{
		this.frame.removeStereotypeClasse( this, stereotype );
	}

	// -------------------------------------- //
	// Modification de la classe Constructeur //
	// -------------------------------------- //


	public void addConstructeur()
	{
		this.frame.addConstructeur( this );
	}


	public void setVisibiliteConstructeur( int idxConstructeur, char visibilite )
	{
		this.frame.setVisibiliteConstructeur( this, idxConstructeur, visibilite );
	}

	// ----------------------------------- //
	// Modification de la classe Parametre //


	public void addParametreConstructeur( int idxConstructeur )
	{
		this.frame.addParametreConstructeur( this, idxConstructeur );
	}


	public void setNomParametreConstructeur( int idxConstructeur, int idxParametre, String nomParametre )
	{
		this.frame.setNomParametreConstructeur( this, idxConstructeur, idxParametre, nomParametre );
	}


	public void setTypeParametreConstructeur( int idxConstructeur, int idxParametre, String typeParametre )
	{
		this.frame.setTypeParametreConstructeur( this, idxConstructeur, idxParametre, typeParametre );
	}

	// --------------------------------- //
	// Modification de la classe Methode //
	// --------------------------------- //


	public void addMethode()
	{
		this.frame.addMethode( this );
	}


	public void setNomMethode( int idxMethode, String nomMethode )
	{
		this.frame.setNomMethode( this, idxMethode, nomMethode );
	}


	public void setVisibiliteMethode( int idxMethode, char visibilite )
	{
		this.frame.setVisibiliteMethode( this, idxMethode, visibilite );
	}


	public void setTypeRetourMethode( int idxMethode, String typeRetour )
	{
		this.frame.setTypeRetourMethode( this, idxMethode, typeRetour );
	}


	public void addProprieteMethode( int idxMethode, String propriete )
	{
		this.frame.addProprieteMethode( this, idxMethode, propriete );
	}


	public void setProprieteMethode( int idxMethode, int idxPropriete, String propriete )
	{
		this.frame.setProprieteMethode( this, idxMethode, idxPropriete, propriete );
	}


	public void removeProprieteMethode( int idxMethode, String propriete )
	{
		this.frame.removeProprieteMethode( this, idxMethode, propriete );
	}


	public void addStereotypeMethode( int idxMethode, String stereotype )
	{
		this.frame.addStereotypeMethode( this, idxMethode, stereotype );
	}


	public void setStereotypeMethode( int idxMethode, int idxStereotype, String stereotype )
	{
		this.frame.setStereotypeMethode( this, idxMethode, idxStereotype, stereotype );
	}


	public void removeStereotypeMethode( int idxMethode, String stereotype )
	{
		this.frame.removeStereotypeMethode( this, idxMethode, stereotype );
	}

	// ----------------------------------- //
	// Modification de la classe Parametre //


	public void addParametreMethode( int idxMethode )
	{
		this.frame.addParametreMethode( this, idxMethode );
	}


	public void setNomParametreMethode( int idxMethode, int idxParametre, String nomParametre )
	{
		this.frame.setNomParametreMethode( this, idxMethode, idxParametre, nomParametre );
	}


	public void setTypeParametreMethode( int idxMethode, int idxParametre, String typeParametre )
	{
		this.frame.setTypeParametreMethode( this, idxMethode, idxParametre, typeParametre );
	}

	// ---------------------------------- //
	// Modification de la classe Attribut //
	// ---------------------------------- //


	public void addAttribut()
	{
		this.frame.addAttribut( this );
	}


	public void setNomAttribut( int idxAttribut, String nomAttribut )
	{
		this.frame.setNomAttribut( this, idxAttribut, nomAttribut );
	}


	public void setTypeAttribut( int idxAttribut, String typeAttribut )
	{
		this.frame.setTypeAttribut( this, idxAttribut, typeAttribut );
	}


	public void setVisibiliteAttribut( int idxAttribut, char visibilite )
	{
		this.frame.setVisibiliteAttribut( this, idxAttribut, visibilite );
	}


	public void addProprieteAttribut( int idxAttribut, String propriete )
	{
		this.frame.addProprieteAttribut( this, idxAttribut, propriete );
	}


	public void setProprieteAttribut( int idxAttribut, int idxPropriete, String propriete )
	{
		this.frame.setProprieteAttribut( this, idxAttribut, idxPropriete, propriete );
	}


	public void removeProprieteAttribut( int idxAttribut, String propriete )
	{
		this.frame.removeProprieteAttribut( this, idxAttribut, propriete );
	}


	public void addStereotypeAttribut( int idxAttribut, String stereotype )
	{
		this.frame.addStereotypeAttribut( this, idxAttribut, stereotype );
	}


	public void setStereotypeAttribut( int idxAttribut, int idxStereotype, String stereotype )
	{
		this.frame.setStereotypeAttribut( this, idxAttribut, idxStereotype, stereotype );
	}


	public void removeStereotypeAttribut( int idxAttribut, String stereotype )
	{
		this.frame.removeStereotypeAttribut( this, idxAttribut, stereotype );
	}

	// --------------------------------------- //
	// Modification de la classe ConstanteEnum //
	// --------------------------------------- //


	public void addConstanteEnum()
	{
		this.frame.addConstanteEnum( this );
	}


	public void setNomConstanteEnum( int idxConstante, String nomConstante )
	{
		this.frame.setNomConstanteEnum( this, idxConstante, nomConstante );
	}


	public void addParametreConstanteEnum( int idxConstante )
	{
		this.frame.addParametreConstanteEnum( this, idxConstante );
	}


	public void setNomParametreConstanteEnum( int idxConstante, int idxParametre, String nomParametre )
	{
		this.frame.setNomParametreConstanteEnum( this, idxConstante, idxParametre, nomParametre );
	}
}
