package src.ihm;

import java.awt.BorderLayout;
import java.awt.Color;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JScrollPane;

import src.Controleur;
import src.ihm.classe.BtnClasse;
import src.ihm.configuration.PanelConfiguration;
import src.ihm.information.PanelInformation;
import src.ihm.menu_bar.PanelMenuBar;
import src.ihm.vision.PanelVision;

public class Frame extends JFrame
{
	private Controleur					ctrl;
	private PanelVision					panelVision;

	private List<BtnClasse>				lstBtnClasse;
	private List<PanelConfiguration>	lstPanelConfiguration;

	public Frame(Controleur ctrl)
	{
		this.ctrl					= ctrl;
		this.lstBtnClasse			= new ArrayList<BtnClasse>();
		this.lstPanelConfiguration	= new ArrayList<PanelConfiguration>();

		this.setExtendedState( JFrame.MAXIMIZED_BOTH );
		this.setLayout( new BorderLayout() );
		this.setBackground( Color.WHITE );

		PanelMenuBar		panelMenuBar;
		PanelConfiguration	panelConfiguration;
		PanelInformation	panelInformation;
		JScrollPane			scrollPane;

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		panelMenuBar		= new PanelMenuBar( this );
		panelConfiguration	= new PanelConfiguration( this );
		this.lstPanelConfiguration.add( panelConfiguration );

		panelInformation	= new PanelInformation( this );
		this.panelVision	= new PanelVision( this );

		scrollPane			= new JScrollPane(this.panelVision);
		scrollPane.setBorder(null);


		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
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


	public void setDeclarationClasse( PanelConfiguration panelConfig, String nomDeclaration )
	{
		this.ctrl.setDeclarationClasse( this.getIdxClasse( panelConfig ), nomDeclaration );
	}


	public void setVisibiliteClasse( PanelConfiguration panelConfig, char visibilite )
	{
		this.ctrl.setVisibiliteClasse( this.getIdxClasse( panelConfig ), visibilite );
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


	public void setEstAbstraiteMethode( PanelConfiguration panelConfig, int idxMethode, boolean estAbstraite )
	{
		this.ctrl.setEstAbstraiteMethode( this.getIdxClasse( panelConfig ), idxMethode, estAbstraite );
	}


	public void setEstStatiqueMethode( PanelConfiguration panelConfig, int idxMethode, boolean estStatique )
	{
		this.ctrl.setEstStatiqueMethode( this.getIdxClasse( panelConfig ), idxMethode, estStatique );
	}


	public void setEstConstanteMethode( PanelConfiguration panelConfig, int idxMethode, boolean estConstante )
	{
		this.ctrl.setEstConstanteMethode( this.getIdxClasse( panelConfig ), idxMethode, estConstante );
	}


	public void setEstSyncroMethode( PanelConfiguration panelConfig, int idxMethode, boolean estSyncro )
	{
		this.ctrl.setEstSyncroMethode( this.getIdxClasse( panelConfig ), idxMethode, estSyncro );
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


	public void setEstStatiqueAttribut( PanelConfiguration panelConfig, int idxAttribut, boolean estStatique )
	{
		this.ctrl.setEstStatiqueAttribut( this.getIdxClasse( panelConfig ), idxAttribut, estStatique );
	}


	public void setVisibiliteAttribut( PanelConfiguration panelConfig, int idxAttribut, char visibilite )
	{
		this.ctrl.setVisibiliteAttribut( this.getIdxClasse( panelConfig ), idxAttribut, visibilite );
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
