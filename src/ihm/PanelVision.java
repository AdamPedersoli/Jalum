package src.ihm.configuration;

import javax.swing.JPanel;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.TextAttribute;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import src.Controleur;

public class PanelVision extends JPanel
{
    private static final int   PADDING     = 8;
    private static final int   MARGE       = 30;
    private static final int   LARGEUR_MIN = 120;

    private static final Color COULEUR_BLOC  = new Color( 255, 253, 235 );
    private static final Color COULEUR_TRAIT = new Color(  60,  60,  60 );
    private static final Color COULEUR_TXT   = new Color(  30,  30,  30 );

    private static final Font  POLICE = new Font( "SansSerif", Font.PLAIN, 13 );

    private Controleur ctrl;
    private List<Bloc> lstBlocs;

    public PanelVision( Controleur ctrl )
    {
        this.ctrl     = ctrl;
        this.lstBlocs = new ArrayList<Bloc>();

        this.setBackground( Color.WHITE );
        this.setOpaque( true );
    }

    public void vider()
    {
        this.lstBlocs.clear();
    }

        public void addClasse( String       nom, 
                               String       stereotype, 
                               boolean      estAbstraite,
                               List<String> lstConstantes,
                               List<String> lstAttributs,
                               List<String> lstConstructeurs, 
                               List<String> lstMethodes)
            this.
    {
        this.lstBlocs.add(new Bloc(nom, 
                                   stereotype,
                                   estAbstraite,
                                   lstConstantes, 
                                   lstAttributs,
                                   lstConstructeurs, 
                                   lstMethodes));
    }

    private class Bloc
    {
        //Donnée reçu par constructeur.
        private String       nom;
        private String       stereotype;
        private boolean      estAbstraite;
        private List<String> lstConstantes;
        private List<String> lstAttributs;
        private List<String> lstConstructeurs;
        private List<String> lstMethodes;
        
        private int x;
        private int y;

    public Bloc( String nom, 
                 String stereotype,
                 boolean estAbstraite,
                 List<String> lstConstantes,
                 List<String> lstAttributs,
                 List<String> lstConstructeurs,
                 List<String> lstMethodes )
        {

       this.nom = nom;
       this.stereotype          =     stereotype;
       this.estAbstraite        =     estAbstraite;
       this.lstConstantes       =     lstConstantes;
       this.lstConstructeurs    =     lstConstructeurs;
       this.lstMethodes         =     lstMethodes;
       this.lstAttributs        =     lstAttributs;
        }
    }
}
    /*
     * RESTE A FAIRE :
     *
     * - actualiser() : vider lstBlocs, puis creer un Bloc par classe
     *   (nombre de classes et donnees recuperes via le Controleur)
     *
     * - Classe interne Bloc : un rectangle + les lignes de texte d'une classe
     *     - en-tete : stereotype (<<interface>>, <<enumeration>>) + nom (italique si abstraite)
     *     - compartiment des constantes d'enumeration
     *     - compartiment des attributs (souligne si statique)
     *     - compartiment des constructeurs et methodes (souligne si statique, italique si abstraite)
     *     - calcul de la largeur et de la hauteur du bloc avec FontMetrics
     *     - dessiner(Graphics2D) : fond, separateurs entre compartiments, texte, contour
     *
     * - placerBlocs() : placement simple des blocs en grille (retour a la ligne selon la largeur du panel)
     *
     * - paintComponent(Graphics) : antialiasing, message d'accueil si aucun projet,
     *   sinon placement puis dessin de chaque bloc
     *
     * - Controleur : methodes qui renvoient des String / int / boolean (pas d'objet metier dans l'ihm)
     *     - aProjet(), getNbClasses(), getNomClasse(i), getStereotype(i), estAbstraite(i)
     *     - getConstantesEnum(i), getAttributs(i), getConstructeurs(i), getMethodes(i)
     *     - estAttributStatique(i, j), estMethodeStatique(i, j), estMethodeAbstraite(i, j)
     *
     * - Relations entre les classes (V3) :
     *     - heritage : trait plein + triangle vide vers le parent
     *     - implementation : trait en pointilles + triangle vide
     *     - association, agregation, composition (le modele ne les contient pas encore)
     *
     * - Placement automatique (V4) :
     *     - niveau de chaque classe (parents au-dessus des enfants)
     *     - ordre dans chaque niveau pour limiter le croisement des fleches
     *     - 0 chevauchement de blocs
     *
     * - Interactivite (I1) : deplacer un bloc par glisser-deplacer, en memorisant sa position
     *
     * - Zone de consultation (E3) :
     *     - zoom de 25 % a 200 % a la molette
     *     - deplacement de la vue par glisser-deplacer sur le fond
     *     - ajustement de la vue a la fenetre
     *
     * - Classes imbriquees : non affichees
     *
     * - Gestion d'erreurs (E4) : afficher un message si le fichier XML est invalide
     *
     * - Export image / PDF de la vue (I3)
     */
