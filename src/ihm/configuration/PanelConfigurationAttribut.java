package src.ihm.configuration;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JCheckBox;

import src.ihm.StyleOutils;

import src.ihm.configuration.choix.PanelChoixVisibilite;
import src.ihm.configuration.choix.PanelChoix;


import src.metier.Visibilite;


public class PanelConfigurationAttribut extends JPanel
{
    public PanelConfigurationAttribut()
    {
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

        //////////////////////////////////////////////////////
        
        JPanel panelVisibilite = new JPanel( new BorderLayout() );
        StyleOutils.setBackground(panelVisibilite, null);

        JLabel lblVisibilite = new JLabel("Déclaration");

        JComboBox<PanelChoix> cmbVisibilite = StyleOutils.getCombo();
        cmbVisibilite.setRenderer( StyleOutils.getLstCellRend() );
            
        cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PUBLIC    ) );
        cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PRIVATE   ) );
        cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PROTECTED ) );
        cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PACKAGE   ) );

        //////////////////////////////////////////////////////

        JPanel panelCheckBox = new JPanel( new BorderLayout() );
        StyleOutils.setBackground(panelCheckBox, null);

        JPanel panelCheckBoxAbstraite = new JPanel( new FlowLayout() );
        StyleOutils.setBackground(panelCheckBoxAbstraite, null);

        JCheckBox cbStatic = new JCheckBox();
        JLabel lblStatic = new JLabel("Static");

        panelCheckBoxAbstraite.add( cbStatic );
        panelCheckBoxAbstraite.add( lblStatic );

        /////
        
        JPanel panelCheckBoxFinal = new JPanel( new FlowLayout() );
        StyleOutils.setBackground(panelCheckBoxFinal, null);

        JCheckBox cbFinal = new JCheckBox();
        JLabel lblFinal = new JLabel("Final");

        panelCheckBoxFinal.add( cbFinal );
        panelCheckBoxFinal.add( lblFinal );

        //////////////////////////////////////////////////////

        panelNom.add(lblNom, BorderLayout.WEST);
        panelNom.add(txtNom, BorderLayout.EAST);

        panelType.add(lblType, BorderLayout.WEST);
        panelType.add(txtType, BorderLayout.EAST);

        panelVisibilite.add( lblVisibilite, BorderLayout.WEST );
        panelVisibilite.add( cmbVisibilite, BorderLayout.EAST );

        panelCheckBox.add( panelCheckBoxAbstraite, BorderLayout.WEST );
        panelCheckBox.add( panelCheckBoxFinal, BorderLayout.EAST );

        this.add(panelNom);
        this.add(panelType);
        this.add(panelVisibilite);
        this.add(panelCheckBox);
    }
}