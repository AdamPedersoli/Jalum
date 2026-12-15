package src.ihm.configuration.membre.btnMembre;

import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationAttribut;
import src.ihm.configuration.membre.panelMembres.PanelAttributs;

public class BtnAttribut extends BtnMembre
{
	public BtnAttribut()
	{
		super();

		super.panelConfigurationMembre = new PanelConfigurationAttribut( this );
	}


	public void setNomAttribut( String nomAttribut )
	{
		((PanelAttributs) super.panelMembres).setNomAttribut( this, nomAttribut );
	}


	public void setTypeAttribut( String typeAttribut )
	{
		((PanelAttributs) super.panelMembres).setTypeAttribut( this, typeAttribut );
	}


	public void setVisibiliteAttribut( char visibilite )
	{
		((PanelAttributs) super.panelMembres).setVisibiliteAttribut( this, visibilite );
	}


	public void addProprieteAttribut( String propriete )
	{
		((PanelAttributs) super.panelMembres).addProprieteAttribut( this, propriete );
	}


	public void setProprieteAttribut( int idxPropriete, String propriete )
	{
		((PanelAttributs) super.panelMembres).setProprieteAttribut( this, idxPropriete, propriete );
	}


	public void removeProprieteAttribut( String propriete )
	{
		((PanelAttributs) super.panelMembres).removeProprieteAttribut( this, propriete );
	}


	public void addStereotypeAttribut( String stereotype )
	{
		((PanelAttributs) super.panelMembres).addStereotypeAttribut( this, stereotype );
	}


	public void setStereotypeAttribut( int idxStereotype, String stereotype )
	{
		((PanelAttributs) super.panelMembres).setStereotypeAttribut( this, idxStereotype, stereotype );
	}


	public void removeStereotypeAttribut( String stereotype )
	{
		((PanelAttributs) super.panelMembres).removeStereotypeAttribut( this, stereotype );
	}
}
