
package src.ihm.configuration.membre.panelMembre;

import java.awt.Dimension;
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

    public void setNomParametreMethode( int idxParametre, String nomParametre )
    {
        //idxClasse, idxMethode, idxParametre
        this.panelConfigurationMethode.setNomParametreMethode( idxParametre, nomParametre );
    }

    public void setTypeParametreMethode( int idxParametre, String nomParametre )
    {
        this.panelConfigurationMethode.setTypeParametreMethode( idxParametre, nomParametre );
    }
}
