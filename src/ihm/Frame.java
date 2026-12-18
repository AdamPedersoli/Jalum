package src.ihm;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import src.Controleur;
import src.ihm.configuration.PanelConfiguration;
import src.ihm.information.PanelInformation;
import src.ihm.menuBar.PanelMenuBar;
import src.ihm.vision.PanelVision;

public class Frame extends JFrame
{
	private PanelVision			panelVision;
	private PanelConfiguration	panelConfiguration;
	private PanelInformation	panelInformation;

	public Frame(Controleur ctrl)
	{
		this.setLayout( new BorderLayout() );
		this.setBackground( Color.WHITE );
		this.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
		this.setExtendedState( JFrame.MAXIMIZED_BOTH );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		PanelMenuBar panelMenuBar = new PanelMenuBar( ctrl );
		this.panelConfiguration = new PanelConfiguration( ctrl );
		this.panelConfiguration.setVisible(false);

		this.panelInformation = new PanelInformation( ctrl );
		this.panelVision = new PanelVision( ctrl );

		JScrollPane scrollPane = new JScrollPane( this.panelVision );
		scrollPane.setBorder( null );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.panelConfiguration.setPreferredSize( new Dimension( 350, 0 ) );

		this.add( panelMenuBar, BorderLayout.NORTH );
		this.add( this.panelConfiguration, BorderLayout.EAST );
		this.add( scrollPane, BorderLayout.CENTER );
		this.add( this.panelInformation, BorderLayout.WEST );

		this.setVisible( true );
	}


	public PanelVision getPanelVision()
	{
		return this.panelVision;
	}


	/*---------------------------*/
	/* Mise à jour de la Vision */
	/*---------------------------*/
	public void viderVision()
	{
		this.panelVision.vider();
	}


	public void addClasseVision( String nom, List<String> stereotypes, List<String> proprietes,
		boolean estAbstraite, int posX, int posY,
		List<String> lstConstantes, List<String> lstAttributs,
		List<String> lstConstructeurs, List<String> lstMethodes )
	{
		this.panelVision.addClasse( nom, stereotypes, proprietes, estAbstraite,
			posX, posY, lstConstantes, lstAttributs, lstConstructeurs, lstMethodes );
	}


	public void majClasseVision( int idxClasse, String nom, List<String> stereotypes,
		List<String> proprietes, boolean estAbstraite,
		List<String> lstConstantes, List<String> lstAttributs,
		List<String> lstConstructeurs, List<String> lstMethodes )
	{
		this.panelVision.majClasse( idxClasse, nom, stereotypes, proprietes,
			estAbstraite, lstConstantes, lstAttributs, lstConstructeurs, lstMethodes );
	}


	public void addLiaisonVision( int idxSource, int idxCible, char type, String multSource, String multCible, String role, char sens )
	{
		this.panelVision.addLiaison( idxSource, idxCible, type, multSource, multCible, role, sens );
	}


	public void disposerVision( List<int[]> lstAutresLiens )
	{
		this.panelVision.disposerAutomatiquement( lstAutresLiens );
	}


	public void majTailleVision()
	{
		this.panelVision.majTaille();
	}


	public void selectionnerClasseVision( int idxClasse )
	{
		this.panelVision.selectionnerIndex( idxClasse );
	}


	public void changerChoixLiaisons()
	{
		this.panelVision.changerChoixLiaisons();
	}


	public void majProjetInformation( String nomDossier, List<String> lstNomsClasses )
	{
		this.panelInformation.majProjet( nomDossier, lstNomsClasses );
	}


	public void majRelationsInformation( int nbHeritages, int nbImplementations, int nbAssociations )
	{
		this.panelInformation.majRelations( nbHeritages, nbImplementations, nbAssociations );
	}


	public void chargerRelationsInformation( List<String[]> heritages, List<String[]> implementations, List<String[]> associations )
	{
		this.panelInformation.chargerRelations( heritages, implementations, associations );
	}


	public void selectionnerClasseInformation( int idxClasse )
	{
		this.panelInformation.selectionnerClasse( idxClasse );
	}


	public void setNomClasseInformation( int idxClasse, String nomClasse )
	{
		this.panelInformation.setNomClasse( idxClasse, nomClasse );
	}

	public void viderConfiguration()
	{
		this.panelConfiguration.viderConfiguration();
		this.panelConfiguration.setVisible(false);
	}


	public void chargerClasseConfiguration( String nom, String declaration, char visibilite, List<String> lstStereotypes, List<String> lstProprietes )
	{
		this.panelConfiguration.chargerClasse( nom, declaration, visibilite, lstStereotypes, lstProprietes );
		this.panelConfiguration.setVisible(true);
	}


	public void ajouterAttributConfiguration( char visibilite, String nom, String type, List<String> lstStereotypes, List<String> lstProprietes )
	{
		this.panelConfiguration.ajouterAttribut( visibilite, nom, type, lstStereotypes, lstProprietes );
	}


	public void ajouterMethodeConfiguration( char visibilite, String nom, List<String> lstStereotypes, List<String> lstProprietes, List<String> lstNomsParams,
		List<String> lstTypesParams )
	{
		this.panelConfiguration.ajouterMethode( visibilite, nom, lstStereotypes, lstProprietes, lstNomsParams, lstTypesParams );
	}


	public void ajouterConstructeurConfiguration( char visibilite, String nom, List<String> lstNomsParams, List<String> lstTypesParams )
	{
		this.panelConfiguration.ajouterConstructeur( visibilite, nom, lstNomsParams, typesParamsValides( lstTypesParams ) );
	}


	private List<String> typesParamsValides( List<String> lstTypesParams )
	{
		return lstTypesParams;
	}


	public void ajouterConstanteEnumConfiguration( String nom, List<String> lstParametres )
	{
		this.panelConfiguration.ajouterConstanteEnum( nom, lstParametres );
	}


	public void setNomClasseConfiguration( String nomClasse )
	{
		this.panelConfiguration.setNomClasse( nomClasse );
	}
}