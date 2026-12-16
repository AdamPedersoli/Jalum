package src.ihm.vision;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

import src.ihm.StyleOutils;
import static src.ihm.vision.ConstantesVision.*;

/** En-tête d'un bloc : stéréotype (optionnel) et nom de la classe. Sans bouton. */
public class PanelEnTete extends JPanel
{
    private String  nom;
    private String  stereotype;
    private boolean estAbstraite;

    public PanelEnTete( String nom, String stereotype, boolean estAbstraite )
    {
        this.nom          = nom;
        this.stereotype   = stereotype;
        this.estAbstraite = estAbstraite;

        this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
        this.setOpaque( false );
        this.setBackground( COULEUR_ENTETE );
        this.setBorder( BorderFactory.createEmptyBorder( 4, PADDING, 4, PADDING ) );

        if ( this.stereotype != null )
        {
            JLabel lblStereotype = new JLabel( "«" + this.stereotype + "»" );
            lblStereotype.setAlignmentX( Component.CENTER_ALIGNMENT );
            this.add( lblStereotype );
        }

        int style = Font.BOLD;
        if ( this.estAbstraite ) style = Font.BOLD | Font.ITALIC;

        JLabel lblNom = new JLabel( this.nom );
        lblNom.setFont( lblNom.getFont().deriveFont( style ) );
        lblNom.setAlignmentX( Component.CENTER_ALIGNMENT );
        this.add( lblNom );

        this.setAlignmentX( Component.LEFT_ALIGNMENT );
        this.setMaximumSize( new Dimension( Integer.MAX_VALUE, this.getPreferredSize().height ) );
    }

    public String  getNom()          { return this.nom;          }
    public String  getStereotype()   { return this.stereotype;   }
    public boolean estAbstraite()    { return this.estAbstraite; }

    protected void paintComponent( Graphics g )
    {
        StyleOutils.dessinerArrondi( g, this );
        super.paintComponent( g );
    }
}