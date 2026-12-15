package src.ihm.information;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JPanel;
import src.ihm.PanelTitre;
import src.ihm.StyleOutils;
import src.ihm.information.membre.panelMembre.PanelRelation;

import src.ihm.Relation;

public class PanelRelations extends JPanel
{
	private PanelTitre		panelTitre;
	private PanelRelation	panelRelation;
	private PanelTitre		panelOccurence;


	public PanelRelations(PanelInformation panelInformation)
	{
		StyleOutils.setBackground( this, null );
		this.setLayout( new BorderLayout() );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		JPanel panelHaut = new JPanel( new FlowLayout( FlowLayout.CENTER, 0, 0 ) );

		this.panelTitre = new PanelTitre( "Relations" );
		this.panelOccurence = new PanelTitre( String.valueOf( 6 ) ); // Valeur test
		this.panelRelation = new PanelRelation( panelInformation );

		StyleOutils.addStyleBorder( panelHaut, 0, 1, 0, 1 );
		StyleOutils.addStyleBorder( this.panelRelation, 0, 1, 1, 1 );
		StyleOutils.setBackground( panelHaut, null );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		panelHaut.add( this.panelTitre );
		panelHaut.add( this.panelOccurence );

		this.add( panelHaut, BorderLayout.NORTH );
		this.add( this.panelRelation, BorderLayout.CENTER );
	}


	public void setOccurenceText( int nbOccurence )
	{
		this.panelOccurence.setOccurenceText( nbOccurence );
	}


	public Relation getRelation()
	{
		return this.panelRelation.getRelation();
	}


}
