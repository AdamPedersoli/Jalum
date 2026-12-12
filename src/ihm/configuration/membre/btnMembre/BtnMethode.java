package src.ihm.configuration.membre.btnMembre;

import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationMethode;
import src.ihm.configuration.membre.panelMembres.PanelMethodes;

public class BtnMethode extends BtnMembre
{
	public BtnMethode()
	{
		super();

		super.panelConfigurationMembre = new PanelConfigurationMethode( this );
	}


	public void setNomMethode( String nomMethode )
	{
		((PanelMethodes) super.panelMembres).setNomMethode( this, nomMethode );
	}


	public void setVisibiliteMethode( char visibilite )
	{
		((PanelMethodes) super.panelMembres).setVisibiliteMethode( this, visibilite );
	}


	public void setEstAbstraiteMethode( boolean estAbstraite )
	{
		((PanelMethodes) super.panelMembres).setEstAbstraiteMethode( this, estAbstraite );
	}


	public void setEstStatiqueMethode( boolean estStatique )
	{
		((PanelMethodes) super.panelMembres).setEstStatiqueMethode( this, estStatique );
	}


	public void setEstConstanteMethode( boolean estConstante )
	{
		((PanelMethodes) super.panelMembres).setEstConstanteMethode( this, estConstante );
	}


	public void setEstSyncroMethode( boolean estSyncro )
	{
		((PanelMethodes) super.panelMembres).setEstSyncroMethode( this, estSyncro );
	}


	public void setTypeRetourMethode( String typeRetour )
	{
		((PanelMethodes) super.panelMembres).setTypeRetourMethode( this, typeRetour );
	}

	// ----------------------------------- //
	// Modification de la classe Parametre //
	// ----------------------------------- //


	public void addParametreMethode()
	{
		((PanelMethodes) super.panelMembres).addParametreMethode( this );
	}


	public void setNomParametreMethode( int idxParametre, String nomParametre )
	{
		((PanelMethodes) super.panelMembres).setNomParametreMethode( this, idxParametre, nomParametre );
	}


	public void setTypeParametreMethode( int idxParametre, String typeParametre )
	{
		((PanelMethodes) super.panelMembres).setTypeParametreMethode( this, idxParametre, typeParametre );
	}
}
