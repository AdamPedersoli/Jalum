package src.ihm.configuration.choix;

import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import src.ihm.StyleOutils;
import src.metier.Declaration;

public class PanelChoixDeclaration extends PanelChoix
{
    private JPanel panel;
    private JLabel lblImg;
    private JLabel lbl;

    public PanelChoixDeclaration( JPanel panel, Declaration declaration ) 
    {
        StyleOutils.setBackground( this, null );
        this.panel  = panel;

        this.lblImg = new JLabel( new ImageIcon( new ImageIcon( PanelChoixDeclaration.class.getResource("/src/ihm/image/icon_" + declaration.getDeclaration() + ".png") ).getImage().getScaledInstance( 20, 20, Image.SCALE_SMOOTH ) ) );
        this.lbl    = new JLabel( declaration.getDeclaration() );

        this.add( this.lblImg );
        this.add( this.lbl );
    }

    public String toString()
    {
        return this.lbl.getText();
    }
}
