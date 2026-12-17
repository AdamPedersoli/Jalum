package src.ihm.configuration;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import src.Controleur;
import src.ihm.StyleOutils;
import src.ihm.composants.PanelTitre;
import src.ihm.composants.SectionDepliable;
import src.ihm.configuration.editeurs.BtnMembreConfig;
import src.ihm.configuration.editeurs.EditeurAttribut;
import src.ihm.configuration.editeurs.EditeurConstanteEnum;
import src.ihm.configuration.editeurs.EditeurConstructeur;
import src.ihm.configuration.editeurs.EditeurMethode;

public class PanelConfiguration extends JPanel
{
	private Controleur				ctrl;

	private PanelTitre				panelTitre;
	private PanelPresentation		panelPresentation;
	private PanelInfo				panelInfo;

	private SectionDepliable		sectionAttributs;
	private SectionDepliable		sectionMethodes;
	private SectionDepliable		sectionConstructeurs;
	private SectionDepliable		sectionConstantesEnum;
	private List<SectionDepliable>	lstSectionsMembres;
	private Component				glueBas;

	public PanelConfiguration(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.lstSectionsMembres = new ArrayList<SectionDepliable>();

		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.panelTitre = new PanelTitre( "Propriété" );
		this.panelPresentation = new PanelPresentation();
		this.panelInfo = new PanelInfo( ctrl );

		this.panelTitre.setAlignmentX( Component.LEFT_ALIGNMENT );
		this.panelPresentation.setAlignmentX( Component.LEFT_ALIGNMENT );

		JScrollPane spInfo = new JScrollPane( this.panelInfo );
		StyleOutils.addStyleScrollPane( spInfo );
		spInfo.setViewportBorder( null );
		spInfo.setHorizontalScrollBarPolicy( JScrollPane.HORIZONTAL_SCROLLBAR_NEVER );
		spInfo.setAlignmentX( Component.LEFT_ALIGNMENT );
		spInfo.setMaximumSize( new Dimension( Integer.MAX_VALUE, 220 ) );

		this.sectionAttributs = new SectionDepliable( "Attribut", "Attributs", "+ Ajouter un attribut" );
		this.sectionMethodes = new SectionDepliable( "Methode", "Methodes", "+ Ajouter une methode" );
		this.sectionConstructeurs = new SectionDepliable( "Constructeur", "Constructeurs", "+ Ajouter un constructeur" );
		this.sectionConstantesEnum = new SectionDepliable( "Constante d'enumeration", "Constantes d'enumeration", "+ Ajouter une constante d'enumeration" );

		this.lstSectionsMembres.add( this.sectionAttributs );
		this.lstSectionsMembres.add( this.sectionMethodes );
		this.lstSectionsMembres.add( this.sectionConstructeurs );
		this.lstSectionsMembres.add( this.sectionConstantesEnum );

		this.sectionAttributs.setActionAjouter( new ActionAjouterAttribut() );
		this.sectionMethodes.setActionAjouter( new ActionAjouterMethode() );
		this.sectionConstructeurs.setActionAjouter( new ActionAjouterConstructeur() );
		this.sectionConstantesEnum.setActionAjouter( new ActionAjouterConstanteEnum() );

		StyleOutils.addStyleBorder( this.panelTitre, 1, 1, 1, 1 );
		StyleOutils.addStyleBorder( this.panelPresentation, 0, 1, 1, 1 );
		StyleOutils.addStyleBorder( spInfo, 0, 1, 1, 1 );

		ActionOuvertureSection actionOuverture = new ActionOuvertureSection();
		for ( SectionDepliable section : this.lstSectionsMembres )
		{
			StyleOutils.addStyleBorder( section, 0, 1, 1, 1 );
			section.setHauteurs( 90, 150, Integer.MAX_VALUE );
			section.setActionOuverture( actionOuverture );
		}

		this.glueBas = Box.createVerticalGlue();

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.panelTitre );
		this.add( this.panelPresentation );
		this.add( spInfo );

		for ( SectionDepliable section : this.lstSectionsMembres )
			this.add( section );

		this.add( this.glueBas );
	}


	public void closeAutresSections( SectionDepliable sectionOuverte )
	{
		for ( SectionDepliable section : this.lstSectionsMembres )
			if ( section != sectionOuverte && section.estDepliee() )
				section.setDepliee( false );

		this.majGlueBas();
	}


	private void majGlueBas()
	{
		if ( this.glueBas == null )
			return;

		boolean uneSectionDepliee = false;
		for ( SectionDepliable section : this.lstSectionsMembres )
		{
			if ( section.estDepliee() )
			{
				uneSectionDepliee = true;
				break;
			}
		}

		this.glueBas.setVisible( !uneSectionDepliee );
		this.revalidate();
		this.repaint();
	}


	public void setNomClasse( String nomClasse )
	{
		this.panelPresentation.setNom( nomClasse );
	}


	public void viderConfiguration()
	{
		this.panelInfo.vider();
		this.sectionAttributs.vider();
		this.sectionMethodes.vider();
		this.sectionConstructeurs.vider();
		this.sectionConstantesEnum.vider();

		this.panelPresentation.setNom( "" );
		this.panelPresentation.setDeclaration( "Classe" );
	}


	public void chargerClasse( String nom, String declaration, char visibilite, List<String> lstStereotypes, List<String> lstProprietes )
	{
		this.viderConfiguration();

		this.panelPresentation.setNom( nom );
		this.panelPresentation.setDeclaration( declaration );
		this.panelInfo.chargerClasse( nom, visibilite, lstStereotypes, lstProprietes );
	}


	public void ajouterAttribut( char visibilite, String nom, String type, List<String> lstStereotypes, List<String> lstProprietes )
	{
		EditeurAttribut editeur = this.creerItemAttribut( visibilite, nom );
		editeur.chargerAttribut( visibilite, nom, type, lstStereotypes, lstProprietes );
	}


	public void ajouterMethode( char visibilite, String nom, List<String> lstStereotypes, List<String> lstProprietes, List<String> lstNomsParams,
		List<String> lstTypesParams )
	{
		EditeurMethode editeur = this.creerItemMethode( visibilite, nom );
		editeur.chargerMethode( visibilite, nom, lstStereotypes, lstProprietes, lstNomsParams, lstTypesParams );
	}


	public void ajouterConstructeur( char visibilite, String nom, List<String> lstNomsParams, List<String> lstTypesParams )
	{
		EditeurConstructeur editeur = this.creerItemConstructeur( visibilite, nom );
		editeur.chargerConstructeur( visibilite, nom, lstNomsParams, lstTypesParams );
	}


	public void ajouterConstanteEnum( String nom, List<String> lstParametres )
	{
		EditeurConstanteEnum editeur = this.creerItemConstanteEnum( nom );
		editeur.chargerConstanteEnum( nom, lstParametres );
	}


	private EditeurAttribut creerItemAttribut( char visibilite, String nom )
	{
		BtnMembreConfig btn = new BtnMembreConfig( this, this.sectionAttributs, visibilite, nom );
		EditeurAttribut editeur = new EditeurAttribut( this.ctrl, btn );
		btn.setComposantAssocie( editeur );
		this.sectionAttributs.ajouterItem( btn );

		return editeur;
	}


	private EditeurMethode creerItemMethode( char visibilite, String nom )
	{
		BtnMembreConfig btn = new BtnMembreConfig( this, this.sectionMethodes, visibilite, nom );
		EditeurMethode editeur = new EditeurMethode( this.ctrl, btn );
		btn.setComposantAssocie( editeur );
		this.sectionMethodes.ajouterItem( btn );

		return editeur;
	}


	private EditeurConstructeur creerItemConstructeur( char visibilite, String nom )
	{
		BtnMembreConfig btn = new BtnMembreConfig( this, this.sectionConstructeurs, visibilite, nom );
		EditeurConstructeur editeur = new EditeurConstructeur( this.ctrl, btn );
		btn.setComposantAssocie( editeur );
		this.sectionConstructeurs.ajouterItem( btn );

		return editeur;
	}


	private EditeurConstanteEnum creerItemConstanteEnum( String nom )
	{
		BtnMembreConfig btn = new BtnMembreConfig( this, this.sectionConstantesEnum, '\0', nom );
		EditeurConstanteEnum editeur = new EditeurConstanteEnum( this.ctrl, btn );
		btn.setComposantAssocie( editeur );
		this.sectionConstantesEnum.ajouterItem( btn );

		return editeur;
	}


	/*-------------------------------------*/
	/* Classes internes nommées d'actions */
	/*-------------------------------------*/

	private class ActionOuvertureSection implements ActionListener
	{

		public void actionPerformed( ActionEvent e )
		{
			if ( e.getSource() instanceof SectionDepliable )
			{
				SectionDepliable section = (SectionDepliable) e.getSource();
				if ( section.estDepliee() )
					PanelConfiguration.this.closeAutresSections( section );
				else
					PanelConfiguration.this.majGlueBas();
			}
		}
	}


	private class ActionAjouterAttribut implements ActionListener
	{

		public void actionPerformed( ActionEvent e )
		{
			PanelConfiguration.this.creerItemAttribut( '-', "Numero" );
			PanelConfiguration.this.ctrl.addAttribut();
		}
	}


	private class ActionAjouterMethode implements ActionListener
	{

		public void actionPerformed( ActionEvent e )
		{
			PanelConfiguration.this.creerItemMethode( '-', "Numero" );
			PanelConfiguration.this.ctrl.addMethode();
		}
	}


	private class ActionAjouterConstructeur implements ActionListener
	{

		public void actionPerformed( ActionEvent e )
		{
			PanelConfiguration.this.creerItemConstructeur( '-', "Numero" );
			PanelConfiguration.this.ctrl.addConstructeur();
		}
	}


	private class ActionAjouterConstanteEnum implements ActionListener
	{

		public void actionPerformed( ActionEvent e )
		{
			PanelConfiguration.this.creerItemConstanteEnum( "Numero" );
			PanelConfiguration.this.ctrl.addConstanteEnum();
		}
	}

	public void supprimerMembre( BtnMembreConfig btn )
	{
		int index = btn.getIndexDansSection();

		if ( btn.getSectionParente() == this.sectionAttributs )
			this.ctrl.removeAttribut( index );

		else if ( btn.getSectionParente() == this.sectionMethodes )
			this.ctrl.removeMethode( index );

		else if ( btn.getSectionParente() == this.sectionConstructeurs )
			this.ctrl.removeConstructeur( index );

		else if ( btn.getSectionParente() == this.sectionConstantesEnum )
			this.ctrl.removeConstanteEnum( index );
	}
}
