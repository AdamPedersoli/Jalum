package src.ihm.configuration.choix;

import javax.swing.JLabel;
import javax.swing.JPanel;
import src.ihm.StyleOutils;
import src.metier.Visibilite;

public class PanelChoixVisibilite extends PanelChoix
{
    private JLabel lbl;

    public PanelChoixVisibilite( JPanel panel, Visibilite visibilite ) 
    {
        StyleOutils.setBackground( this, null );

        this.lbl    = new JLabel( visibilite.getVisibilite() + " " + ( visibilite.toString() + "" ).toLowerCase() );

        this.add( this.lbl );
    }

    public String toString()
    {
        return this.lbl.getText();
    }
}
