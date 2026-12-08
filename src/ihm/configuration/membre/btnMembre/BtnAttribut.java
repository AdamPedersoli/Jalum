package src.ihm.configuration.membre.btnMembre;

import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationAttribut;

public class BtnAttribut extends BtnMembre
{
    private static int cpt = 0;

	public BtnAttribut()
	{
		super( cpt++ );
		
		super.panelConfigurationMembre = new PanelConfigurationAttribut();
	}
}
