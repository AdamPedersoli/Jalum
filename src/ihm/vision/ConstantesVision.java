package src.ihm.vision;

import java.awt.Color;
import java.awt.Font;

public final class ConstantesVision
{
    static final int    PADDING                = 8;
    static final int    MARGE                  = 30;
    static final int    LARGEUR_MIN            = 120;
    static final int    HAUTEUR_MIN            = 60;

    static final double ZOOM_MIN               = 0.25;                                   // 25 %
    static final double ZOOM_MAX               = 2.0;                                    // 200 %
    static final double ZOOM_PAS               = 0.1;                                    // 10 % par cran de molette

    static final char   LIAISON_HERITAGE       = 'H';
    static final char   LIAISON_IMPLEMENTATION = 'I';
    static final char   LIAISON_ASSOCIATION    = 'A';

    static final Color  COULEUR_BLOC           = new Color( 255, 255, 255 );
    static final Color  COULEUR_ENTETE         = new Color( 242, 242, 238 );
    static final Color  COULEUR_TRAIT          = new Color( 60, 60, 60 );
    static final Color  COULEUR_TXT            = new Color( 30, 30, 30 );
    static final Color  COULEUR_POINTS         = new Color( 130, 130, 130 );

    static final String TXT_NON_COCHE          = "☐";                                    // bouton cacher, non coché
    static final String TXT_COCHE              = "☒";                                    // bouton cacher, coché
    static final String TXT_REAFFICHER         = "...";                                  // bouton réafficher

    static final Font   POLICE                 = new Font( "SansSerif", Font.PLAIN, 13 );

    private ConstantesVision()
    {
    }
}
