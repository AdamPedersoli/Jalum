package src.ihm.configuration.membre.panelMembre;

import java.awt.Component;
import java.awt.event.ActionEvent;

import src.ihm.StyleOutils;
import src.ihm.configuration.PanelConfiguration;
import src.ihm.configuration.membre.btnMembre.BtnConstructeur;
import src.ihm.configuration.membre.btnTitre.BtnTitreConstructeur;
import src.ihm.configuration.membre.panelMembres.PanelConstructeurs;

public class PanelConstructeur extends PanelMembre
{
	public PanelConstructeur(PanelConfiguration panelConfiguration)
	{
		super( panelConfiguration );
		this.setPanelMembres( new PanelConstructeurs( this ) );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		super.btnTitreMembre = new BtnTitreConstructeur();
		StyleOutils.removeStyleBtn( this.btnTitreMembre );
		super.btnAddMembre.setText( "+ Ajouter un constructeur" );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );

		this.add( btnTitreMembre, 0 );

		this.btnTitreMembre.addActionListener( this );

		super.setAttributsVisible( !this.estActif );
	}


	public void addMethode()
	{
		BtnConstructeur btnMethode = new BtnConstructeur();
		super.addComposant( btnMethode );
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == super.btnAddMembre )
		{
			super.setAttributsVisible( true );
			this.addMethode();
			super.panelConfiguration.addConstructeur();
		}

		super.actionPerformed( e );
	}


	public void setVisibiliteConstructeur( int idxConstructeur, char visibilite )
	{
		super.panelConfiguration.setVisibiliteConstructeur( idxConstructeur, visibilite );
	}

	// ----------------------------------- //
	// Modification de la classe Parametre //
	// ----------------------------------- //


	public void addParametreConstructeur( int idxConstructeur )
	{
		this.panelConfiguration.addParametreConstructeur( idxConstructeur );
	}


	public void setNomParametreConstructeur( int idxMethode, int idxParametre, String nomParametre )
	{
		this.panelConfiguration.setNomParametreConstructeur( idxMethode, idxParametre, nomParametre );
	}


	public void setTypeParametreConstructeur( int idxMethode, int idxParametre, String typeParametre )
	{
		this.panelConfiguration.setTypeParametreConstructeur( idxMethode, idxParametre, typeParametre );
	}
}
