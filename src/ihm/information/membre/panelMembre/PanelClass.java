package src.ihm.information.membre.panelMembre;

import java.awt.Component;
import java.awt.Dimension;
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

		super.btnTitreMembre.setMaximumSize( new Dimension( Integer.MAX_VALUE, super.btnTitreMembre.getPreferredSize().height ) );
		super.btnTitreMembre.setAlignmentX( Component.LEFT_ALIGNMENT );

		this.add( super.btnTitreMembre, 0 );

		super.btnTitreMembre.addActionListener( this );

		super.setClassVisible( !super.estActif );

		this.addClass( "Ethan" );
		this.addClass( "Alexis" );
		this.addClass( "Adam" );
		this.addClass( "Lucas" );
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
