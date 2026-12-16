package src.ihm.vision;

import static src.ihm.vision.ConstantesVision.COULEUR_BLOC;
import static src.ihm.vision.ConstantesVision.COULEUR_TRAIT;
import static src.ihm.vision.ConstantesVision.LIAISON_ASSOCIATION;
import static src.ihm.vision.ConstantesVision.LIAISON_IMPLEMENTATION;

import java.awt.BasicStroke;
import java.awt.Graphics2D;

public class Liaison
{
    private static final BasicStroke TRAIT_PLEIN     = new BasicStroke( 1 );
    private static final BasicStroke TRAIT_POINTILLE = new BasicStroke( 1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10, new float[] {
        6,
        4 }, 0 );

    private Bloc                     blocSource;
    private Bloc                     blocCible;
    private char                     type;
    private String                   multSource;
    private String                   multCible;

    public Liaison(Bloc blocSource, Bloc blocCible, char type, String multSource, String multCible)
    {
        this.blocSource = blocSource;
        this.blocCible  = blocCible;
        this.type       = type;
        this.multSource = multSource;
        this.multCible  = multCible;
    }


    public Bloc getBlocSource()
    {
        return this.blocSource;
    }


    public Bloc getBlocCible()
    {
        return this.blocCible;
    }


    public char getType()
    {
        return this.type;
    }


    public String getMultSource()
    {
        return this.multSource;
    }


    public String getMultCible()
    {
        return this.multCible;
    }


    public void dessiner( Graphics2D g2, boolean liaisonCoudee )
    {
        int    xSource         = this.blocSource.getX() + this.blocSource.getLargeur() / 2;
        int    ySource         = this.blocSource.getY() + this.blocSource.getHauteur() / 2;
        int    xCible          = this.blocCible.getX() + this.blocCible.getLargeur() / 2;
        int    yCible          = this.blocCible.getY() + this.blocCible.getHauteur() / 2;

        int    dx              = xSource - xCible;
        int    dy              = ySource - yCible;
        double fractionX       = (dx != 0) ? (this.blocCible.getLargeur() / 2.0) / Math.abs( dx ) : Double.MAX_VALUE;
        double fractionY       = (dy != 0) ? (this.blocCible.getHauteur() / 2.0) / Math.abs( dy ) : Double.MAX_VALUE;
        double fraction        = Math.min( fractionX, fractionY );
        int    xBordCible      = (int) (xCible + (dx * fraction));
        int    yBordCible      = (int) (yCible + (dy * fraction));

        double fractionXSource = (dx != 0) ? (this.blocSource.getLargeur() / 2.0) / Math.abs( dx ) : Double.MAX_VALUE;
        double fractionYSource = (dy != 0) ? (this.blocSource.getHauteur() / 2.0) / Math.abs( dy ) : Double.MAX_VALUE;
        double fractionSource  = Math.min( fractionXSource, fractionYSource );
        int    xBordSource     = (int) (xSource - (dx * fractionSource));
        int    yBordSource     = (int) (ySource - (dy * fractionSource));

        g2.setColor( COULEUR_TRAIT );
        g2.setStroke( this.type == LIAISON_IMPLEMENTATION ? TRAIT_POINTILLE : TRAIT_PLEIN );

        double angleCible;
        double angleSource;

        if ( liaisonCoudee )
        {
            boolean sortieCote  = fractionXSource < fractionYSource;
            boolean arriveeCote = fractionX < fractionY;

            int     xCoude1;
            int     yCoude1;
            int     xCoude2;
            int     yCoude2;

            if ( sortieCote && arriveeCote )
            {
                int xMilieu = (xBordSource + xBordCible) / 2;

                xCoude1 = xMilieu;
                yCoude1 = yBordSource;
                xCoude2 = xMilieu;
                yCoude2 = yBordCible;
            } else if ( !sortieCote && !arriveeCote )
            {
                int yMilieu = (yBordSource + yBordCible) / 2;

                xCoude1 = xBordSource;
                yCoude1 = yMilieu;
                xCoude2 = xBordCible;
                yCoude2 = yMilieu;
            } else if ( sortieCote )
            {
                xCoude1 = xBordCible;
                yCoude1 = yBordSource;
                xCoude2 = xBordCible;
                yCoude2 = yBordSource;
            } else
            {
                xCoude1 = xBordSource;
                yCoude1 = yBordCible;
                xCoude2 = xBordSource;
                yCoude2 = yBordCible;
            }

            g2.drawLine( xBordSource, yBordSource, xCoude1, yCoude1 );
            g2.drawLine( xCoude1, yCoude1, xCoude2, yCoude2 );
            g2.drawLine( xCoude2, yCoude2, xBordCible, yBordCible );

            angleCible  = Math.atan2( yCoude2 - yBordCible, xCoude2 - xBordCible );
            angleSource = Math.atan2( yCoude1 - yBordSource, xCoude1 - xBordSource );
        } else
        {
            g2.drawLine( xBordSource, yBordSource, xBordCible, yBordCible );

            angleCible  = Math.atan2( dy, dx );
            angleSource = angleCible + Math.PI;
        }

        g2.setStroke( TRAIT_PLEIN );

        this.dessinerPointeFleche( g2, xBordCible, yBordCible, angleCible );
        this.dessinerMultiplicite( g2, this.multCible, xBordCible, yBordCible, angleCible );
        this.dessinerMultiplicite( g2, this.multSource, xBordSource, yBordSource, angleSource );
    }


    private void dessinerPointeFleche( Graphics2D g2, int xBord, int yBord, double angle )
    {
        int x1 = (int) (xBord + 12 * Math.cos( angle + Math.PI / 6 ));
        int y1 = (int) (yBord + 12 * Math.sin( angle + Math.PI / 6 ));
        int x2 = (int) (xBord + 12 * Math.cos( angle - Math.PI / 6 ));
        int y2 = (int) (yBord + 12 * Math.sin( angle - Math.PI / 6 ));

        if ( this.type == LIAISON_ASSOCIATION )
        {
            g2.drawLine( xBord, yBord, x1, y1 );
            g2.drawLine( xBord, yBord, x2, y2 );
        } else
        {
            int[] tabX = {
                xBord,
                x1,
                x2 };
            int[] tabY = {
                yBord,
                y1,
                y2 };
            g2.setColor( COULEUR_BLOC );
            g2.fillPolygon( tabX, tabY, 3 );
            g2.setColor( COULEUR_TRAIT );
            g2.drawPolygon( tabX, tabY, 3 );
        }
    }


    private void dessinerMultiplicite( Graphics2D g2, String texte, int xBord, int yBord, double angle )
    {
        if ( texte == null )
            return;

        int xTexte = (int) (xBord + 20 * Math.cos( angle + Math.PI / 4 ));
        int yTexte = (int) (yBord + 20 * Math.sin( angle + Math.PI / 4 ));
        g2.drawString( texte, xTexte, yTexte );
    }
}
