package src.ihm.configuration.membre.panelConfiguration;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import src.ihm.StyleOutils;

public class PanelConfigurationParametre extends JPanel
{    
    public PanelConfigurationParametre()
    {
        this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
        StyleOutils.setBackground( this, new Color(245, 245, 245) );
        
        JPanel panelNom = new JPanel(new BorderLayout());

        StyleOutils.setBackground(panelNom, new Color(245, 245, 245));

        JLabel lblNom = new JLabel("Nom");

        JTextField txtNom = StyleOutils.getTxt();

        StyleOutils.addSyleTxt(txtNom);
        
        ///////////////////////////////:
        
        JPanel panelType = new JPanel(new BorderLayout());

        StyleOutils.setBackground(panelType, new Color(245, 245, 245));

        JLabel lblType = new JLabel("Type");

        JTextField txtType = StyleOutils.getTxt();

        StyleOutils.addSyleTxt(txtType);
    
        panelNom.add(lblNom, BorderLayout.WEST);
        panelNom.add(txtNom, BorderLayout.EAST);

        panelType.add(lblType, BorderLayout.WEST);
        panelType.add(txtType, BorderLayout.EAST);

        this.add( new JLabel("Parametre") );
        this.add( panelNom );
        this.add( panelType );

    }

    @Override
    protected void paintComponent(Graphics g)
	{
		StyleOutils.dessinerArrondi(g, this);
		super.paintComponent(g);
	}
}
