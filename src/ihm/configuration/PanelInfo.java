package src.ihm.configuration;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import src.ihm.StyleOutils;
import src.ihm.configuration.choix.PanelChoix;
import src.ihm.configuration.choix.PanelChoixDeclaration;
import src.ihm.configuration.choix.PanelChoixVisibilite;
import src.metier.Declaration;
import src.metier.Visibilite;

public class PanelInfo extends JPanel implements ActionListener
{
    private PanelConfiguration panelConfiguration;

    private JTextField txtNom;
    private JComboBox<PanelChoix> cmbDeclaration;
    private JComboBox<PanelChoix> cmbVisibilite;


    public PanelInfo( PanelConfiguration panelConfiguration )
    {
        this.panelConfiguration = panelConfiguration;

        this.setMaximumSize(new Dimension(Integer.MAX_VALUE, this.getMinimumSize().height));

        StyleOutils.setBackground(this, null);

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        //////////////////////////////////////////////////////

        JPanel panelNom = new JPanel( new BorderLayout() );
        StyleOutils.setBackground(panelNom, null);

        JLabel lblNom = new JLabel("Nom");
        this.txtNom = StyleOutils.getTxt();
        StyleOutils.addSyleTxt(txtNom);
        txtNom.setText("Commande");

        panelNom.add( lblNom, BorderLayout.WEST );
        panelNom.add( this.txtNom, BorderLayout.EAST );

        ///////////////////////////////////////////////////////

        JPanel panelDeclaration = new JPanel( new BorderLayout() );
        StyleOutils.setBackground(panelDeclaration, null);

        JLabel lblDeclaration = new JLabel("Déclaration");

        this.cmbDeclaration = StyleOutils.getCombo();
        this.cmbDeclaration.setRenderer( StyleOutils.getLstCellRend() );
            
        this.cmbDeclaration.addItem( new PanelChoixDeclaration( this, Declaration.CLASSE      ) );
        this.cmbDeclaration.addItem( new PanelChoixDeclaration( this, Declaration.ENUMERATION ) );
        this.cmbDeclaration.addItem( new PanelChoixDeclaration( this, Declaration.INTERFACE   ) );
        
        panelDeclaration.add( lblDeclaration, BorderLayout.WEST );
        panelDeclaration.add( this.cmbDeclaration, BorderLayout.EAST );

        ///////////////////////////////////////////////////////
        
        JPanel panelVisibilite = new JPanel( new BorderLayout() );
        StyleOutils.setBackground(panelVisibilite, null);

        JLabel lblVisibilite = new JLabel("Déclaration");

        this.cmbVisibilite = StyleOutils.getCombo();
        this.cmbVisibilite.setRenderer( StyleOutils.getLstCellRend() );
            
        this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PUBLIC    ) );
        this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PRIVATE   ) );
        this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PROTECTED ) );
        this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PACKAGE   ) );

        panelVisibilite.add( lblVisibilite, BorderLayout.WEST );
        panelVisibilite.add( this.cmbVisibilite, BorderLayout.EAST );

        ///////////////////////////////////////////////////////
        
        this.add( panelNom );
        this.add( panelDeclaration );
        this.add( panelVisibilite );

        this.txtNom        .addActionListener(this);
        this.cmbDeclaration.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e)
    {
        if ( e.getSource() == this.txtNom )
            panelConfiguration.setNomClasse( this.txtNom.getText() );
        if ( e.getSource() == this.cmbDeclaration )
            panelConfiguration.setDeclarationClasse( ( (PanelChoixDeclaration) cmbDeclaration.getSelectedItem() ).getDeclaration().getDeclaration() );
        if ( e.getSource() == this.cmbVisibilite )
            panelConfiguration.setVisibiliteDeclaration( ( (PanelChoixVisibilite) cmbDeclaration.getSelectedItem() ).getVisibilite().getVisibilite() );
    }
}