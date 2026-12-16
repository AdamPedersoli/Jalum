package src.ihm.configuration.choix;

import javax.swing.JLabel;
import javax.swing.JPanel;

import src.ihm.StyleOutils;

public class PanelChoixVisibilite extends PanelChoix
{
    private char   visibilite;
    private JLabel lbl;

    public PanelChoixVisibilite(JPanel panel, char visibilite, String libelle)
    {
        StyleOutils.setBackground( this, null );
        this.visibilite = visibilite;
        this.lbl        = new JLabel( visibilite + " " + libelle );

        this.add( this.lbl );
    }


    public char getVisibilite()
    {
        return this.visibilite;
    }


    @Override
    public String toString()
    {
        return this.lbl.getText();
    }
}
