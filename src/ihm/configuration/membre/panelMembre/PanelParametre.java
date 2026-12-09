
package src.ihm.configuration.membre.panelMembre;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import src.ihm.StyleOutils;
import src.ihm.configuration.membre.btnTitre.BtnTitreParametre;
import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationParametre;

public class PanelParametre extends PanelMembre
{
    public PanelParametre()
    {
        super();

        this.btnTitreMembre = new BtnTitreParametre();

        StyleOutils.removeStyleBtn(this.btnTitreMembre);
        this.btnAddMembre.setText("+ Ajouter un paramètre");

        this.add(this.btnTitreMembre, 0);

        this.btnTitreMembre.addActionListener(this);

        this.setAttributsVisible(false);
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == this.btnAddMembre)
        {
            PanelConfigurationParametre panel =
                new PanelConfigurationParametre();

            this.addComposant(panel);

            this.setAttributsVisible( true );
        }
        else if (e.getSource() == this.btnTitreMembre)
        {
            this.setAttributsVisible(!this.estActif);
        }
    }

    @Override
    protected void setAttributsVisible(boolean estVisible)
    {
        this.estActif = estVisible;

        if (estVisible)
        {
            if (this.spMembres.getParent() != this)
                this.add(this.spMembres, 1);

            this.setMinimumSize(new Dimension(0, 150));
            this.setPreferredSize(new Dimension(getPreferredSize().width, 150));
            this.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

            this.btnTitreMembre.setIconFlecheBas();
        }
        else
        {
            this.remove(this.spMembres);

            this.setMinimumSize(new Dimension(0, 70));
            this.setPreferredSize(new Dimension(getPreferredSize().width, 70));
            this.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));

            this.btnTitreMembre.setIconFlecheGauche();
        }

        this.setAlignmentX(CENTER_ALIGNMENT);

        this.revalidate();
        this.repaint();
    }
}
