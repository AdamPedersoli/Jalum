package src.ihm.configuration.membre.panelMembres;

import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationParametreConstructeur;
import src.ihm.configuration.membre.panelMembre.PanelMembre;
import src.ihm.configuration.membre.panelMembre.PanelParametreConstructeur;

public class PanelParametresConstructeur extends PanelMembres
{
    public PanelParametresConstructeur(PanelMembre panelMembre)
    {
        super(panelMembre);
    }

    public void addPanelConfigurationParametre()
    {
        this.addComposant( new PanelConfigurationParametreConstructeur( this ) );
    }

    public void setNomParametreConstructeur( PanelConfigurationParametreConstructeur panel, String nomParametre )
    {
        ( ( PanelParametreConstructeur ) super.panelMembre ).setNomParametreConstructeur( this.lstComposants.indexOf( panel ), nomParametre );
    }

    public void setTypeParametreConstructeur( PanelConfigurationParametreConstructeur panel, String typeParametre )
    {
        ( ( PanelParametreConstructeur ) super.panelMembre ).setTypeParametreConstructeur( this.lstComposants.indexOf( panel ), typeParametre );
    }
}