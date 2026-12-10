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
		( (PanelAttributs) super.panelMembres ).setNomAttribut(nomAttribut);
	}

	public void setTypeAttribut( String typeAttribut )
	{
		( (PanelAttributs) super.panelMembres ).setTypeAttribut(typeAttribut);
	}

	public void setEstStatiqueAttribut( boolean estStatique )
	{
		( (PanelAttributs) super.panelMembres ).setEstStatiqueAttribut(estStatique);
	}

	public void setVisibiliteAttribut( char visibilite )
	{
		( (PanelAttributs) super.panelMembres ).setVisibiliteAttribut(visibilite);
	}
}
