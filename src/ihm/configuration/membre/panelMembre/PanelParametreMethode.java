
package src.ihm.configuration.membre.panelMembre;

import java.awt.event.ActionEvent;
import src.ihm.StyleOutils;
import src.ihm.configuration.membre.btnTitre.BtnTitreParametre;
import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationMethode;
import src.ihm.configuration.membre.panelMembres.PanelParametresMethode;

public class PanelParametreMethode extends PanelMembre
{
    private PanelConfigurationMethode panelConfigurationMethode;

    public PanelParametreMethode( PanelConfigurationMethode panelConfigurationMethode )
    {
        super( null );
        this.setPanelMembres( new PanelParametresMethode(this) );

        this.panelConfigurationMethode = panelConfigurationMethode;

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
            ( ( PanelParametresMethode ) super.panelMembres ).addPanelConfigurationParametre();

            this.setAttributsVisible( true );
        }
        else if (e.getSource() == this.btnTitreMembre)
        {
            this.setAttributsVisible(!this.estActif);
        }
    }

    @Override
    public void setAttributsVisible(boolean estVisible)
    {
        this.estActif = estVisible;

        if (estVisible)
        {
            if (this.spMembres.getParent() != this)
                this.add(this.spMembres, 1);

            super.setHauteur(150);

            this.btnTitreMembre.setIconFlecheBas();
        }
        else
        {
            this.remove(this.spMembres);

            super.setHauteur(70);

            this.btnTitreMembre.setIconFlecheGauche();
        }

        this.setAlignmentX(CENTER_ALIGNMENT);

        this.revalidate();
        this.repaint();
    }

    public void setNomParametreMethode( int idxParametre, String nomParametre )
    {
        this.panelConfigurationMethode.setNomParametreMethode( idxParametre, nomParametre );
    }

    public void setTypeParametreMethode( int idxParametre, String nomParametre )
    {
        this.panelConfigurationMethode.setTypeParametreMethode( idxParametre, nomParametre );
    }
}
