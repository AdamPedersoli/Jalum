package src.ihm.vision;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import static src.ihm.vision.ConstantesVision.*;

public class Bloc
{
    private static final int COMP_ATTRIBS   = 1;
    private static final int COMP_METHODES  = 2;
    private static final int ATTRIBUT       = 3;
    private static final int METHODE        = 4;
    private static final int REAFF_ATTRIBS  = 5;
    private static final int REAFF_METHODES = 6;

    private String       nom;
    private String       stereotype;
    private boolean      estAbstraite;
    private List<String> lstConstantes;
    private List<String> lstAttributs;
    private List<String> lstConstructeurs;
    private List<String> lstMethodes;

    private JPanel        enTete;
    private List<JLabel>  lstLblAttributs;
    private List<JLabel>  lstLblMethodes;
    private List<Boolean> lstAttributMasque;
    private List<Boolean> lstMethodeMasque;
    private boolean       attributsMasques;
    private boolean       methodesMasques;
    private List<Zone>    lstZones;

    private JPanel panel;
    private int    x;
    private int    y;
    private int    largeur;
    private int    hauteur;

    public Bloc( JPanel panel )
    {
        this.initEtat();

        this.panel   = panel;
        this.largeur = this.panel.getPreferredSize().width;
        this.hauteur = this.panel.getPreferredSize().height;
    }

    public Bloc( JPanel enTete, List<JLabel> lstLblAttributs, List<JLabel> lstLblMethodes )
    {
        this.initEtat();

        this.enTete          = enTete;
        this.lstLblAttributs = lstLblAttributs;
        this.lstLblMethodes  = lstLblMethodes;

        for ( int i = 0; i < this.lstLblAttributs.size(); i++ ) this.lstAttributMasque.add( false );
        for ( int i = 0; i < this.lstLblMethodes.size();  i++ ) this.lstMethodeMasque.add( false );

        this.panel = FabriqueBloc.creerPanelBloc();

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
        this( FabriqueBloc.creerEnTete( stereotype, nom, estAbstraite ),
              Bloc.creerLibelles( lstConstantes,    lstAttributs ),
              Bloc.creerLibelles( lstConstructeurs, lstMethodes  ) );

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
        this.lstLblAttributs   = new ArrayList<JLabel>();
        this.lstLblMethodes    = new ArrayList<JLabel>();
        this.lstAttributMasque = new ArrayList<Boolean>();
        this.lstMethodeMasque  = new ArrayList<Boolean>();
        this.lstZones          = new ArrayList<Zone>();
    }

    private static List<JLabel> creerLibelles( List<String> lstPremiere, List<String> lstSeconde )
    {
        List<JLabel> lstLbl = new ArrayList<JLabel>();

        if ( lstPremiere != null )
            for ( String s : lstPremiere ) lstLbl.add( FabriqueBloc.creerLibelle( s ) );
        if ( lstSeconde != null )
            for ( String s : lstSeconde )  lstLbl.add( FabriqueBloc.creerLibelle( s ) );

        return lstLbl;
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

    public boolean estSurPoints( int px, int py )
    {
        return this.zoneEn( px, py ) != null;
    }

    public boolean basculer( int px, int py )
    {
        Zone zone = this.zoneEn( px, py );

        if ( zone == null )
            return false;

        switch ( zone.type )
        {
            case COMP_ATTRIBS   : this.attributsMasques = !this.attributsMasques;     break;
            case COMP_METHODES  : this.methodesMasques  = !this.methodesMasques;      break;
            case ATTRIBUT       : this.lstAttributMasque.set( zone.indice, true );    break;
            case METHODE        : this.lstMethodeMasque .set( zone.indice, true );    break;
            case REAFF_ATTRIBS  : this.reafficherTout( this.lstAttributMasque );      break;
            case REAFF_METHODES : this.reafficherTout( this.lstMethodeMasque );       break;
        }

        this.reconstruire();
        this.setPosition( this.x, this.y );

        return true;
    }

    private void reafficherTout( List<Boolean> lstMasque )
    {
        for ( int i = 0; i < lstMasque.size(); i++ )
            lstMasque.set( i, false );
    }

    private Zone zoneEn( int px, int py )
    {
        if ( this.lstZones.isEmpty() || this.panel.getWidth() <= 0 )
            return null;

        int lx = px - this.x;
        int ly = py - this.y;

        for ( Zone zone : this.lstZones )
        {
            Rectangle r = SwingUtilities.convertRectangle( zone.points.getParent(),
                                                           zone.points.getBounds(),
                                                           this.panel );
            if ( r.contains( lx, ly ) )
                return zone;
        }

        return null;
    }

    private void reconstruire()
    {
        this.lstZones.clear();
        this.panel.removeAll();

        this.panel.add( this.enTete );
        this.panel.add( this.creerCompartiment( COMP_ATTRIBS ) );
        this.panel.add( this.creerCompartiment( COMP_METHODES ) );

        this.largeur = this.panel.getPreferredSize().width;
        this.hauteur = this.panel.getPreferredSize().height;
    }

    private JPanel creerCompartiment( int type )
    {
        boolean       estAttributs = type == COMP_ATTRIBS;
        List<JLabel>  lstLbl       = estAttributs ? this.lstLblAttributs   : this.lstLblMethodes;
        List<Boolean> lstMasque    = estAttributs ? this.lstAttributMasque : this.lstMethodeMasque;
        boolean       estMasque    = estAttributs ? this.attributsMasques  : this.methodesMasques;
        int           typeLigne    = estAttributs ? ATTRIBUT               : METHODE;

        JPanel panelCompartiment = FabriqueBloc.creerCompartiment();

        if ( lstLbl.isEmpty() )
            return panelCompartiment;

        JLabel lblPointsCompartiment = FabriqueBloc.creerPoints( true, estMasque ? TXT_COCHE : TXT_NON_COCHE );
        this.lstZones.add( new Zone( lblPointsCompartiment, type, -1 ) );
        panelCompartiment.add( FabriqueBloc.creerLigne( null, lblPointsCompartiment ) );

        if ( estMasque )
        {
            // compartiment caché : "..." pour le réafficher (même action que le bouton ☒)
            JLabel lblPointsReaffComp = FabriqueBloc.creerPoints( false, TXT_REAFFICHER );
            this.lstZones.add( new Zone( lblPointsReaffComp, type, -1 ) );
            panelCompartiment.add( FabriqueBloc.creerLigne( null, lblPointsReaffComp ) );

            return panelCompartiment;
        }

        boolean aMasque = false;

        for ( int i = 0; i < lstLbl.size(); i++ )
        {
            if ( lstMasque.get( i ) )
            {
                aMasque = true;
                continue;
            }

            JLabel lblPoints = FabriqueBloc.creerPoints( false, TXT_NON_COCHE );
            this.lstZones.add( new Zone( lblPoints, typeLigne, i ) );
            panelCompartiment.add( FabriqueBloc.creerLigne( lstLbl.get( i ), lblPoints ) );
        }

        if ( aMasque )
        {
            JLabel lblPointsReaff = FabriqueBloc.creerPoints( false, TXT_REAFFICHER );
            this.lstZones.add( new Zone( lblPointsReaff, estAttributs ? REAFF_ATTRIBS : REAFF_METHODES, -1 ) );
            panelCompartiment.add( FabriqueBloc.creerLigne( null, lblPointsReaff ) );
        }

        return panelCompartiment;
    }

    private static class Zone
    {
        private JLabel points;
        private int    type;
        private int    indice;

        private Zone( JLabel points, int type, int indice )
        {
            this.points = points;
            this.type   = type;
            this.indice = indice;
        }
    }
}