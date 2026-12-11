
package src.ihm.configuration.membre.panelMembre;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import src.ihm.StyleOutils;
import src.ihm.configuration.PanelConfiguration;
import src.ihm.configuration.membre.btnMembre.BtnMembre;
import src.ihm.configuration.membre.btnTitre.BtnTitreMembre;
import src.ihm.configuration.membre.panelMembres.PanelMembres;

public class PanelMembre extends JPanel implements ActionListener
{
    private static final int HAUTEUR_REPLIE = 100;
    private static final int HAUTEUR_MIN_OUVERT = 150;

    protected PanelConfiguration panelConfiguration;

    protected BtnTitreMembre btnTitreMembre;
    protected boolean estActif;

    protected PanelMembres panelMembres;
    protected JScrollPane spMembres;

    protected JButton btnAddMembre;

    protected PanelMembre( PanelConfiguration panelConfiguration )
    {
        this.estActif = false;
        this.panelConfiguration = panelConfiguration;

        StyleOutils.setBackground(this, null);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        this.spMembres = new JScrollPane(this.panelMembres);
        this.btnAddMembre = new JButton();

        StyleOutils.addStyleScrollPane(this.spMembres);
        StyleOutils.addStyleBtnAdd(this.btnAddMembre);

        this.add(this.spMembres);
        this.add(this.btnAddMembre);

        this.btnAddMembre.addActionListener(this);

        this.setHauteur(HAUTEUR_REPLIE);
    }

    public void addComposant(JComponent composant)
    {
        this.panelMembres.addComposant(composant);

        if (composant instanceof BtnMembre && this.btnTitreMembre != null)
            this.btnTitreMembre.setTxtNb(this.panelMembres.getTailleBtnMembre());
    }

    protected void setHauteur(int hauteur)
    {
        this.setMinimumSize(new Dimension(Integer.MAX_VALUE, hauteur));
        this.setMaximumSize(new Dimension(Integer.MAX_VALUE, hauteur));
    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == this.btnTitreMembre)
            this.setAttributsVisible(!this.estActif);
    }

    public void setAttributsVisible(boolean estVisible)
    {
        this.estActif = estVisible;

        if (estVisible)
        {
            if (this.spMembres.getParent() != this)
                this.add(this.spMembres, 1);

            this.setHauteur(HAUTEUR_MIN_OUVERT);

            if (this.btnTitreMembre != null)
                this.btnTitreMembre.setIconFlecheBas();

            this.panelConfiguration.closePanelMembre( this );
        }
        else
        {
            this.remove(this.spMembres);

            this.setHauteur(HAUTEUR_REPLIE);

            if (this.btnTitreMembre != null)
                this.btnTitreMembre.setIconFlecheGauche();
        }

        this.revalidate();
        this.repaint();
    }

    protected void setPanelMembres(PanelMembres panelMembres)
    {
        this.panelMembres = panelMembres;
        this.spMembres.setViewportView(panelMembres);
    }
}
