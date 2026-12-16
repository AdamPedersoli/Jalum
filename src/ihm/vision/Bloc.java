package src.ihm.vision;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Bloc
{
    private String             nom;
    private String             stereotype;
    private boolean            estAbstraite;
    private List<String>       lstConstantes;
    private List<String>       lstAttributs;
    private List<String>       lstConstructeurs;
    private List<String>       lstMethodes;

    private JPanel             enTete;
    private List<Compartiment> lstCompartiments;
    private List<Zone>         lstZones;

    private JPanel             panel;
    private int                x;
    private int                y;
    private int                largeur;
    private int                hauteur;

    public Bloc(JPanel panel)
    {
        this.initEtat();

        this.panel   = panel;
        this.largeur = this.panel.getPreferredSize().width;
        this.hauteur = this.panel.getPreferredSize().height;
    }


    public Bloc(JPanel enTete, List<List<JLabel>> lstGroupes)
    {
        this.initEtat();

        this.enTete = enTete;
        this.panel  = FabriqueBloc.creerPanelBloc();

        for ( List<JLabel> lstLbl : lstGroupes )
            this.lstCompartiments.add( new Compartiment( lstLbl ) );

        this.reconstruire();
    }


    public Bloc(JPanel enTete, List<JLabel> lstLblAttributs, List<JLabel> lstLblMethodes)
    {
        this( enTete, Bloc.groupes( lstLblAttributs, lstLblMethodes ) );
    }


    public Bloc(String nom, String stereotype, boolean estAbstraite, List<String> lstConstantes, List<String> lstAttributs, List<String> lstConstructeurs,
        List<String> lstMethodes)
    {
        this( FabriqueBloc.creerEnTete( stereotype, nom, estAbstraite ), Bloc.creerLibelles( lstConstantes, lstAttributs ),
            Bloc.creerLibelles( lstConstructeurs, lstMethodes ) );

        this.nom              = nom;
        this.stereotype       = stereotype;
        this.estAbstraite     = estAbstraite;
        this.lstConstantes    = lstConstantes;
        this.lstAttributs     = lstAttributs;
        this.lstConstructeurs = lstConstructeurs;
        this.lstMethodes      = lstMethodes;
    }


    private void initEtat()
    {
        this.lstCompartiments = new ArrayList<Compartiment>();
        this.lstZones         = new ArrayList<Zone>();
    }


    private static List<List<JLabel>> groupes( List<JLabel> lstPremiere, List<JLabel> lstSeconde )
    {
        List<List<JLabel>> lstGroupes = new ArrayList<List<JLabel>>();

        lstGroupes.add( lstPremiere );
        lstGroupes.add( lstSeconde );

        return lstGroupes;
    }


    private static List<JLabel> creerLibelles( List<String> lstPremiere, List<String> lstSeconde )
    {
        List<JLabel> lstLbl = new ArrayList<JLabel>();

        if ( lstPremiere != null )
            for ( String s : lstPremiere )
                lstLbl.add( FabriqueBloc.creerLibelle( s ) );

        if ( lstSeconde != null )
            for ( String s : lstSeconde )
                lstLbl.add( FabriqueBloc.creerLibelle( s ) );

        return lstLbl;
    }


    public void mettreAJour( String nom, String stereotype, boolean estAbstraite, List<String> lstConstantes, List<String> lstAttributs,
        List<String> lstConstructeurs, List<String> lstMethodes )
    {
        this.nom              = nom;
        this.stereotype       = stereotype;
        this.estAbstraite     = estAbstraite;
        this.lstConstantes    = lstConstantes;
        this.lstAttributs     = lstAttributs;
        this.lstConstructeurs = lstConstructeurs;
        this.lstMethodes      = lstMethodes;

        this.enTete           = FabriqueBloc.creerEnTete( stereotype, nom, estAbstraite );
        this.lstCompartiments.clear();
        this.lstCompartiments.add( new Compartiment( Bloc.creerLibelles( lstConstantes, lstAttributs ) ) );
        this.lstCompartiments.add( new Compartiment( Bloc.creerLibelles( lstConstructeurs, lstMethodes ) ) );

        this.rafraichir();
    }


    public void ajouterCompartiment( List<JLabel> lstLbl )
    {
        this.lstCompartiments.add( new Compartiment( lstLbl ) );
        this.rafraichir();
    }


    public JPanel getPanel()
    {
        return this.panel;
    }


    public int getX()
    {
        return this.x;
    }


    public int getY()
    {
        return this.y;
    }


    public int getLargeur()
    {
        return this.largeur;
    }


    public int getHauteur()
    {
        return this.hauteur;
    }


    public String getNom()
    {
        return this.nom;
    }


    public void setPosition( int x, int y )
    {
        this.x = Math.max( 0, x );
        this.y = Math.max( 0, y );
        this.panel.setBounds( this.x, this.y, this.largeur, this.hauteur );
    }


    public boolean contient( int px, int py )
    {
        return px >= this.x && px <= this.x + this.largeur && py >= this.y && py <= this.y + this.hauteur;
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


    private void rafraichir()
    {
        this.reconstruire();
        this.setPosition( this.x, this.y );
    }


    private Zone zoneEn( int px, int py )
    {
        if ( this.lstZones.isEmpty() || this.panel.getWidth() <= 0 )
            return null;

        int lx = px - this.x;
        int ly = py - this.y;

        for ( Zone zone : this.lstZones )
        {
            JLabel    points = zone.getPoints();
            Rectangle r      = SwingUtilities.convertRectangle( points.getParent(), points.getBounds(), this.panel );
            if ( r.contains( lx, ly ) )
                return zone;
        }

        return null;
    }


    private void reconstruire()
    {
        this.lstZones.clear();
        this.panel.removeAll();

        if ( this.enTete != null )
            this.panel.add( this.enTete );

        for ( Compartiment comp : this.lstCompartiments )
            this.panel.add( comp.construire( this.lstZones ) );

        this.largeur = this.panel.getPreferredSize().width;
        this.hauteur = this.panel.getPreferredSize().height;
    }
}
