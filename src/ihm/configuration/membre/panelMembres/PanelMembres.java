
package src.ihm.configuration.membre.panelMembres;

import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;
import src.ihm.StyleOutils;
import src.ihm.configuration.membre.btnMembre.BtnConstructeur;
import src.ihm.configuration.membre.btnMembre.BtnMembre;
import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationMembre;
import src.ihm.configuration.membre.panelMembre.PanelMembre;

public class PanelMembres extends JPanel
{
    protected PanelMembre panelMembre;
    protected List<JComponent> lstComposants;

    public PanelMembres(PanelMembre panelMembre)
    {
        this.panelMembre = panelMembre;
        this.lstComposants = new ArrayList<>();

        StyleOutils.setBackground(this, null);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    }

    public int getTaille()
    {
        return this.lstComposants.size();
    }

    public int getTailleBtnMembre()
    {
        int taille = 0;

        for (JComponent composant : this.lstComposants)
            if (composant instanceof BtnMembre)
                taille++;

        return taille;
    }

    public JComponent getComposant(int indice)
    {
        return this.lstComposants.get(indice);
    }

    public BtnMembre getBtnMembre(int indice)
    {
        int cpt = 0;

        for (JComponent composant : this.lstComposants)
            if (composant instanceof BtnMembre btnMembre)
            {
                if (cpt == indice)
                    return btnMembre;

                cpt++;
            }

        return null;
    }

    public void addComposant(JComponent composant)
    {
        this.lstComposants.add(composant);

        if (composant instanceof BtnMembre btnMembre )
            btnMembre.setPanelMembres(this);
    
        if (composant instanceof BtnConstructeur btnConstructeur )
            btnConstructeur.setPanelMembres(this);

        composant.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 0));

        this.add(composant);

        this.revalidate();
        this.repaint();
    }

    public void setActivBtn(JButton btn)
    {
        for (JComponent composant : this.lstComposants)
            if (composant instanceof BtnMembre btnMembre)
                btnMembre.btnActif(
                    btnMembre.getBtn() == btn && btnMembre.getActif()
                );
    }

    public void setPanelConfigurationAttributVisible(
        BtnMembre btnMembre,
        PanelConfigurationMembre panelConfigurationAttribut,
        boolean estVisible)
    {
        int indice = this.lstComposants.indexOf(btnMembre);

        if (indice == -1)
            return;

        if (estVisible)
        {
            if (panelConfigurationAttribut.getParent() != this)
                this.add(panelConfigurationAttribut, indice + 1);
        }
        else
            this.remove(panelConfigurationAttribut);

        this.revalidate();
        this.repaint();
    }

    public void setPanelMembre()
    {
        this.panelMembre.setAttributsVisible( true );
    }

    protected int getIdxMembre( PanelMembres panelMembres )
    {
        return lstComposants.indexOf( panelMembres );
    }
    
}
