package src.ihm.vision;

import static src.ihm.vision.ConstantesVision.COULEUR_BLOC;
import static src.ihm.vision.ConstantesVision.COULEUR_ENTETE;
import static src.ihm.vision.ConstantesVision.COULEUR_POINTS;
import static src.ihm.vision.ConstantesVision.COULEUR_TRAIT;
import static src.ihm.vision.ConstantesVision.PADDING;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.font.TextAttribute;
import java.util.HashMap;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import src.ihm.StyleOutils;

public final class FabriqueBloc
{
    private FabriqueBloc()
    {
    }


    public static JPanel creerPanelBloc()
    {
        JPanel panelBloc = new PanelBlocArrondi();

        panelBloc.setBorder( BorderFactory.createEmptyBorder( 1, 1, 1, 1 ) );
        panelBloc.setBackground( COULEUR_BLOC );
        panelBloc.setOpaque( false );
        panelBloc.setLayout( new BoxLayout( panelBloc, BoxLayout.Y_AXIS ) );

        return panelBloc;
    }


    public static JPanel creerEnTete( String stereotype, String nom, boolean estAbstraite )
    {
        JPanel panelEnTete = new PanelEnTeteArrondi();
        panelEnTete.setLayout( new BoxLayout( panelEnTete, BoxLayout.Y_AXIS ) );
        panelEnTete.setOpaque( false );
        panelEnTete.setBackground( COULEUR_ENTETE );
        panelEnTete.setBorder( BorderFactory.createEmptyBorder( 4, PADDING, 4, PADDING ) );

        if ( stereotype != null && !stereotype.isBlank() )
        {
            JLabel lblStereotype = new JLabel( "«" + stereotype + "»" );
            lblStereotype.setAlignmentX( Component.CENTER_ALIGNMENT );
            panelEnTete.add( lblStereotype );
        }

        int style = Font.BOLD;
        if ( estAbstraite )
            style = Font.BOLD | Font.ITALIC;

        JLabel lblNom = new JLabel( nom != null ? nom : "" );
        lblNom.setFont( lblNom.getFont().deriveFont( style ) );
        lblNom.setAlignmentX( Component.CENTER_ALIGNMENT );
        panelEnTete.add( lblNom );

        panelEnTete.setAlignmentX( Component.LEFT_ALIGNMENT );
        panelEnTete.setMaximumSize( new Dimension( Integer.MAX_VALUE, panelEnTete.getPreferredSize().height ) );

        return panelEnTete;
    }


    public static JPanel creerCompartiment()
    {
        JPanel panelCompartiment = new JPanel();
        panelCompartiment.setLayout( new GridLayout( 0, 1 ) );
        panelCompartiment.setOpaque( false );
        panelCompartiment.setAlignmentX( Component.LEFT_ALIGNMENT );
        panelCompartiment.setBorder( BorderFactory.createCompoundBorder( BorderFactory.createMatteBorder( 1, 0, 0, 0, COULEUR_TRAIT ),
            BorderFactory.createEmptyBorder( 4, PADDING, 4, PADDING ) ) );

        return panelCompartiment;
    }


    public static JLabel creerAttribut( char visibilite, String nom, String type, boolean estStatique )
    {
        return FabriqueBloc.creerMembre( visibilite, nom, type, estStatique );
    }


    public static JLabel creerMethode( char visibilite, String nom, String type, boolean estStatique )
    {
        return FabriqueBloc.creerMembre( visibilite, nom, type, estStatique );
    }


    private static JLabel creerMembre( char visibilite, String nom, String type, boolean estStatique )
    {
        String txt = visibilite + " " + nom + " : " + type;
        JLabel lbl = new JLabel( txt );

        if ( estStatique )
        {
            HashMap<TextAttribute, Object> attributs = new HashMap<TextAttribute, Object>();
            attributs.put( TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON );
            lbl.setFont( lbl.getFont().deriveFont( attributs ) );
        }

        return lbl;
    }


    public static JLabel creerLibelle( String txt )
    {
        return new JLabel( txt );
    }


    public static JLabel creerPoints( boolean estStructure, String txt )
    {
        JLabel lblPoints = new JLabel( txt );

        lblPoints.setForeground( estStructure ? COULEUR_TRAIT : COULEUR_POINTS );
        lblPoints.setVerticalAlignment( JLabel.TOP );
        lblPoints.setBorder( BorderFactory.createEmptyBorder( 0, 6, 0, 0 ) );

        return lblPoints;
    }


    public static JPanel creerLigne( JLabel lblContenu, JLabel lblPoints )
    {
        JPanel panelLigne = new JPanel( new BorderLayout() );

        panelLigne.setOpaque( false );
        panelLigne.setAlignmentX( Component.LEFT_ALIGNMENT );

        if ( lblContenu != null )
            panelLigne.add( lblContenu, BorderLayout.CENTER );
        panelLigne.add( lblPoints, BorderLayout.EAST );

        return panelLigne;
    }


    /*--------------------------------------*/
    /* Classes internes nommées de panneaux */
    /*--------------------------------------*/

    private static class PanelBlocArrondi extends JPanel
    {
        @Override
        protected void paintComponent( Graphics g )
        {
            StyleOutils.dessinerArrondi( g, this );
            super.paintComponent( g );
            g.setColor( COULEUR_TRAIT );
            g.drawRoundRect( 0, 0, this.getWidth() - 1, this.getHeight() - 1, 15, 15 );
        }
    }


    private static class PanelEnTeteArrondi extends JPanel
    {
        @Override
        protected void paintComponent( Graphics g )
        {
            StyleOutils.dessinerArrondi( g, this );
            super.paintComponent( g );
        }
    }
}
