package src.ihm.configuration.membre.panelMembre;

import java.awt.Component;
import java.awt.event.ActionEvent;
import src.ihm.StyleOutils;
import src.ihm.configuration.PanelConfiguration;
import src.ihm.configuration.membre.btnMembre.BtnAttribut;
import src.ihm.configuration.membre.btnTitre.BtnTitreAttribut;
import src.ihm.configuration.membre.panelMembres.PanelAttributs;

public class PanelAttribut extends PanelMembre
{
	public PanelAttribut(PanelConfiguration panelConfiguration)
	{
		super( panelConfiguration );

		this.setPanelMembres( new PanelAttributs( this ) );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		super.btnTitreMembre = new BtnTitreAttribut();
		StyleOutils.removeStyleBtn( this.btnTitreMembre );
		super.btnAddMembre.setText( "+ Ajouter un attribut" );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );


		this.add( btnTitreMembre, 0 );

		this.btnTitreMembre.addActionListener( this );

		super.setAttributsVisible( !this.estActif );
	}


	public void addAttribut()
	{
		BtnAttribut btnAttribut = new BtnAttribut();
		super.addComposant( btnAttribut );
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == super.btnAddMembre )
		{
			super.setAttributsVisible( true );
			this.addAttribut();
			super.panelConfiguration.addAttribut();
		}

		super.actionPerformed( e );
	}


	public void setNomAttribut( int idxAttribut, String nomAttribut )
	{
		super.panelConfiguration.setNomAttribut( idxAttribut, nomAttribut );
	}


	public void setTypeAttribut( int idxAttribut, String typeAttribut )
	{
		super.panelConfiguration.setTypeAttribut( idxAttribut, typeAttribut );
	}


	public void setEstStatiqueAttribut( int idxAttribut, boolean estStatique )
	{
		super.panelConfiguration.setEstStatiqueAttribut( idxAttribut, estStatique );
	}


	public void setVisibiliteAttribut( int idxAttribut, char visibilite )
	{
		super.panelConfiguration.setVisibiliteAttribut( idxAttribut, visibilite );
	}
}
