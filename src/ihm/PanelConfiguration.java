package src.ihm.configuration;

import javax.swing.JPanel;
import src.ihm.Frame;
import src.ihm.configuration.PanelInfo;
import src.ihm.configuration.PanelPresentation;
import src.ihm.configuration.membre.panelMembre.PanelAttribut;
import src.ihm.configuration.membre.panelMembre.PanelMethode;

public class PanelConfiguration extends JPanel
{
    private Frame frame;
    private PanelTitre panelTitre;
    private PanelPresentation panelPresentation;
    private PanelInfo panelInfo;
    private PanelAttribut panelAttribut;
    private PanelMethode panelMethode;

    public PanelConfiguration(Frame frame)
    {
        this.frame = frame;

        // Initialisation des sous-panels
        this.panelTitre = new PanelTitre();
        this.panelPresentation = new PanelPresentation();
        this.panelInfo = new PanelInfo();
        this.panelAttribut = new PanelAttribut();
        this.panelMethode = new PanelMethode();

        // Ajout des composants (à adapter selon le Layout choisi, ex: BorderLayout,
        // GridBagLayout, BoxLayout...)
        this.add(this.panelTitre);
        this.add(this.panelPresentation);
        this.add(this.panelInfo);
        this.add(this.panelAttribut);
        this.add(this.panelMethode);
    }
}