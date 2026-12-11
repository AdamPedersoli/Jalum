package src.ihm.vision;

import javax.swing.JPanel;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import src.ihm.Frame;
import static src.ihm.vision.ConstantesVision.*;

public class PanelVision extends JPanel
{
    private Frame      frame;
    private List<Bloc> lstBlocs;
    private Bloc       blocSelectionne;
    private double     zoom;

    public PanelVision( Frame frame )
    {
        this.frame    = frame;
        this.lstBlocs = new ArrayList<Bloc>();
        this.zoom     = 1.0;

        this.setBackground( Color.decode( "#F7F8FA" ) );
        this.setOpaque( true );
        this.setLayout( null );

        GSouris gSouris = new GSouris( this );
        this.addMouseListener( gSouris );
        this.addMouseMotionListener( gSouris );
        this.addMouseWheelListener( gSouris );

        this.genererExemple();
    }

    private void genererExemple()
    {
        JPanel panelBloc     = FabriqueBloc.creerPanelBloc();
        JPanel panelEnTete   = FabriqueBloc.creerEnTete( null, "Voiture", false );
        JPanel panelAttribut = FabriqueBloc.creerCompartiment();
        JPanel panelMethodes = FabriqueBloc.creerCompartiment();

        panelAttribut.add( FabriqueBloc.creerAttribut( '+', "NB_ROUES", "int"   , true  ) );
        panelAttribut.add( FabriqueBloc.creerAttribut( '-', "marque"  , "String", false ) );
        panelAttribut.add( FabriqueBloc.creerAttribut( '-', "année"   , "int"   , false ) );
        panelAttribut.add( FabriqueBloc.creerAttribut( '-', "modèle"  , "String", false ) );

        panelBloc.add( panelEnTete );
        panelBloc.add( panelAttribut );
        panelBloc.add( panelMethodes );
        this.add( panelBloc );

        Bloc bloc = new Bloc( panelBloc );
        bloc.setPosition( MARGE, MARGE );
        this.lstBlocs.add( bloc );

        this.majTaille();
    }

    public void vider()
    {
        this.lstBlocs.clear();
        this.blocSelectionne = null;
        this.removeAll();
        this.revalidate();
        this.repaint();
    }

    public void addClasse( String       nom,
                           String       stereotype,
                           boolean      estAbstraite,
                           List<String> lstConstantes,
                           List<String> lstAttributs,
                           List<String> lstConstructeurs,
                           List<String> lstMethodes )
    {
        Bloc bloc = new Bloc( nom,
                              stereotype,
                              estAbstraite,
                              lstConstantes,
                              lstAttributs,
                              lstConstructeurs,
                              lstMethodes );

        this.add( bloc.getPanel() );
        this.lstBlocs.add( bloc );
    }

    public double getZoom()
    {
        return this.zoom;
    }

    public void paint( Graphics g )
    {
        Graphics2D g2 = (Graphics2D) g;

        g2.setColor( this.getBackground() );
        g2.fillRect( 0, 0, this.getWidth(), this.getHeight() );
        g2.scale( this.zoom, this.zoom );

        super.paint( g2 );
    }

    private JViewport getViewport()
    {
        return (JViewport) SwingUtilities.getAncestorOfClass( JViewport.class, this );
    }

    /*---------------------------------------------------------*/
    /* Méthodes utilisées par GSouris                          */
    /*---------------------------------------------------------*/

    public int getZoomX( MouseEvent e )
    {
        return (int) ( e.getX() / this.zoom );
    }

    public int getZoomY( MouseEvent e )
    {
        return (int) ( e.getY() / this.zoom );
    }

    public Bloc blocEn( int x, int y )
    {
        for ( int i = this.lstBlocs.size() - 1; i >= 0; i-- )
            if ( this.lstBlocs.get( i ).contient( x, y ) )
                return this.lstBlocs.get( i );
        return null;
    }

    public void selectionner( Bloc bloc )
    {
        this.blocSelectionne = bloc;
        // this.frame.setPanelConfig( this.blocSelectionne );
        this.repaint();
    }

    /**
     * Taille de la zone = contenu * zoom + une zone libre de la taille de la fenêtre
     * à droite et en bas. Cette marge laisse de la place pour recaler la vue
     * quand on zoome (sinon le viewport ne peut pas défiler assez loin).
     */
    public void majTaille()
    {
        int maxX = 0;
        int maxY = 0;

        for ( Bloc b : this.lstBlocs )
        {
            maxX = Math.max( maxX, b.getX() + b.getLargeur() );
            maxY = Math.max( maxY, b.getY() + b.getHauteur() );
        }

        int extraX = 0;
        int extraY = 0;

        JViewport vp = this.getViewport();
        if ( vp != null )
        {
            extraX = vp.getExtentSize().width;
            extraY = vp.getExtentSize().height;
        }

        this.setPreferredSize( new Dimension( (int) ( ( maxX + MARGE ) * this.zoom ) + extraX,
                                              (int) ( ( maxY + MARGE ) * this.zoom ) + extraY ) );
        this.revalidate();
        this.repaint();
    }

    /** Zoom centré sur la souris (sourisX / sourisY : coordonnées dans ce panel). */
    public void zoomer( int crans, int sourisX, int sourisY )
    {
        double nouveau = this.zoom * Math.pow( 1 + ZOOM_PAS, -crans );
        nouveau = Math.max( ZOOM_MIN, Math.min( ZOOM_MAX, nouveau ) );

        if ( nouveau == this.zoom ) return;

        // point sous la souris dans le repère du modèle (avant le changement de zoom)
        double mx = sourisX / this.zoom;
        double my = sourisY / this.zoom;

        // position de la souris dans la zone visible
        JViewport vp = this.getViewport();
        int sx = 0;
        int sy = 0;
        if ( vp != null )
        {
            Point pos = vp.getViewPosition();
            sx = sourisX - pos.x;
            sy = sourisY - pos.y;
        }

        this.zoom = nouveau;
        this.majTaille();

        if ( vp != null )
        {
            final int nx = Math.max( 0, (int) ( mx * this.zoom ) - sx );
            final int ny = Math.max( 0, (int) ( my * this.zoom ) - sy );

            // la nouvelle taille doit être validée avant de décaler la vue
            SwingUtilities.invokeLater( () -> {
                vp.validate();
                vp.setViewPosition( new Point( nx, ny ) );
            } );
        }
    }

    /** Déplace la vue (glisser sur le fond), dx / dy en pixels écran. */
    public void deplacerVue( int dx, int dy )
    {
        JViewport vp = this.getViewport();
        if ( vp == null ) return;

        Point p = vp.getViewPosition();
        p.translate( -dx, -dy );

        p.x = Math.max( 0, Math.min( p.x, this.getWidth()  - vp.getWidth()  ) );
        p.y = Math.max( 0, Math.min( p.y, this.getHeight() - vp.getHeight() ) );

        vp.setViewPosition( p );
    }

    /*
     * RESTE A FAIRE :
     *
     * - actualiser() : vider lstBlocs, puis creer un Bloc par classe
     *   (nombre de classes et donnees recuperes via le Controleur)
     *
     * - Bloc : calcul de la largeur et de la hauteur avec FontMetrics, compartiments
     *   (constantes d'enumeration, attributs, constructeurs et methodes)
     *
     * - placerBlocs() : placement simple des blocs en grille
     *
     * - Controleur : methodes qui renvoient des String / int / boolean (pas d'objet metier dans l'ihm)
     *     - aProjet(), getNbClasses(), getNomClasse(i), getStereotype(i), estAbstraite(i)
     *     - getConstantesEnum(i), getAttributs(i), getConstructeurs(i), getMethodes(i)
     *     - estAttributStatique(i, j), estMethodeStatique(i, j), estMethodeAbstraite(i, j)
     *
     * - Relations entre les classes (V3) : heritage, implementation, association, agregation, composition
     * - Placement automatique (V4)
     * - Zone de consultation (E3) : ajustement de la vue a la fenetre
     * - Classes imbriquees : non affichees
     * - Gestion d'erreurs (E4) : message si le fichier XML est invalide
     * - Export image / PDF de la vue (I3)
     */
}