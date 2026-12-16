package src.ihm.vision;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import src.ihm.StyleOutils;
import static src.ihm.vision.ConstantesVision.*;

public class Bloc extends JPanel
{
    private PanelEnTete             enTete;
    private PanelAttribut            panelAttribut;
    private PanelMethode             panelMethode;
    private List<Zone>         lstZones;

    private int    x;
    private int    y;
    private int    largeur;
    private int    hauteur;

    public Bloc( PanelEnTete enTete, PanelAttribut panelAttribut, PanelMethode panelMethode )
    {
        this.enTete        = enTete;
        this.panelAttribut = panelAttribut;
        this.panelMethode  = panelMethode;
        this.lstZones      = new ArrayList<Zone>();

        this.setBorder( BorderFactory.createEmptyBorder( 1, 1, 1, 1 ) );
        this.setBackground( COULEUR_BLOC );
        this.setOpaque( false );
        this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );

        this.reconstruire();
    }

    public Bloc( String       nom,
                 String       stereotype,
                 boolean      estAbstraite,
                 List<String> lstConstantes,
                 List<String> lstAttributs,
                 List<String> lstConstructeurs,
                 List<String> lstMethodes )
    {
        this( new PanelEnTete( nom, stereotype, estAbstraite ),
              new PanelAttribut( lstConstantes, lstAttributs ),
              new PanelMethode( lstConstructeurs, lstMethodes ) );
    }

    public int getX()       { return this.x;       }
    public int getY()       { return this.y;       }
    public int getLargeur() { return this.largeur; }
    public int getHauteur() { return this.hauteur; }

    public void setPosition( int x, int y )
    {
        this.x = Math.max( 0, x );
        this.y = Math.max( 0, y );
        this.setBounds( this.x, this.y, this.largeur, this.hauteur );
    }

    public boolean contient( int px, int py )
    {
        return px >= this.x && px <= this.x + this.largeur
            && py >= this.y && py <= this.y + this.hauteur;
    }

    public boolean estSurPoints( int px, int py )
    {
        return this.zoneEn( px, py ) != null;
    }

    public boolean basculer( int px, int py )
    {
        Zone zone = this.zoneEn( px, py );

        if ( zone == null )
            return false;

        zone.executer();
        this.rafraichir();

        return true;
    }

    protected void paintComponent( Graphics g )
    {
        StyleOutils.dessinerArrondi( g, this );
        super.paintComponent( g );
        g.setColor( COULEUR_TRAIT );
        g.drawRoundRect( 0, 0, this.getWidth() - 1, this.getHeight() - 1, 15, 15 );
    }

    private void rafraichir()
    {
        this.reconstruire();
        this.setPosition( this.x, this.y );
    }

    private Zone zoneEn( int px, int py )
    {
        if ( this.lstZones.isEmpty() || this.getWidth() <= 0 )
            return null;

        int lx = px - this.x;
        int ly = py - this.y;

        for ( Zone zone : this.lstZones )
        {
            JLabel points = zone.getPoints();
            Rectangle r = SwingUtilities.convertRectangle( points.getParent(),
                                                           points.getBounds(),
                                                           this );
            if ( r.contains( lx, ly ) )
                return zone;
        }

        return null;
    }

    private void reconstruire()
    {
        this.lstZones.clear();
        this.removeAll();

        this.add( this.enTete );
        this.add( this.panelAttribut.construire( this.lstZones ) );
        this.add( this.panelMethode.construire( this.lstZones ) );

        this.largeur = this.getPreferredSize().width;
        this.hauteur = this.getPreferredSize().height;
    }
}