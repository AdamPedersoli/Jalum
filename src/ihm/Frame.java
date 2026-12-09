package src.ihm;

import src.Controleur;
import src.ihm.classe.BtnClasse;
import src.ihm.configuration.PanelConfiguration;
import src.ihm.information.PanelInformation;
import src.ihm.menu_bar.PanelMenuBar;

import java.awt.BorderLayout;
import java.awt.Color;

import java.io.File;
import java.util.HashMap;

import javax.swing.JFrame;

public class Frame extends JFrame
{
	private Controleur								ctrl;

	private HashMap<BtnClasse, PanelConfiguration>	mapConfiguration;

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

		this.setVisible( true );

		this.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
	}


	public void scannerFichier( File path )
	{
		this.ctrl.scannerFichier( path );
	}
}
