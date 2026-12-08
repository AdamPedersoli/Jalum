package src.ihm.information.membre.panelMembre;

import java.awt.event.ActionEvent;

import src.ihm.StyleOutils;
import src.ihm.information.membre.btnMembre.BtnClass;
import src.ihm.information.PanelArborescence;
import src.ihm.information.membre.btnTitre.BtnTitrleFichier;

public class PanelClass extends PanelMembre
{
	public PanelClass(PanelArborescence panelArborescence)
	{
		super( panelArborescence );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		super.btnTitreMembre = new BtnTitrleFichier( "Nom Dossier" ); // A récupérer par XML
		StyleOutils.removeStyleBtn( super.btnTitreMembre );

		this.add( super.btnTitreMembre, 0 );

		super.btnTitreMembre.addActionListener( this );

		super.setClassVisible( !super.estActif );
	}


	public void addClass( String nomClasse )
	{
		BtnClass btnClass = new BtnClass( nomClasse );
		super.addMembre( btnClass );
	}


	public void actionPerformed( ActionEvent e )
	{
		super.actionPerformed( e );
	}
}
