package src.ihm.configuration.membre.panelMembres;

import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationParametreMethode;
import src.ihm.configuration.membre.panelMembre.PanelMembre;
import src.ihm.configuration.membre.panelMembre.PanelParametreMethode;

public class PanelParametresMethode extends PanelMembres
{
    public PanelParametresMethode(PanelMembre panelMembre)
    {
        super(panelMembre);
    }

    public void addPanelConfigurationParametre()
    {
        this.addComposant( new PanelConfigurationParametreMethode( this ) );
    }

    public void setNomParametreMethode( PanelConfigurationParametreMethode panel, String nomParametre )
    {
        ( ( PanelParametreMethode ) super.panelMembre ).setNomParametreMethode( this.lstComposants.indexOf( panel ), nomParametre );
    }

    public void setTypeParametreMethode( PanelConfigurationParametreMethode panel, String typeParametre )
    {
        ( ( PanelParametreMethode ) super.panelMembre ).setTypeParametreMethode( this.lstComposants.indexOf( panel ), typeParametre );
    }
}