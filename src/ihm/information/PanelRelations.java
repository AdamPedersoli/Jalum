package src.ihm.information;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JPanel;

import src.ihm.StyleOutils;
import src.ihm.composants.ItemListeBtn;
import src.ihm.composants.PanelTitre;
import src.ihm.composants.SectionDepliable;

public class PanelRelations extends JPanel
{
	private PanelTitre			panelTitre;
	private PanelTitre			panelOccurence;
	private SectionDepliable	sectionRelations;

	private BtnRelation			btnHeritage;
	private BtnRelation			btnImplementation;
	private BtnRelation			btnAssociation;

	public PanelRelations()
	{
		StyleOutils.setBackground( this, null );
		this.setLayout( new BorderLayout() );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		JPanel panelHaut = new JPanel( new FlowLayout( FlowLayout.CENTER, 0, 0 ) );

		this.panelTitre			= new PanelTitre( "Relations" );
		this.panelOccurence		= new PanelTitre( String.valueOf( 6 ) );

		this.sectionRelations	= new SectionDepliable( null, null, null );
		this.sectionRelations.setEnteteVisible( false );
		this.sectionRelations.setHauteurs( 150, 150, 400 );
		this.sectionRelations.setDepliee( true );

		this.btnHeritage		= new BtnRelation( "Heritage", 'H', 4 );
		this.btnImplementation	= new BtnRelation( "Implementation", 'I', 2 );
		this.btnAssociation		= new BtnRelation( "Association", 'A', 0 );

		this.sectionRelations.ajouterItem( this.btnHeritage );
		this.sectionRelations.ajouterItem( this.btnImplementation );
		this.sectionRelations.ajouterItem( this.btnAssociation );

		StyleOutils.addStyleBorder( panelHaut, 0, 1, 0, 1 );
		StyleOutils.addStyleBorder( this.sectionRelations, 0, 1, 1, 1 );
		StyleOutils.setBackground( panelHaut, null );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		panelHaut.add( this.panelTitre );
		panelHaut.add( this.panelOccurence );

		this.add( panelHaut, BorderLayout.NORTH );
		this.add( this.sectionRelations, BorderLayout.CENTER );
	}


	public void setOccurenceText( int nbOccurence )
	{
		this.panelOccurence.setOccurenceText( nbOccurence );
	}


	public void majRelations( int nbHeritages, int nbImplementations, int nbAssociations )
	{
		this.btnHeritage.setNbOccurences( nbHeritages );
		this.btnImplementation.setNbOccurences( nbImplementations );
		this.btnAssociation.setNbOccurences( nbAssociations );
		this.setOccurenceText( nbHeritages + nbImplementations + nbAssociations );
	}


	public char getTypeRelation()
	{
		ItemListeBtn itemActif = this.sectionRelations.getItemActif();
		if ( itemActif instanceof BtnRelation )
			return ((BtnRelation) itemActif).getTypeRelation();

		return '\0';
	}
}
