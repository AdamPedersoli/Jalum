package src.ihm.information;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.JPanel;
import src.Controleur;
import src.ihm.StyleOutils;

public class PanelInformation extends JPanel
{
	private PanelArborescence	panelArborescence;
	private PanelRelations		panelRelations;

	public PanelInformation(Controleur ctrl)
	{
		StyleOutils.setBackground( this, null );
		this.setLayout( new GridLayout( 2, 1 ) );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.panelArborescence = new PanelArborescence( ctrl );
		this.panelRelations = new PanelRelations( ctrl );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.panelArborescence );
		this.add( this.panelRelations );

		this.setPreferredSize( new Dimension( 350, Integer.MAX_VALUE ) );
	}


	public void majProjet( String nomDossier, List<String> lstNomsClasses )
	{
		this.panelArborescence.majProjet( nomDossier, lstNomsClasses );
		this.panelRelations.setNomsClasses( lstNomsClasses );
	}


	public void majRelations( int nbHeritages, int nbImplementations, int nbAssociations )
	{
		this.panelRelations.majRelations( nbHeritages, nbImplementations, nbAssociations );
	}


	public void chargerRelations( List<String[]> heritages, List<String[]> implementations, List<String[]> associations )
	{
		this.panelRelations.chargerRelations( heritages, implementations, associations );
	}


	public void selectionnerClasse( int idxClasse )
	{
		this.panelArborescence.selectionnerClasse( idxClasse );
	}


	public void setNomClasse( int idxClasse, String nomClasse )
	{
		this.panelArborescence.setNomClasse( idxClasse, nomClasse );
	}


	public void setOccurenceText( int nbOccurence )
	{
		this.panelRelations.setOccurenceText( nbOccurence );
	}


	public char getTypeRelation()
	{
		return this.panelRelations.getTypeRelation();
	}
}
