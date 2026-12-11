package src.ihm.configuration.membre.btnMembre;

import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationConstanteEnum;
import src.ihm.configuration.membre.panelMembre.PanelConstanteEnum;
import src.ihm.configuration.membre.panelMembres.PanelConstantesEnum;
import src.ihm.configuration.membre.panelMembres.PanelConstructeurs;

public class BtnConstanteEnum extends BtnMembre
{
	public BtnConstanteEnum()
	{
		super();

		super.panelConfigurationMembre = new PanelConfigurationConstanteEnum(this);
	}

    // ----------------------------------- //
    // Modification de la classe Parametre //
    // ----------------------------------- //

    public void setNomParametreConstanteEnum( int idxParametre, String nomParametre )
    {
        ( ( PanelConstantesEnum ) super.panelMembres ).setNomParametreConstanteEnum( idxParametre, nomParametre );
    }
}
