<<<<<<< HEAD
package src.ihm.information.membre.panelMembre;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import src.ihm.StyleOutils;
import src.ihm.information.PanelInformation;
import src.ihm.information.membre.btnMembre.BtnClasse;
import src.ihm.information.membre.btnTitre.BtnTitreFichier;

public class PanelClasse extends PanelMembre
{
	public PanelClasse(PanelInformation panelInformation)
	{
		super( panelInformation );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		super.btnTitreMembre = new BtnTitreFichier( super.panelInformation.getNomProjet() );
		StyleOutils.removeStyleBtn( super.btnTitreMembre );

		super.btnTitreMembre.setMaximumSize( new Dimension( Integer.MAX_VALUE, super.btnTitreMembre.getPreferredSize().height ) );
		super.btnTitreMembre.setAlignmentX( Component.LEFT_ALIGNMENT );

		this.add( super.btnTitreMembre, 0 );

		super.btnTitreMembre.addActionListener( this );

		super.setClassVisible( !super.estActif );

		for ( int cpt = 0 ; cpt < super.panelInformation.getSizeClasse() ; cpt++ )
			this.addClasse( super.panelInformation.getNomClasse( cpt ) );
	}


	public void addClasse( String nomClasse )
	{
		BtnClasse btnClasse = new BtnClasse( nomClasse );
		super.addMembre( btnClasse );
	}


	public void actionPerformed( ActionEvent e )
	{
		super.actionPerformed( e );
	}
}
=======
package src.ihm.information.membre.panelMembre;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import src.ihm.StyleOutils;
import src.ihm.information.PanelInformation;
import src.ihm.information.membre.btnMembre.BtnClasse;
import src.ihm.information.membre.btnTitre.BtnTitreFichier;

public class PanelClasse extends PanelMembre
{
	public PanelClasse(PanelInformation panelInformation)
	{
		super( panelInformation );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		super.btnTitreMembre = new BtnTitreFichier( "Nom Dossier" ); // A récupérer par XML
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
		BtnClasse btnClass = new BtnClasse( nomClasse );
		super.addMembre( btnClass );
	}


	public void actionPerformed( ActionEvent e )
	{
		super.actionPerformed( e );
	}
}
>>>>>>> main
