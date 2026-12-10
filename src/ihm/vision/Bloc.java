package src.ihm.vision;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import java.util.List;

import static src.ihm.vision.ConstantesVision.*;

public class Bloc
{
    private String       nom;
    private String       stereotype;
    private boolean      estAbstraite;
    private List<String> lstConstantes;
    private List<String> lstAttributs;
    private List<String> lstConstructeurs;
    private List<String> lstMethodes;

    private JPanel panel;
    private int    x;
    private int    y;
    private int    largeur;
    private int    hauteur;

    public Bloc( JPanel panel )
    {
        this.panel   = panel;
        this.largeur = this.panel.getPreferredSize().width;
        this.hauteur = this.panel.getPreferredSize().height;
    }

    public Bloc( String       nom,
                 String       stereotype,
                 boolean      estAbstraite,
                 List<String> lstConstantes,
                 List<String> lstAttributs,
                 List<String> lstConstructeurs,
                 List<String> lstMethodes )
    {
        this.nom              = nom;
        this.stereotype       = stereotype;
        this.estAbstraite     = estAbstraite;
        this.lstConstantes    = lstConstantes;
        this.lstAttributs     = lstAttributs;
        this.lstConstructeurs = lstConstructeurs;
        this.lstMethodes      = lstMethodes;

        this.panel = new JPanel();
        this.panel.setBorder( BorderFactory.createLineBorder( COULEUR_TRAIT ) );
        this.panel.setBackground( COULEUR_BLOC );
        this.panel.setLayout( new BoxLayout( this.panel, BoxLayout.Y_AXIS ) );

        this.panel.add( new JLabel( nom ) );

        if ( lstConstantes != null )
            for ( String s : lstConstantes )    this.panel.add( new JLabel( s ) );
        if ( lstAttributs != null )
            for ( String s : lstAttributs )     this.panel.add( new JLabel( s ) );
        if ( lstConstructeurs != null )
            for ( String s : lstConstructeurs ) this.panel.add( new JLabel( s ) );
        if ( lstMethodes != null )
            for ( String s : lstMethodes )      this.panel.add( new JLabel( s ) );

        this.largeur = this.panel.getPreferredSize().width;
        this.hauteur = this.panel.getPreferredSize().height;
    }

    public JPanel getPanel()    { return this.panel;   }
    public int    getX()        { return this.x;       }
    public int    getY()        { return this.y;       }
    public int    getLargeur()  { return this.largeur; }
    public int    getHauteur()  { return this.hauteur; }

    public void setPosition( int x, int y )
    {
        this.x = Math.max( 0, x );
        this.y = Math.max( 0, y );
        this.panel.setBounds( this.x, this.y, this.largeur, this.hauteur );
    }

    public boolean contient( int px, int py )
    {
        return px >= this.x && px <= this.x + this.largeur
            && py >= this.y && py <= this.y + this.hauteur;
    }
}