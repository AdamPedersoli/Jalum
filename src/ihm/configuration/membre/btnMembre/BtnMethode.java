package src.ihm.configuration.membre.btnMembre;

import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationMethode;
import src.ihm.configuration.membre.panelMembres.PanelAttributs;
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


	public void setTypeRetourMethode( String typeRetour )
	{
		((PanelMethodes) super.panelMembres).setTypeRetourMethode( this, typeRetour );
	}


	public void addProprieteMethode( String propriete )
	{
		((PanelMethodes) super.panelMembres).addProprieteMethode( this, propriete );
	}


	public void setProprieteMethode( int idxPropriete, String propriete )
	{
		((PanelMethodes) super.panelMembres).setProprieteMethode( this, idxPropriete, propriete );
	}


	public void removeProprieteMethode( String propriete )
	{
		((PanelMethodes) super.panelMembres).removeProprieteMethode( this, propriete );
	}


	public void addStereotypeMethode( String stereotype )
	{
		((PanelMethodes) super.panelMembres).addStereotypeMethode( this, stereotype );
	}


	public void setStereotypeMethode( int idxStereotype, String stereotype )
	{
		((PanelMethodes) super.panelMembres).setStereotypeMethode( this, idxStereotype, stereotype );
	}


	public void removeStereotypeMethode( String stereotype )
	{
		((PanelMethodes) super.panelMembres).removeStereotypeMethode( this, stereotype );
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
