package src.ihm.information;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JPanel;

import src.Controleur;
import src.ihm.StyleOutils;
import src.ihm.composants.ItemListeBtn;
import src.ihm.composants.PanelTitre;
import src.ihm.composants.SectionDepliable;

public class PanelArborescence extends JPanel
{
	private Controleur			ctrl;
	private PanelTitre			panelTitre;
	private SectionDepliable	sectionClasses;

	public PanelArborescence(Controleur ctrl)
	{
		this.ctrl = ctrl;

		StyleOutils.setBackground( this, null );
		this.setLayout( new BorderLayout() );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.panelTitre		= new PanelTitre( "Arborescence" );
		this.sectionClasses	= new SectionDepliable( "Nom Dossier", null, null );
		this.sectionClasses.setHauteurs( 100, 150, 400 );
		this.sectionClasses.setDepliee( true );

		StyleOutils.addStyleBorder( this.panelTitre, 1, 1, 0, 1 );
		StyleOutils.addStyleBorder( this.sectionClasses, 0, 1, 1, 1 );

		this.ajouterClasse( 0, "Ethan" );
		this.ajouterClasse( 1, "Alexis" );
		this.ajouterClasse( 2, "Adam" );
		this.ajouterClasse( 3, "Lucas" );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.panelTitre, BorderLayout.NORTH );
		this.add( this.sectionClasses, BorderLayout.CENTER );
	}


	private void ajouterClasse( int idxClasse, String nomClasse )
	{
		BtnClasse btnClasse = new BtnClasse( this.ctrl, idxClasse, nomClasse );
		this.sectionClasses.ajouterItem( btnClasse );
	}


	public void majProjet( String nomDossier, List<String> lstNomsClasses )
	{
		this.sectionClasses.setTitre( nomDossier != null && !nomDossier.isBlank() ? nomDossier : "Projet" );
		this.sectionClasses.vider();

		if ( lstNomsClasses != null )
		{
			for ( int i = 0; i < lstNomsClasses.size(); i++ )
				this.ajouterClasse( i, lstNomsClasses.get( i ) );
		}

		this.sectionClasses.setDepliee( true );
	}


	public void selectionnerClasse( int idxClasse )
	{
		this.sectionClasses.selectionnerIndex( idxClasse );
	}


	public void setNomClasse( int idxClasse, String nomClasse )
	{
		ItemListeBtn item = this.sectionClasses.getItem( idxClasse );
		if ( item != null )
			item.setTexte( nomClasse );
	}
}
