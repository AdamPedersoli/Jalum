package src.ihm;

import src.Controleur;
import src.ihm.classe.BtnClasse;
import src.ihm.configuration.PanelConfiguration;
import src.ihm.information.PanelInformation;
import src.ihm.menu_bar.PanelMenuBar;
import src.ihm.PanelVision;

import java.awt.BorderLayout;
import java.awt.Color;

import java.io.File;
import java.util.HashMap;
import java.util.List;

import javax.swing.JFrame;

public class Frame extends JFrame
{
<<<<<<< HEAD
    private Controleur ctrl;
    private PanelVision panelVision;
    private HashMap<BtnClasse, PanelConfiguration> mapConfiguration;
=======
	private Controleur								ctrl;

	private HashMap<BtnClasse, PanelConfiguration>	mapConfiguration;
>>>>>>> Dimitri

	public Frame(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.mapConfiguration = new HashMap<BtnClasse, PanelConfiguration>();

		this.setExtendedState( JFrame.MAXIMIZED_BOTH );
		this.setLayout( new BorderLayout() );
		this.setBackground( Color.WHITE );

		PanelMenuBar panelMenuBar;
		PanelConfiguration panelConfiguration;
		PanelInformation panelInformation;

<<<<<<< HEAD
        /*-------------------------*/
        // Creation des composants //
        /*-------------------------*/
        panelMenuBar = new PanelMenuBar(this);
        panelConfiguration = new PanelConfiguration(this);
        panelInformation = new PanelInformation(this);
        this.panelVision = new PanelVision(this.ctrl);
        
        /*-------------------------------*/
        // Positionnement des composants //
        /*-------------------------------*/
        this.add( panelMenuBar, BorderLayout.NORTH );
        this.add( panelConfiguration, BorderLayout.EAST );
        this.add( this.panelVision, BorderLayout.CENTER );
        this.add(panelInformation, BorderLayout.WEST);
=======
		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		panelMenuBar = new PanelMenuBar( this );
		panelConfiguration = new PanelConfiguration( this );
		panelInformation = new PanelInformation( this );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( panelMenuBar, BorderLayout.NORTH );
		this.add( panelConfiguration, BorderLayout.EAST );
		this.add( panelInformation, BorderLayout.WEST );
>>>>>>> Dimitri

		this.setVisible( true );

		this.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
	}

<<<<<<< HEAD
    public void scannerFichier( File path )
    {
        this.ctrl.scannerFichier( path );
    }

    public void viderVision()
    {
        this.panelVision.vider();
    }

        public void addClasse( String       nom,
                           String       stereotype,
                           boolean      estAbstraite,
                           List<String> lstConstantes,
                           List<String> lstAttributs,
                           List<String> lstConstructeurs,
                           List<String> lstMethodes )        
    {
        this.panelVision.addClasse( nom,
                                    stereotype,
                                    estAbstraite,
                                    lstConstantes,
                                    lstAttributs,
                                    lstConstructeurs,
                                    lstMethodes );
    }
=======

	public void scannerFichier( File path )
	{
		this.ctrl.scannerFichier( path );
	}
>>>>>>> Dimitri
}
