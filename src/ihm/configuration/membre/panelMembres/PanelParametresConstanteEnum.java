package src.ihm.configuration.membre.panelMembres;

import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationParametreConstanteEnum;
import src.ihm.configuration.membre.panelMembre.PanelMembre;
import src.ihm.configuration.membre.panelMembre.PanelParametreConstanteEnum;

public class PanelParametresConstanteEnum extends PanelMembres
{
    public PanelParametresConstanteEnum(PanelMembre panelMembre)
    {
        super(panelMembre);
    }

    public void addPanelConfigurationParametre()
    {
        this.addComposant( new PanelConfigurationParametreConstanteEnum( this ) );
    }

    public void setNomParametreConstanteEnum( PanelConfigurationParametreConstanteEnum panel, String nomParametre )
    {
        ( ( PanelParametreConstanteEnum ) super.panelMembre ).setNomParametreConstanteEnum( this.lstComposants.indexOf( panel ), nomParametre );
    }
}