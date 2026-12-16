package src.ihm.vision;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class GSouris extends MouseAdapter
{
    private static final int SEUIL_CLIC = 3;

    private PanelVision      panel;

    private Bloc             blocDeplace;
    private int              decalageX;
    private int              decalageY;
    private int              derniereX;
    private int              derniereY;
    private int              departX;
    private int              departY;
    private boolean          pointsPresse;
    private boolean          clicPoints;

    public GSouris(PanelVision panel)
    {
        this.panel = panel;
    }


    @Override
    public void mousePressed( MouseEvent e )
    {
        this.derniereX  = e.getXOnScreen();
        this.derniereY  = e.getYOnScreen();
        this.departX    = e.getXOnScreen();
        this.departY    = e.getYOnScreen();
        this.clicPoints = false;

        int x = this.panel.getZoomX( e );
        int y = this.panel.getZoomY( e );

        this.blocDeplace  = this.panel.blocEn( x, y );
        this.pointsPresse = this.blocDeplace != null && this.blocDeplace.estSurPoints( x, y );

        if ( this.blocDeplace != null )
        {
            this.decalageX = x - this.blocDeplace.getX();
            this.decalageY = y - this.blocDeplace.getY();
        }
    }


    @Override
    public void mouseReleased( MouseEvent e )
    {
        if ( this.blocDeplace != null && this.pointsPresse && Math.abs( e.getXOnScreen() - this.departX ) <= SEUIL_CLIC
            && Math.abs( e.getYOnScreen() - this.departY ) <= SEUIL_CLIC )
        {
            this.clicPoints = this.blocDeplace.basculer( this.panel.getZoomX( e ), this.panel.getZoomY( e ) );
            this.panel.majTaille();
        }

        this.pointsPresse = false;
        this.blocDeplace  = null;
    }


    @Override
    public void mouseDragged( MouseEvent e )
    {
        if ( this.blocDeplace != null )
        {
            this.blocDeplace.setPosition( this.panel.getZoomX( e ) - this.decalageX, this.panel.getZoomY( e ) - this.decalageY );
            this.panel.notifierDeplacementBloc( this.blocDeplace );
            this.panel.majTaille();
        } else
        {
            this.panel.deplacerVue( e.getXOnScreen() - this.derniereX, e.getYOnScreen() - this.derniereY );
        }

        this.derniereX = e.getXOnScreen();
        this.derniereY = e.getYOnScreen();
    }


    @Override
    public void mouseClicked( MouseEvent e )
    {
        if ( this.clicPoints )
        {
            this.clicPoints = false;
            return;
        }

        this.panel.selectionner( this.panel.blocEn( this.panel.getZoomX( e ), this.panel.getZoomY( e ) ) );
    }


    @Override
    public void mouseWheelMoved( MouseWheelEvent e )
    {
        this.panel.zoomer( e.getWheelRotation(), e.getX(), e.getY() );
    }
}
