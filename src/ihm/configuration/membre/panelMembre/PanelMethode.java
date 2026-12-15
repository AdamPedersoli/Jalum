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


	public void addProprieteMethode( int idxMethode, String propriete )
	{
		super.panelConfiguration.addProprieteMethode( idxMethode, propriete );
	}


	public void setProprieteMethode( int idxMethode, int idxPropriete, String propriete )
	{
		super.panelConfiguration.setProprieteMethode( idxMethode, idxPropriete, propriete );
	}


	public void removeProprieteMethode( int idxMethode, String propriete )
	{
		super.panelConfiguration.removeProprieteMethode( idxMethode, propriete );
	}


	public void addStereotypeMethode( int idxMethode, String stereotype )
	{
		super.panelConfiguration.addStereotypeMethode( idxMethode, stereotype );
	}


	public void setStereotypeMethode( int idxMethode, int idxStereotype, String stereotype )
	{
		super.panelConfiguration.setStereotypeMethode( idxMethode, idxStereotype, stereotype );
	}


	public void removeStereotypeMethode( int idxMethode, String stereotype )
	{
		super.panelConfiguration.removeStereotypeMethode( idxMethode, stereotype );
	}
}
