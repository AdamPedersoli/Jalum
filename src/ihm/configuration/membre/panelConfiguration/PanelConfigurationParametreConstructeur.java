package src.ihm.configuration.membre.panelConfiguration;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import src.ihm.StyleOutils;
import src.ihm.configuration.membre.panelMembres.PanelParametresConstructeur;

public class PanelConfigurationParametreConstructeur extends JPanel implements ActionListener
{
    private PanelParametresConstructeur panelParametresConstructeur;
    private JTextField                  txtNom;
    private JTextField                  txtType;

    public PanelConfigurationParametreConstructeur(PanelParametresConstructeur panelParametresConstructeur)
    {
        this.panelParametresConstructeur = panelParametresConstructeur;

        this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
        StyleOutils.setBackground( this, new Color( 245, 245, 245 ) );

        JPanel panelNom = new JPanel( new BorderLayout() );
        StyleOutils.setBackground( panelNom, new Color( 245, 245, 245 ) );
        JLabel lblNom = new JLabel( "Nom" );
        this.txtNom = StyleOutils.getTxt();
        StyleOutils.addSyleTxt( this.txtNom );

        JPanel panelType = new JPanel( new BorderLayout() );
        StyleOutils.setBackground( panelType, new Color( 245, 245, 245 ) );
        JLabel lblType = new JLabel( "Type" );
        this.txtType = StyleOutils.getTxt();
        StyleOutils.addSyleTxt( this.txtType );

        panelNom.add( lblNom, BorderLayout.WEST );
        panelNom.add( this.txtNom, BorderLayout.EAST );

        panelType.add( lblType, BorderLayout.WEST );
        panelType.add( this.txtType, BorderLayout.EAST );

        this.add( new JLabel( "Parametre" ) );
        this.add( panelNom );
        this.add( panelType );

        this.txtNom.addActionListener( this );
        this.txtType.addActionListener( this );
    }


    @Override
    protected void paintComponent( Graphics g )
    {
        StyleOutils.dessinerArrondi( g, this );
        super.paintComponent( g );
    }


    public void actionPerformed( ActionEvent e )
    {
        if ( e.getSource() == this.txtNom )
            this.panelParametresConstructeur.setNomParametreConstructeur( this, this.txtNom.getText() );
        if ( e.getSource() == this.txtType )
            this.panelParametresConstructeur.setTypeParametreConstructeur( this, this.txtType.getText() );
    }
}
