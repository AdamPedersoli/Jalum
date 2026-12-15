package src.ihm.configuration.membre.panelConfiguration;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.*;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import src.ihm.StyleOutils;
import src.ihm.configuration.membre.panelMembres.PanelParametresConstanteEnum;

public class PanelConfigurationParametreConstanteEnum extends JPanel implements ActionListener
{
    private PanelParametresConstanteEnum panelParametresConstanteEnum;
    private JTextField txtNom;
    private JTextField txtType;

    public PanelConfigurationParametreConstanteEnum( PanelParametresConstanteEnum panelParametresConstanteEnum )
    {
        this.panelParametresConstanteEnum = panelParametresConstanteEnum;

        this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
        StyleOutils.setBackground( this, new Color(245, 245, 245) );

        JPanel panelNom = new JPanel(new BorderLayout());
        StyleOutils.setBackground(panelNom, new Color(245, 245, 245));
        JLabel lblNom = new JLabel("Nom");
        this.txtNom = StyleOutils.getTxt();
        StyleOutils.addSyleTxt(this.txtNom);

        panelNom.add(lblNom, BorderLayout.WEST);
        panelNom.add(this.txtNom, BorderLayout.EAST);

        this.add( new JLabel("Parametre") );
        this.add( panelNom );

        this.txtNom.addActionListener(this);
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        StyleOutils.dessinerArrondi(g, this);
        super.paintComponent(g);
    }

    public void actionPerformed(ActionEvent e)
    {
        if ( e.getSource() == this.txtNom )
            this.panelParametresConstanteEnum.setNomParametreConstanteEnum( this, this.txtNom.getText() );
    }
}