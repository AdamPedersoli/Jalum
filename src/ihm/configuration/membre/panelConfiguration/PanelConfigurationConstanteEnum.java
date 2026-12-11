package src.ihm.configuration.membre.panelConfiguration;

import java.awt.BorderLayout;
import java.awt.event.*;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import src.ihm.StyleOutils;
import src.ihm.configuration.membre.btnMembre.BtnConstanteEnum;
import src.ihm.configuration.membre.panelMembre.PanelParametreConstanteEnum;

public class PanelConfigurationConstanteEnum extends PanelConfigurationMembre
{
    private BtnConstanteEnum btnConstanteEnum;

    private JTextField       txtNom;
    
    public PanelConfigurationConstanteEnum( BtnConstanteEnum btnConstanteEnum )
    {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.btnConstanteEnum = btnConstanteEnum;

        StyleOutils.setBackground(this, null);

        JPanel panelNom = new JPanel(new BorderLayout());

        StyleOutils.setBackground(panelNom, null);

        JLabel lblNom = new JLabel("Nom");

        this.txtNom = StyleOutils.getTxt();

        StyleOutils.addSyleTxt(this.txtNom);

        ///////////////////////////////////
        
        PanelParametreConstanteEnum panelParametreConstanteEnum = new PanelParametreConstanteEnum( this );
        
        /////////////////////////////////// 

        panelNom.add(lblNom, BorderLayout.WEST);
        panelNom.add(txtNom, BorderLayout.EAST);

        this.add(panelNom);
        this.add(panelParametreConstanteEnum);
    }

    // ----------------------------------- //
    // Modification de la classe Parametre //
    // ----------------------------------- //

    public void setNomParametreConstanteEnum( int idxParametre, String nomParametre )
    {
        this.btnConstanteEnum.setNomParametreConstanteEnum( idxParametre, nomParametre );
    }
}