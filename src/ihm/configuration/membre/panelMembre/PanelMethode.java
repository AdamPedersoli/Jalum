package src.ihm.configuration.membre.panelMembre;

import java.awt.Component;
import java.awt.event.ActionEvent;

import src.ihm.StyleOutils;
import src.ihm.configuration.PanelConfiguration;
import src.ihm.configuration.membre.btnMembre.BtnMethode;
import src.ihm.configuration.membre.btnTitre.BtnTitreMethode;
import src.ihm.configuration.membre.panelMembres.PanelMethodes;

public class PanelMethode extends PanelMembre
{
	public PanelMethode(PanelConfiguration panelConfiguration)
	{
		super( panelConfiguration );
		this.setPanelMembres( new PanelMethodes( this ) );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		super.btnTitreMembre = new BtnTitreMethode();
		StyleOutils.removeStyleBtn( this.btnTitreMembre );
		super.btnAddMembre.setText( "+ Ajouter une methode" );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );

		this.add( btnTitreMembre, 0 );

		this.btnTitreMembre.addActionListener( this );

		super.setAttributsVisible( !this.estActif );
	}


	public void addMethode()
	{
		BtnMethode btnMethode = new BtnMethode();
		super.addComposant( btnMethode );
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == super.btnAddMembre )
		{
			super.setAttributsVisible( true );
			this.addMethode();
			super.panelConfiguration.addMethode();
		}

		super.actionPerformed( e );
	}


	public void setNomMethode( int idxMethode, String nomMethode )
	{
		super.panelConfiguration.setNomMethode( idxMethode, nomMethode );
	}


	public void setVisibiliteMethode( int idxMethode, char visibilite )
	{
		this.panelConfiguration.setVisibiliteMethode( idxMethode, visibilite );
	}


	public void setEstAbstraiteMethode( int idxMethode, boolean estAbstraite )
	{
		this.panelConfiguration.setEstAbstraiteMethode( idxMethode, estAbstraite );
	}


	public void setEstStatiqueMethode( int idxMethode, boolean estStatique )
	{
		this.panelConfiguration.setEstStatiqueMethode( idxMethode, estStatique );
	}


	public void setEstConstanteMethode( int idxMethode, boolean estConstante )
	{
		this.panelConfiguration.setEstConstanteMethode( idxMethode, estConstante );
	}


	public void setEstSyncroMethode( int idxMethode, boolean estSyncro )
	{
		this.panelConfiguration.setEstSyncroMethode( idxMethode, estSyncro );
	}


	public void setTypeRetourMethode( int idxMethode, String typeRetour )
	{
		this.panelConfiguration.setTypeRetourMethode( idxMethode, typeRetour );
	}

	// ----------------------------------- //
	// Modification de la classe Parametre //
	// ----------------------------------- //


	public void addParametreMethode( int idxMethode )
	{
		this.panelConfiguration.addParametreMethode( idxMethode );
	}


	public void setNomParametreMethode( int idxMethode, int idxParametre, String nomParametre )
	{
		this.panelConfiguration.setNomParametreMethode( idxMethode, idxParametre, nomParametre );
	}


	public void setTypeParametreMethode( int idxMethode, int idxParametre, String typeParametre )
	{
		this.panelConfiguration.setTypeParametreMethode( idxMethode, idxParametre, typeParametre );
	}
}
