package src.ihm.information.membre.panelMembre;

import src.ihm.Relation;

import src.ihm.information.membre.btnMembre.BtnMembre;
import src.ihm.information.PanelInformation;
import src.ihm.information.membre.btnMembre.BtnRelation;

public class PanelRelation extends PanelMembre
{
	public PanelRelation(PanelInformation panelInformation)
	{
		super( panelInformation );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/

		this.addRelation( "Heritage", 4 ); // 4 valeur de test
		this.addRelation( "Implementation", 2 ); // 2 valeur de test
		this.addRelation( "Association", 0 ); // 0 valeur de test
	}


	public void addRelation( String nomClasse, int nbOccurence )
	{
		BtnRelation btnRelation = new BtnRelation( nomClasse, String.valueOf( nbOccurence ) );
		super.addMembre( btnRelation );
	}


	public Relation getRelation()
	{
		BtnMembre btnActif = this.panelMembres.getBtnActif();
		return (btnActif != null) ? btnActif.getRelation() : null;

	}
}
