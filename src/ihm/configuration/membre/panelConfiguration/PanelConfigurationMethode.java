package src.ihm.configuration.membre.panelConfiguration;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Component;
import java.awt.Dimension;

import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import src.ihm.PanelTitre;
import src.ihm.StyleOutils;
import src.ihm.configuration.choix.PanelChoix;
import src.ihm.configuration.choix.PanelChoixVisibilite;
import src.ihm.configuration.membre.btnTitre.BtnTitreParametre;
import src.ihm.configuration.membre.panelMembre.PanelMembre;
import src.ihm.configuration.membre.panelMembre.PanelParametre;
import src.metier.Visibilite;

public class PanelConfigurationMethode extends PanelConfigurationMembre
{
    public PanelConfigurationMethode()
    {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        StyleOutils.setBackground(this, null);

        JPanel panelNom = new JPanel(new BorderLayout());

        StyleOutils.setBackground(panelNom, null);

        JLabel lblNom = new JLabel("Nom");

        JTextField txtNom = StyleOutils.getTxt();

        StyleOutils.addSyleTxt(txtNom);

        ////////////////////////////////

        JPanel panelVisibilite = new JPanel(new BorderLayout());
        StyleOutils.setBackground(panelVisibilite, null);

        JLabel lblVisibilite = new JLabel("Déclaration");

        JComboBox<PanelChoix> cmbVisibilite = StyleOutils.getCombo();
        cmbVisibilite.setRenderer(StyleOutils.getLstCellRend());

        cmbVisibilite.addItem(new PanelChoixVisibilite(this, Visibilite.PUBLIC));
        cmbVisibilite.addItem(new PanelChoixVisibilite(this, Visibilite.PRIVATE));
        cmbVisibilite.addItem(new PanelChoixVisibilite(this, Visibilite.PROTECTED));
        cmbVisibilite.addItem(new PanelChoixVisibilite(this, Visibilite.PACKAGE));

        ////////////////////////////////

        JPanel panelCheckBox = new JPanel(new GridLayout(2,2));
        StyleOutils.setBackground(panelCheckBox, null);

        PanelCheckbox panelCbAbstraite = new PanelCheckbox( "Abstraite" );
        PanelCheckbox panelCbStatique  = new PanelCheckbox( "Statique" );
        PanelCheckbox panelCbConstante = new PanelCheckbox( "Constante" );
        PanelCheckbox panelCbSyncro    = new PanelCheckbox( "Syncronisé" );

        ////////////////////////////////
        
        PanelParametre panelParametre = new PanelParametre();

        ////////////////////////////////



        panelNom.add(lblNom, BorderLayout.WEST);
        panelNom.add(txtNom, BorderLayout.EAST);

        panelVisibilite.add(lblVisibilite, BorderLayout.WEST);
        panelVisibilite.add(cmbVisibilite, BorderLayout.EAST);

        panelCheckBox.add(panelCbAbstraite );
        panelCheckBox.add(panelCbStatique );
        panelCheckBox.add(panelCbConstante );
        panelCheckBox.add(panelCbSyncro );

        this.add(panelNom);
        this.add(panelVisibilite);
        this.add(panelCheckBox);
        this.add(panelParametre);
    }
}