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
		this.ctrl = ctrl;
		this.lstBtnClasse = new ArrayList<BtnClasse>();
		this.lstPanelConfiguration = new ArrayList<PanelConfiguration>();

		this.setExtendedState( JFrame.MAXIMIZED_BOTH );
		this.setLayout( new BorderLayout() );
		this.setBackground( Color.WHITE );

		PanelMenuBar panelMenuBar;
		PanelConfiguration panelConfiguration;
		PanelInformation panelInformation;

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		panelMenuBar = new PanelMenuBar( this );
		panelConfiguration = new PanelConfiguration( this );
		panelInformation = new PanelInformation( this );
		this.panelVision = new PanelVision( this );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( panelMenuBar, BorderLayout.NORTH );
		this.add( panelConfiguration, BorderLayout.EAST );
		this.add( this.panelVision, BorderLayout.CENTER );
		this.add( panelInformation, BorderLayout.WEST );

    /*-------------------------------*/
    // Positionnement des composants //
    /*-------------------------------*/
    this.add( panelMenuBar, BorderLayout.NORTH );
    this.add( panelConfiguration, BorderLayout.EAST );
    this.add( new JScrollPane( this.panelVision ), BorderLayout.CENTER );
    this.add( panelInformation, BorderLayout.WEST );

    this.setVisible( true );
		this.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
	}


	public void scannerFichier( File path )
	{
		this.ctrl.scannerFichier( path );
	}


	private int getIdxClasse( PanelConfiguration panelConfig )
	{
		return lstPanelConfiguration.indexOf( panelConfig );
	}


	public void setNomClasse( PanelConfiguration panelConfig, String nomClasse )
	{
		ctrl.setNomClasse( this.getIdxClasse( panelConfig ), nomClasse );
	}


	public void setDeclarationClasse( PanelConfiguration panelConfig, String nomDeclaration )
	{
		ctrl.setDeclarationClasse( this.getIdxClasse( panelConfig ), nomDeclaration );
	}


	public void setVisibiliteClasse( PanelConfiguration panelConfig, char visibilite )
	{
		ctrl.setVisibiliteClasse( this.getIdxClasse( panelConfig ), visibilite );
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
}