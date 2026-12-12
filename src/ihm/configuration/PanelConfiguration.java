package src.ihm.configuration;

import java.awt.Component;
import java.awt.Dimension;
import java.util.ArrayList;

import javax.swing.BoxLayout;
import javax.swing.JPanel;

import src.ihm.Frame;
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

	private PanelAttribut			panelAttribut;
	private PanelMethode			panelMethode;

	public PanelConfiguration(Frame frame)
	{
		this.frame			= frame;
		this.lstPanelMembre	= new ArrayList<PanelMembre>();

		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );
		this.setPreferredSize( new Dimension( 350, Integer.MAX_VALUE ) );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.panelTitre			= new PanelTitre();
		this.panelPresentation	= new PanelPresentation();
		this.panelInfo			= new PanelInfo( this );

		this.lstPanelMembre.add( new PanelAttribut( this ) );
		this.lstPanelMembre.add( new PanelMethode( this ) );
		this.lstPanelMembre.add( new PanelConstructeur( this ) );
		this.lstPanelMembre.add( new PanelConstanteEnum( this ) );

		StyleOutils.addStyleBorder( this.panelTitre, 1, 1, 1, 1 );
		StyleOutils.addStyleBorder( this.panelPresentation, 0, 1, 1, 1 );
		StyleOutils.addStyleBorder( this.panelInfo, 0, 1, 1, 1 );

		for ( PanelMembre panelMembre : this.lstPanelMembre )
			StyleOutils.addStyleBorder( panelMembre, 0, 1, 1, 1 );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.panelTitre );
		this.add( this.panelPresentation );
		this.add( this.panelInfo );

		for ( PanelMembre panelMembre : this.lstPanelMembre )
			this.add( panelMembre );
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


	public void setDeclarationClasse( String nomDeclaration )
	{
		frame.setDeclarationClasse( this, nomDeclaration );
	}


	public void setVisibiliteDeclaration( char visibilite )
	{
		this.frame.setVisibiliteClasse( this, visibilite );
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


	public void setEstAbstraiteMethode( int idxMethode, boolean estAbstraite )
	{
		this.frame.setEstAbstraiteMethode( this, idxMethode, estAbstraite );
	}


	public void setEstStatiqueMethode( int idxMethode, boolean estStatique )
	{
		this.frame.setEstStatiqueMethode( this, idxMethode, estStatique );
	}


	public void setEstConstanteMethode( int idxMethode, boolean estConstante )
	{
		this.frame.setEstConstanteMethode( this, idxMethode, estConstante );
	}


	public void setEstSyncroMethode( int idxMethode, boolean estSyncro )
	{
		this.frame.setEstSyncroMethode( this, idxMethode, estSyncro );
	}


	public void setTypeRetourMethode( int idxMethode, String typeRetour )
	{
		this.frame.setTypeRetourMethode( this, idxMethode, typeRetour );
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


	public void setEstStatiqueAttribut( int idxAttribut, boolean estStatique )
	{
		this.frame.setEstStatiqueAttribut( this, idxAttribut, estStatique );
	}


	public void setVisibiliteAttribut( int idxAttribut, char visibilite )
	{
		this.frame.setVisibiliteAttribut( this, idxAttribut, visibilite );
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
