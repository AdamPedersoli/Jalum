package src.ihm.configuration.membre.btnAcceuil;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import src.ihm.LblIconFleche;
import src.ihm.StyleOutils;

public abstract class BtnAcceuil extends JButton
{
    protected JLabel lblNbAttribut;
    protected LblIconFleche lblIconFleche;
    protected JLabel lblTitre;

    protected BtnAcceuil()
    {
        StyleOutils.setBackground( this, null );

        this.setLayout( new FlowLayout( FlowLayout.LEFT ) );

        /*-------------------------*/
        // Creation des composants //
        /*-------------------------*/
        this.lblIconFleche = new LblIconFleche();

        this.lblTitre = new JLabel( "" );
        StyleOutils.addStyleTxtBold( this.lblTitre );

        this.lblNbAttribut = new JLabel("");
        StyleOutils.addStyleTxtGray( this.lblNbAttribut );

        /*-------------------------------*/
        // Positionnement des composants //
        /*-------------------------------*/
        this.add( this.lblIconFleche );
        this.add( this.lblTitre );
        this.add( this.lblNbAttribut );
    }

    public void setIconFlecheBas()
    {
        this.lblIconFleche.setIconFlecheBas();
    }

    public void setIconFlecheGauche()
    {
        this.lblIconFleche.setIconFlecheGauche();
    }

    public abstract void setTxtNb( int cpt );
}
