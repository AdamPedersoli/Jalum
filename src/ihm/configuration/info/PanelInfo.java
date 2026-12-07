package src.ihm.configuration.info;

import java.awt.*;
import javax.swing.*;
import src.ihm.StyleOutils;
import src.ihm.configuration.choix.PanelChoix;
import src.ihm.configuration.choix.PanelChoixDeclaration;
import src.ihm.configuration.choix.PanelChoixVisibilite;
import src.metier.Declaration;
import src.metier.Visibilite;

public class PanelInfo extends JPanel
{
    public PanelInfo()
    {
        this.setMaximumSize(new Dimension(Integer.MAX_VALUE, this.getMinimumSize().height));

        StyleOutils.setBackground(this, null);

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        //////////////////////////////////////////////////////

        JPanel panelNom = new JPanel( new BorderLayout() );
        StyleOutils.setBackground(panelNom, null);

        JLabel lblNom = new JLabel("Nom");
        JTextField txtNom = StyleOutils.getTxt();
        StyleOutils.addSyleTxt(txtNom);
        txtNom.setText("Commande");

        panelNom.add( lblNom, BorderLayout.WEST );
        panelNom.add( txtNom, BorderLayout.EAST );

        ///////////////////////////////////////////////////////

        JPanel panelDeclaration = new JPanel( new BorderLayout() );
        StyleOutils.setBackground(panelDeclaration, null);

        JLabel lblDeclaration = new JLabel("Déclaration");

        JComboBox<PanelChoix> cmbDeclaration = StyleOutils.getCombo();
        cmbDeclaration.setRenderer( StyleOutils.getLstCellRend() );
            
        cmbDeclaration.addItem( new PanelChoixDeclaration( this, Declaration.CLASSE      ) );
        cmbDeclaration.addItem( new PanelChoixDeclaration( this, Declaration.ENUMERATION ) );
        cmbDeclaration.addItem( new PanelChoixDeclaration( this, Declaration.INTERFACE   ) );
        
        panelDeclaration.add( lblDeclaration, BorderLayout.WEST );
        panelDeclaration.add( cmbDeclaration, BorderLayout.EAST );

        ///////////////////////////////////////////////////////
        
        JPanel panelVisibilite = new JPanel( new BorderLayout() );
        StyleOutils.setBackground(panelVisibilite, null);

        JLabel lblVisibilite = new JLabel("Déclaration");

        JComboBox<PanelChoix> cmbVisibilite = StyleOutils.getCombo();
        cmbVisibilite.setRenderer( StyleOutils.getLstCellRend() );
            
        cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PUBLIC    ) );
        cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PRIVATE   ) );
        cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PROTECTED ) );
        cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PACKAGE   ) );

        panelVisibilite.add( lblVisibilite, BorderLayout.WEST );
        panelVisibilite.add( cmbVisibilite, BorderLayout.EAST );

        ///////////////////////////////////////////////////////
        
        this.add( panelNom );
        this.add( panelDeclaration );
        this.add( panelVisibilite );
    }
}