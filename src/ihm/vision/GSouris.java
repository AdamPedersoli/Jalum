package src.ihm.vision;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class GSouris extends MouseAdapter
{
    private PanelVision panel;

    private Bloc blocDeplace;
    private int  decalageX;
    private int  decalageY;
    private int  derniereX;
    private int  derniereY;

    public GSouris( PanelVision panel )
    {
        this.panel = panel;
    }

    public void mousePressed( MouseEvent e )
    {
        this.derniereX = e.getX();
        this.derniereY = e.getY();

        int x = this.panel.getZoomX( e );
        int y = this.panel.getZoomY( e );

        this.blocDeplace = this.panel.blocEn( x, y );

        if ( this.blocDeplace != null )
        {
            this.decalageX = x - this.blocDeplace.getX();
            this.decalageY = y - this.blocDeplace.getY();
        }
    }

    public void mouseReleased( MouseEvent e )
    {
        this.blocDeplace = null;
    }

    public void mouseDragged( MouseEvent e )
    {
        if ( this.blocDeplace != null )
        {
            this.blocDeplace.setPosition( this.panel.getZoomX( e ) - this.decalageX,
                                          this.panel.getZoomY( e ) - this.decalageY );
            this.panel.majTaille();
        }
    }

    public void mouseClicked( MouseEvent e )
    {
        this.panel.selectionner( this.panel.blocEn( this.panel.getZoomX( e ),
                                                    this.panel.getZoomY( e ) ) );
    }

    public void mouseWheelMoved( MouseWheelEvent e )
    {
        this.panel.zoomer( e.getWheelRotation(), e.getX(), e.getY() );
    }
}