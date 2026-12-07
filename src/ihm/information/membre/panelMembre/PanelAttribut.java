package src.ihm.information.membre.panelMembre;


import java.awt.event.ActionEvent;

import src.ihm.StyleOutils;


public class PanelAttribut extends PanelMembre
{
	public PanelAttribut()
	{
		super( panelConfiguration );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		super.btnAcceuil = new BtnAcceuilAttribut();
		StyleOutils.removeStyleBtn( this.btnAcceuil );
		super.btnAddMembre.setText( "+ Ajouter un attribut" );

		this.add( btnAcceuil, 0 );

		this.btnAcceuil.addActionListener( this );

		super.setAttributsVisible( !this.estActif );
	}


	public void addAttribut()
	{
		BtnAttribut btnAttribut = new BtnAttribut();
		super.addMembre( btnAttribut );
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == super.btnAddMembre )
		{
			super.setAttributsVisible( true );
			this.addAttribut();
		}

		super.actionPerformed( e );
	}
}
