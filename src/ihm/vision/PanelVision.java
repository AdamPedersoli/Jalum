package src.ihm.vision;

import static src.ihm.vision.ConstantesVision.LIAISON_ASSOCIATION;
import static src.ihm.vision.ConstantesVision.LIAISON_HERITAGE;
import static src.ihm.vision.ConstantesVision.LIAISON_IMPLEMENTATION;
import static src.ihm.vision.ConstantesVision.MARGE;
import static src.ihm.vision.ConstantesVision.ZOOM_MAX;
import static src.ihm.vision.ConstantesVision.ZOOM_MIN;
import static src.ihm.vision.ConstantesVision.ZOOM_PAS;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;

import src.Controleur;

public class PanelVision extends JPanel
{
    private Controleur    ctrl;
    private List<Bloc>    lstBlocs;
    private List<Liaison> lstLiaisons;
    private Bloc          blocSelectionne;
    private double        zoom;
    private boolean       liaisonCoudees;

    public PanelVision(Controleur ctrl)
    {
        this.ctrl           = ctrl;
        this.lstBlocs       = new ArrayList<Bloc>();
        this.lstLiaisons    = new ArrayList<Liaison>();
        this.zoom           = 1.0;
        this.liaisonCoudees = false;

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

        panelAttribut.add( FabriqueBloc.creerAttribut( '+', "NB_ROUES", "int", true ) );
        panelAttribut.add( FabriqueBloc.creerAttribut( '-', "marque", "String", false ) );
        panelAttribut.add( FabriqueBloc.creerAttribut( '-', "année", "int", false ) );
        panelAttribut.add( FabriqueBloc.creerAttribut( '-', "modèle", "String", false ) );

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
        panelAttribut2.add( FabriqueBloc.creerAttribut( '#', "poids", "int", false ) );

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

        this.addLiaison( 0, 1, LIAISON_HERITAGE, null, null );
        this.addLiaison( 0, 2, LIAISON_IMPLEMENTATION, null, null );
        this.addLiaison( 0, 3, LIAISON_ASSOCIATION, "0..*", "1" );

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


    public void addClasse( String nom, String stereotype, boolean estAbstraite, List<String> lstConstantes, List<String> lstAttributs,
        List<String> lstConstructeurs, List<String> lstMethodes )
    {
        this.addClasse( nom, stereotype, estAbstraite, 0, 0, lstConstantes, lstAttributs, lstConstructeurs, lstMethodes );
    }


    public void addClasse( String nom, String stereotype, boolean estAbstraite, int posX, int posY, List<String> lstConstantes, List<String> lstAttributs,
        List<String> lstConstructeurs, List<String> lstMethodes )
    {
        Bloc bloc = new Bloc( nom, stereotype, estAbstraite, lstConstantes, lstAttributs, lstConstructeurs, lstMethodes );

        bloc.setPosition( posX, posY );
        this.add( bloc.getPanel() );
        this.lstBlocs.add( bloc );
    }


    public void majClasse( int idxClasse, String nom, String stereotype, boolean estAbstraite, List<String> lstConstantes, List<String> lstAttributs,
        List<String> lstConstructeurs, List<String> lstMethodes )
    {
        if ( idxClasse < 0 || idxClasse >= this.lstBlocs.size() )
            return;

        this.lstBlocs.get( idxClasse ).mettreAJour( nom, stereotype, estAbstraite, lstConstantes, lstAttributs, lstConstructeurs, lstMethodes );
        this.majTaille();
    }


    public void addLiaison( int idxSource, int idxCible, char type, String multSource, String multCible )
    {
        if ( idxSource < 0 || idxSource >= this.lstBlocs.size() || idxCible < 0 || idxCible >= this.lstBlocs.size() )
        {
            return;
        }

        Bloc    blocSource = this.lstBlocs.get( idxSource );
        Bloc    blocCible  = this.lstBlocs.get( idxCible );

        Liaison liaison    = new Liaison( blocSource, blocCible, type, multSource, multCible );
        this.lstLiaisons.add( liaison );
    }


    public double getZoom()
    {
        return this.zoom;
    }


    @Override
    public void paint( Graphics g )
    {
        Graphics2D g2 = (Graphics2D) g;

        g2.setColor( this.getBackground() );
        g2.fillRect( 0, 0, this.getWidth(), this.getHeight() );
        g2.scale( this.zoom, this.zoom );

        super.paint( g2 );
    }


    @Override
    public void paintComponent( Graphics g )
    {
        super.paintComponent( g );
        Graphics2D g2 = (Graphics2D) g;

        for ( Liaison l : this.lstLiaisons )
            l.dessiner( g2, this.liaisonCoudees );
    }


    private JViewport getViewport()
    {
        return (JViewport) SwingUtilities.getAncestorOfClass( JViewport.class, this );
    }


    public int getZoomX( MouseEvent e )
    {
        return (int) (e.getX() / this.zoom);
    }


    public int getZoomY( MouseEvent e )
    {
        return (int) (e.getY() / this.zoom);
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
        this.repaint();

        if ( this.ctrl != null && bloc != null )
        {
            int idx = this.lstBlocs.indexOf( bloc );
            if ( idx != -1 )
                this.ctrl.selectionnerClasse( idx );
        }
    }


    public void selectionnerIndex( int idxClasse )
    {
        if ( idxClasse >= 0 && idxClasse < this.lstBlocs.size() )
        {
            this.blocSelectionne = this.lstBlocs.get( idxClasse );
            this.repaint();
        }
    }


    public void notifierDeplacementBloc( Bloc bloc )
    {
        if ( this.ctrl != null && bloc != null )
        {
            int idx = this.lstBlocs.indexOf( bloc );
            if ( idx != -1 )
            {
                this.ctrl.setPosXClasse( idx, bloc.getX() );
                this.ctrl.setPosYClasse( idx, bloc.getY() );
            }
        }
    }


    public void changerChoixLiaisons()
    {
        this.liaisonCoudees = !this.liaisonCoudees;
        this.repaint();
    }


    public void majTaille()
    {
        int maxX = 0;
        int maxY = 0;

        for ( Bloc b : this.lstBlocs )
        {
            maxX = Math.max( maxX, b.getX() + b.getLargeur() );
            maxY = Math.max( maxY, b.getY() + b.getHauteur() );
        }

        int       extraX = 0;
        int       extraY = 0;

        JViewport vp     = this.getViewport();
        if ( vp != null )
        {
            extraX = vp.getExtentSize().width;
            extraY = vp.getExtentSize().height;
        }

        this.setPreferredSize( new Dimension( (int) ((maxX + MARGE) * this.zoom) + extraX, (int) ((maxY + MARGE) * this.zoom) + extraY ) );
        this.revalidate();
        this.repaint();
    }


    public void zoomer( int crans, int sourisX, int sourisY )
    {
        double nouveau = this.zoom * Math.pow( 1 + ZOOM_PAS, -crans );
        nouveau = Math.max( ZOOM_MIN, Math.min( ZOOM_MAX, nouveau ) );

        if ( nouveau == this.zoom )
            return;

        double    mx = sourisX / this.zoom;
        double    my = sourisY / this.zoom;

        JViewport vp = this.getViewport();
        int       sx = 0;
        int       sy = 0;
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
            int nx = Math.max( 0, (int) (mx * this.zoom) - sx );
            int ny = Math.max( 0, (int) (my * this.zoom) - sy );

            SwingUtilities.invokeLater( new ActionPositionViewport( vp, nx, ny ) );
        }
    }


    public void deplacerVue( int dx, int dy )
    {
        JViewport vp = this.getViewport();
        if ( vp == null )
            return;

        Point p = vp.getViewPosition();
        p.translate( -dx, -dy );

        p.x = Math.max( 0, Math.min( p.x, this.getWidth() - vp.getWidth() ) );
        p.y = Math.max( 0, Math.min( p.y, this.getHeight() - vp.getHeight() ) );

        vp.setViewPosition( p );
    }


    /*----------------------------------------*/
    /* Classe interne nommée pour le viewport */
    /*----------------------------------------*/

    private static class ActionPositionViewport implements Runnable
    {
        private final JViewport vp;
        private final int       nx;
        private final int       ny;

        public ActionPositionViewport(JViewport vp, int nx, int ny)
        {
            this.vp = vp;
            this.nx = nx;
            this.ny = ny;
        }


        @Override
        public void run()
        {
            this.vp.validate();
            this.vp.setViewPosition( new Point( this.nx, this.ny ) );
        }
    }
}
