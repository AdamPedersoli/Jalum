package src.ihm;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JScrollPane;

import src.Controleur;
import src.ihm.configuration.PanelConfiguration;
import src.ihm.information.PanelInformation;
import src.ihm.menu_bar.PanelMenuBar;
import src.ihm.vision.PanelVision;

public class Frame extends JFrame
{
	private Controleur					ctrl;
	private PanelVision					panelVision;

	private List<PanelConfiguration>	lstPanelConfiguration;

	public Frame(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.lstPanelConfiguration = new ArrayList<PanelConfiguration>();

		this.setExtendedState( JFrame.MAXIMIZED_BOTH );
		this.setLayout( new BorderLayout() );
		this.setBackground( Color.WHITE );
		this.setMinimumSize( Toolkit.getDefaultToolkit().getScreenSize() );

		PanelMenuBar panelMenuBar;
		PanelConfiguration panelConfiguration;
		PanelInformation panelInformation;
		JScrollPane scrollPane;

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		panelMenuBar = new PanelMenuBar( this );
		panelConfiguration = new PanelConfiguration( this );
		this.lstPanelConfiguration.add( panelConfiguration );

		panelInformation = new PanelInformation( this );
		this.panelVision = new PanelVision( this );

		scrollPane = new JScrollPane( this.panelVision );
		scrollPane.setBorder( null );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		panelConfiguration.setPreferredSize( new Dimension( 350, 0 ) );

		this.add( panelMenuBar, BorderLayout.NORTH );
		this.add( panelConfiguration, BorderLayout.EAST );
		this.add( scrollPane, BorderLayout.CENTER );
		this.add( panelInformation, BorderLayout.WEST );

		this.setVisible( true );
		this.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
	}


	public void scannerFichier( File path )
	{
		this.ctrl.scannerFichier( path );
	}


	public void enregistrer()
	{
		this.ctrl.enregistrer();
	}


	public void enregistrerSous( File path )
	{
		this.ctrl.enregistrerSous( path );
	}


	private int getIdxClasse( PanelConfiguration panelConfig )
	{
		return lstPanelConfiguration.indexOf( panelConfig );
	}


	public void viderVision()
	{
		this.panelVision.vider();
	}

	public void changerChoixLiaisons()
	{
    	this.panelVision.changerChoixLiaisons();
	}


	public void addClasse( String nom, String stereotype, boolean estAbstraite, List<String> lstConstantes, List<String> lstAttributs,
		List<String> lstConstructeurs, List<String> lstMethodes )
	{
		this.panelVision.addClasse( nom, stereotype, estAbstraite, lstConstantes, lstAttributs, lstConstructeurs, lstMethodes );
	}

	// -------------------------------- //
	// Modification de la classe Classe //
	// -------------------------------- //


	public void setNomClasse( PanelConfiguration panelConfig, String nomClasse )
	{
		this.ctrl.setNomClasse( this.getIdxClasse( panelConfig ), nomClasse );
	}


	public void setVisibiliteClasse( PanelConfiguration panelConfig, char visibilite )
	{
		this.ctrl.setVisibiliteClasse( this.getIdxClasse( panelConfig ), visibilite );
	}


	public void addProprieteClasse( PanelConfiguration panelConfig, String propriete )
	{
		this.ctrl.addProprieteClasse( this.getIdxClasse( panelConfig ), propriete );
	}


	public void setProprieteClasse( PanelConfiguration panelConfig, int idxPropriete, String propriete )
	{
		this.ctrl.setProprieteClasse( this.getIdxClasse( panelConfig ), idxPropriete, propriete );
	}


	public void removeProprieteClasse( PanelConfiguration panelConfig, String propriete )
	{
		this.ctrl.removeProprieteClasse( this.getIdxClasse( panelConfig ), propriete );
	}


	public void addStereotypeClasse( PanelConfiguration panelConfig, String stereotype )
	{
		this.ctrl.addStereotypeClasse( this.getIdxClasse( panelConfig ), stereotype );
	}


	public void setStereotypeClasse( PanelConfiguration panelConfig, int idxStereotype, String stereotype )
	{
		this.ctrl.setStereotypeClasse( this.getIdxClasse( panelConfig ), idxStereotype, stereotype );
	}


	public void removeStereotypeClasse( PanelConfiguration panelConfig, String stereotype )
	{
		this.ctrl.removeStereotypeClasse( this.getIdxClasse( panelConfig ), stereotype );
	}

	// -------------------------------------- //
	// Modification de la classe Constructeur //
	// -------------------------------------- //


	public void addConstructeur( PanelConfiguration panelConfig )
	{
		this.ctrl.addConstructeur( this.getIdxClasse( panelConfig ) );
	}


	public void setVisibiliteConstructeur( PanelConfiguration panelConfig, int idxConstructeur, char visibilite )
	{
		this.ctrl.setVisibiliteConstructeur( this.getIdxClasse( panelConfig ), idxConstructeur, visibilite );
	}

	// ----------------------------------- //
	// Modification de la classe Parametre //


	public void addParametreConstructeur( PanelConfiguration panelConfig, int idxConstructeur )
	{
		this.ctrl.addParametreConstructeur( this.getIdxClasse( panelConfig ), idxConstructeur );
	}


	public void setNomParametreConstructeur( PanelConfiguration panelConfig, int idxConstructeur, int idxParametre, String nomParametre )
	{
		this.ctrl.setNomParametreConstructeur( this.getIdxClasse( panelConfig ), idxConstructeur, idxParametre, nomParametre );
	}


	public void setTypeParametreConstructeur( PanelConfiguration panelConfig, int idxConstructeur, int idxParametre, String typeParametre )
	{
		this.ctrl.setTypeParametreConstructeur( this.getIdxClasse( panelConfig ), idxConstructeur, idxParametre, typeParametre );
	}

	// --------------------------------- //
	// Modification de la classe Methode //
	// --------------------------------- //


	public void addMethode( PanelConfiguration panelConfig )
	{
		this.ctrl.addMethode( this.getIdxClasse( panelConfig ) );
	}


	public void setNomMethode( PanelConfiguration panelConfig, int idxMethode, String nomMethode )
	{
		this.ctrl.setNomMethode( this.getIdxClasse( panelConfig ), idxMethode, nomMethode );
	}


	public void setVisibiliteMethode( PanelConfiguration panelConfig, int idxMethode, char visibilite )
	{
		this.ctrl.setVisibiliteMethode( this.getIdxClasse( panelConfig ), idxMethode, visibilite );
	}


	public void setTypeRetourMethode( PanelConfiguration panelConfig, int idxMethode, String typeRetour )
	{
		this.ctrl.setTypeRetourMethode( this.getIdxClasse( panelConfig ), idxMethode, typeRetour );
	}

	// ----------------------------------- //
	// Modification de la classe Parametre //


	public void addParametreMethode( PanelConfiguration panelConfig, int idxMethode )
	{
		this.ctrl.addParametreMethode( this.getIdxClasse( panelConfig ), idxMethode );
	}


	public void setNomParametreMethode( PanelConfiguration panelConfig, int idxMethode, int idxParametre, String nomParametre )
	{
		this.ctrl.setNomParametreMethode( this.getIdxClasse( panelConfig ), idxMethode, idxParametre, nomParametre );
	}


	public void setTypeParametreMethode( PanelConfiguration panelConfig, int idxMethode, int idxParametre, String typeParametre )
	{
		this.ctrl.setTypeParametreMethode( this.getIdxClasse( panelConfig ), idxMethode, idxParametre, typeParametre );
	}


	public void addProprieteMethode( PanelConfiguration panelConfig, int idxMethode, String propriete )
	{
		this.ctrl.addProprieteMethode( this.getIdxClasse( panelConfig ), idxMethode, propriete );
	}


	public void setProprieteMethode( PanelConfiguration panelConfig, int idxMethode, int idxPropriete, String propriete )
	{
		this.ctrl.setProprieteMethode( this.getIdxClasse( panelConfig ), idxMethode, idxPropriete, propriete );
	}


	public void removeProprieteMethode( PanelConfiguration panelConfig, int idxMethode, String propriete )
	{
		this.ctrl.removeProprieteMethode( this.getIdxClasse( panelConfig ), idxMethode, propriete );
	}


	public void addStereotypeMethode( PanelConfiguration panelConfig, int idxMethode, String stereotype )
	{
		this.ctrl.addStereotypeMethode( this.getIdxClasse( panelConfig ), idxMethode, stereotype );
	}


	public void setStereotypeMethode( PanelConfiguration panelConfig, int idxMethode, int idxStereotype, String stereotype )
	{
		this.ctrl.setStereotypeMethode( this.getIdxClasse( panelConfig ), idxMethode, idxStereotype, stereotype );
	}


	public void removeStereotypeMethode( PanelConfiguration panelConfig, int idxMethode, String stereotype )
	{
		this.ctrl.removeStereotypeMethode( this.getIdxClasse( panelConfig ), idxMethode, stereotype );
	}

	// ---------------------------------- //
	// Modification de la classe Attribut //
	// ---------------------------------- //


	public void addAttribut( PanelConfiguration panelConfiguration )
	{
		this.ctrl.addAttribut( this.getIdxClasse( panelConfiguration ) );
	}


	public void setNomAttribut( PanelConfiguration panelConfig, int idxAttribut, String nomAttribut )
	{
		this.ctrl.setNomAttribut( this.getIdxClasse( panelConfig ), idxAttribut, nomAttribut );
	}


	public void setTypeAttribut( PanelConfiguration panelConfig, int idxAttribut, String typeAttribut )
	{
		this.ctrl.setTypeAttribut( this.getIdxClasse( panelConfig ), idxAttribut, typeAttribut );
	}


	public void setVisibiliteAttribut( PanelConfiguration panelConfig, int idxAttribut, char visibilite )
	{
		this.ctrl.setVisibiliteAttribut( this.getIdxClasse( panelConfig ), idxAttribut, visibilite );
	}


	public void addProprieteAttribut( PanelConfiguration panelConfig, int idxAttribut, String propriete )
	{
		this.ctrl.addProprieteAttribut( this.getIdxClasse( panelConfig ), idxAttribut, propriete );
	}


	public void setProprieteAttribut( PanelConfiguration panelConfig, int idxAttribut, int idxPropriete, String propriete )
	{
		this.ctrl.setProprieteAttribut( this.getIdxClasse( panelConfig ), idxAttribut, idxPropriete, propriete );
	}


	public void removeProprieteAttribut( PanelConfiguration panelConfig, int idxAttribut, String propriete )
	{
		this.ctrl.removeProprieteAttribut( this.getIdxClasse( panelConfig ), idxAttribut, propriete );
	}


	public void addStereotypeAttribut( PanelConfiguration panelConfig, int idxAttribut, String stereotype )
	{
		this.ctrl.addStereotypeAttribut( this.getIdxClasse( panelConfig ), idxAttribut, stereotype );
	}


	public void setStereotypeAttribut( PanelConfiguration panelConfig, int idxAttribut, int idxStereotype, String stereotype )
	{
		this.ctrl.setStereotypeAttribut( this.getIdxClasse( panelConfig ), idxAttribut, idxStereotype, stereotype );
	}


	public void removeStereotypeAttribut( PanelConfiguration panelConfig, int idxAttribut, String stereotype )
	{
		this.ctrl.removeStereotypeAttribut( this.getIdxClasse( panelConfig ), idxAttribut, stereotype );
	}


	// --------------------------------------- //
	// Modification de la classe ConstanteEnum //
	// --------------------------------------- //


	public void addConstanteEnum( PanelConfiguration panelConfig )
	{
		this.ctrl.addConstanteEnum( this.getIdxClasse( panelConfig ) );
	}


	public void setNomConstanteEnum( PanelConfiguration panelConfig, int idxConstante, String nomConstante )
	{
		this.ctrl.setNomConstanteEnum( this.getIdxClasse( panelConfig ), idxConstante, nomConstante );
	}


	public void addParametreConstanteEnum( PanelConfiguration panelConfig, int idxConstante )
	{
		this.ctrl.addParametreConstanteEnum( this.getIdxClasse( panelConfig ), idxConstante );
	}


	public void setNomParametreConstanteEnum( PanelConfiguration panelConfig, int idxConstante, int idxParametre, String nomParametre )
	{
		this.ctrl.setNomParametreConstanteEnum( this.getIdxClasse( panelConfig ), idxConstante, idxParametre, nomParametre );
	}
}
