package src.ihm.configuration.membre.btnMembre;

import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationMethode;

public class BtnMethode extends BtnMembre
{
	public static int cpt = 0;

	public BtnMethode()
	{
		super( cpt++ );

		super.panelConfigurationMembre = new PanelConfigurationMethode();
	}
}
