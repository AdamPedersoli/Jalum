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
import java.awt.BasicStroke;
import java.util.ArrayList;
import java.util.List;

import src.ihm.Frame;
import src.ihm.Relation;
import static src.ihm.vision.ConstantesVision.*;

public class PanelVision extends JPanel
{
    private Frame      frame;
    private List<Bloc> lstBlocs;
    private List<Liaison> lstLiaisons;
    private Bloc       blocSelectionne;
    private double     zoom;

    public PanelVision( Frame frame )
    {
        this.frame    = frame;
        this.lstBlocs = new ArrayList<Bloc>();
        this.lstLiaisons = new ArrayList<Liaison>();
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

        JPanel panelBloc2     = FabriqueBloc.creerPanelBloc();
        JPanel panelEnTete2   = FabriqueBloc.creerEnTete( null, "Vehicule", true );
        JPanel panelAttribut2 = FabriqueBloc.creerCompartiment();
        JPanel panelMethodes2 = FabriqueBloc.creerCompartiment();

        panelAttribut2.add( FabriqueBloc.creerAttribut( '#', "vitesse", "double", false ) );
        panelAttribut2.add( FabriqueBloc.creerAttribut( '#', "poids"  , "int"   , false ) );

        panelBloc2.add( panelEnTete2 );
        panelBloc2.add( panelAttribut2 );
        panelBloc2.add( panelMethodes2 );
        this.add( panelBloc2 );

        Bloc bloc2 = new Bloc( panelBloc2 );
        bloc2.setPosition( MARGE + bloc.getLargeur() + 150, MARGE );
        this.lstBlocs.add( bloc2 );

                JPanel panelBloc3     = FabriqueBloc.creerPanelBloc();
        JPanel panelEnTete3   = FabriqueBloc.creerEnTete( "interface", "Roulable", false );
        JPanel panelAttribut3 = FabriqueBloc.creerCompartiment();
        JPanel panelMethodes3 = FabriqueBloc.creerCompartiment();

        panelBloc3.add( panelEnTete3 );
        panelBloc3.add( panelAttribut3 );
        panelBloc3.add( panelMethodes3 );
        this.add( panelBloc3 );

        Bloc bloc3 = new Bloc( panelBloc3 );
        bloc3.setPosition( MARGE, MARGE + bloc.getHauteur() + 150 );
        this.lstBlocs.add( bloc3 );

                JPanel panelBloc4     = FabriqueBloc.creerPanelBloc();
        JPanel panelEnTete4   = FabriqueBloc.creerEnTete( null, "Moteur", false );
        JPanel panelAttribut4 = FabriqueBloc.creerCompartiment();
        JPanel panelMethodes4 = FabriqueBloc.creerCompartiment();

        panelAttribut4.add( FabriqueBloc.creerAttribut( '-', "puissance", "int", false ) );

        panelBloc4.add( panelEnTete4 );
        panelBloc4.add( panelAttribut4 );
        panelBloc4.add( panelMethodes4 );
        this.add( panelBloc4 );

        Bloc bloc4 = new Bloc( panelBloc4 );
        bloc4.setPosition( MARGE + bloc.getLargeur() + 150, MARGE + bloc.getHauteur() + 150 );
        this.lstBlocs.add( bloc4 );

        this.addLiaison(0, 1, Relation.HERITAGE, null, null);
        this.addLiaison(0, 2, Relation.IMPLEMENTATION, null, null);
        this.addLiaison(0, 3, Relation.ASSOCIATION, "0..*", "1");


        this.majTaille();
    }

    public void vider()
    {
        this.lstBlocs.clear();
        this.blocSelectionne = null;
        this.lstLiaisons.clear();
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
    
    public void addLiaison(int idxSource, int idxCible, Relation type, String multSource, String multCible)
    {
        if (idxSource < 0 
            || idxSource >= this.lstBlocs.size()
            || idxCible < 0
            || idxCible >= this.lstBlocs.size())
        {
            return;
        }
        Bloc blocSource = this.lstBlocs.get(idxSource);
        Bloc blocCible = this.lstBlocs.get(idxCible);

        Liaison liaison = new Liaison(blocSource, blocCible, type, multSource, multCible);
        this.lstLiaisons.add(liaison);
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

    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        BasicStroke traitPlein = new BasicStroke(1);
        BasicStroke traitPointille = new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10, new float[]{6,4},0);
        for (Liaison l : this.lstLiaisons)
        {
            Bloc blocCible = l.getBlocCible();
            Bloc blocSource = l.getBlocSource();

            int xSource = blocSource.getX() + blocSource.getLargeur() /2;
            int ySource = blocSource.getY() + blocSource.getHauteur() /2;
            int xCible = blocCible.getX() + blocCible.getLargeur() /2;
            int yCible = blocCible.getY() + blocCible.getHauteur() /2;

            int dx = xSource - xCible;
            int dy = ySource - yCible;
            double fractionX = Double.MAX_VALUE;
            double fractionY = Double.MAX_VALUE;

            if (dx != 0)
            {
                fractionX = (blocCible.getLargeur() /2.0) / Math.abs(dx);
            }
            if (dy != 0)
            {
                fractionY = (blocCible.getHauteur() / 2.0) / Math.abs(dy);
            }

                        double fraction = Math.min(fractionX, fractionY);
            int xBord = (int) (xCible + (dx * fraction));
            int yBord = (int) (yCible + (dy * fraction));

            double fractionXSource = Double.MAX_VALUE;
            double fractionYSource = Double.MAX_VALUE;

            if (dx != 0)
            {
                fractionXSource = (blocSource.getLargeur() / 2.0) / Math.abs(dx);
            }
            if (dy != 0)
            {
                fractionYSource = (blocSource.getHauteur() / 2.0) / Math.abs(dy);
            }

            double fractionSource = Math.min(fractionXSource, fractionYSource);
            int xBordSource = (int) (xSource - (dx * fractionSource));
            int yBordSource = (int) (ySource - (dy * fractionSource));

            double angle = Math.atan2(dy, dx);
            int x1 = (int) (xBord + 12 * Math.cos(angle + Math.PI / 6));
            int y1 = (int) (yBord + 12 * Math.sin(angle + Math.PI / 6));
            int x2 = (int) (xBord + 12 * Math.cos(angle - Math.PI / 6));
            int y2 = (int) (yBord + 12 * Math.sin(angle - Math.PI / 6));

            g2.setColor(COULEUR_TRAIT);
            
            if (l.getType() == Relation.IMPLEMENTATION)
            {
                g2.setStroke(traitPointille);
            }
            else
            {
                g2.setStroke(traitPlein);
            }
            g2.drawLine(xBordSource, yBordSource, xBord, yBord);
            g2.setStroke(traitPlein);

            if (l.getType() == Relation.ASSOCIATION)
            {
                g2.drawLine(xBord, yBord, x1, y1);
                g2.drawLine(xBord, yBord, x2, y2);
            }
            else
            {
                int[] tabX = {xBord, x1, x2};
                int[] tabY = {yBord, y1, y2};
                g2.setColor(COULEUR_BLOC);
                g2.fillPolygon(tabX, tabY, 3);
                g2.setColor(COULEUR_TRAIT);
                g2.drawPolygon(tabX, tabY, 3);
            }
            if (l.getMultCible() != null)
            {
                int xTexteCible = (int) (xBord + 20 * Math.cos(angle + Math.PI / 4));
                int yTexteCible = (int) (yBord + 20 * Math.sin(angle + Math.PI / 4));
                g2.drawString(l.getMultCible(), xTexteCible, yTexteCible);
            }
            if (l.getMultSource() != null)
            {
                int xTexteSource = (int) (xBordSource + 20 * Math.cos(angle + Math.PI + Math.PI / 4));
                int yTexteSource = (int) (yBordSource + 20 * Math.sin(angle + Math.PI + Math.PI / 4));
                g2.drawString(l.getMultSource(), xTexteSource, yTexteSource);
            }
        }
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