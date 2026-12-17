package src.ihm.vision;

import java.awt.Color;
import java.awt.Font;

public final class ConstantesVision
{
    public static final int    PADDING                = 8;
    public static final int    MARGE                  = 30;
    public static final int    LARGEUR_MIN            = 120;
    public static final int    HAUTEUR_MIN            = 60;

    public static final double ZOOM_MIN               = 0.25;                                   // 25 %
    public static final double ZOOM_MAX               = 2.0;                                    // 200 %
    public static final double ZOOM_PAS               = 0.1;                                    // 10 % par cran de molette

    public static final char   LIAISON_HERITAGE       = 'H';
    public static final char   LIAISON_IMPLEMENTATION = 'I';
    public static final char   LIAISON_ASSOCIATION    = 'A';

    public static final Color  COULEUR_BLOC           = new Color( 255, 255, 255 );
    public static final Color  COULEUR_ENTETE         = new Color( 242, 242, 238 );
    public static final Color  COULEUR_TRAIT          = new Color( 60, 60, 60 );
    public static final Color  COULEUR_TXT            = new Color( 30, 30, 30 );
    public static final Color  COULEUR_POINTS         = new Color( 130, 130, 130 );

    public static final String TXT_NON_COCHE          = "☐";                                    // bouton cacher, non coché
    public static final String TXT_COCHE              = "☒";                                    // bouton cacher, coché
    public static final String TXT_REAFFICHER         = "...";                                  // bouton réafficher

    public static final Font   POLICE                 = new Font( "SansSerif", Font.PLAIN, 13 );

    static final int    ECART_X                = 60;   // entre deux blocs voisins
    public static final int    ECART_Y                = 90;   // entre deux niveaux
    public static final int    ECART_MIN              = 40;   // en dessous : on redispose

    private ConstantesVision()
    {
    }
}
