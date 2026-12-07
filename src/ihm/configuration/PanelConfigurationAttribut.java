package src.ihm.configuration;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import src.ihm.StyleOutils;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.BasicStroke;

public class PanelConfigurationAttribut extends JPanel {
    public PanelConfigurationAttribut() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        StyleOutils.setBackground(this, null);

        JPanel panelNom = new JPanel(new BorderLayout());

        StyleOutils.setBackground(panelNom, null);

        JLabel lblNom = new JLabel("Nom");

        JTextField txtNom = StyleOutils.getTxt();

        StyleOutils.addSyleTxt(txtNom);

        //////////////////////////////////////////////////////
        JPanel panelType = new JPanel(new BorderLayout());

        StyleOutils.setBackground(panelType, null);

        JLabel lblType = new JLabel("Type");

        JTextField txtType = StyleOutils.getTxt();

        StyleOutils.addSyleTxt(txtType);

        panelNom.add(lblNom, BorderLayout.WEST);
        panelNom.add(txtNom, BorderLayout.EAST);

        panelType.add(lblType, BorderLayout.WEST);
        panelType.add(txtType, BorderLayout.EAST);

        this.add(panelNom);
        this.add(panelType);
    }
}