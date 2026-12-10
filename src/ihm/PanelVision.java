package src.ihm;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.font.TextAttribute;
import java.awt.Graphics;
import java.util.HashMap;
import java.util.Map;

import src.Controleur;

public class PanelVision extends JPanel
{
    private static final int   PADDING     = 8;
    private static final int   MARGE       = 30;
    private static final int   LARGEUR_MIN = 120;

    private static final Color COULEUR_BLOC   = new Color(255, 255, 255);
    private static final Color COULEUR_ENTETE = new Color(242, 242, 238);
    private static final Color COULEUR_TRAIT  = new Color( 60,  60,  60);
    private static final Color COULEUR_TXT    = new Color( 30,  30,  30);

    private static final Font  POLICE = new Font( "SansSerif", Font.PLAIN, 13 );

    private Controleur ctrl;

    public PanelVision( Controleur ctrl )
    {
        this.ctrl = ctrl;

        this.setBackground(Color.decode("#F7F8FA"));
        this.setOpaque(true);
        this.setLayout(null);

        this.genererExemple();
    }

    private void genererExemple()
    {
        JPanel panelBloc;
        JPanel panelEnTete;
        JPanel panelAttribut;
        JPanel panelMethodes;
        JLabel lblMarque;
        JLabel lblAnnee;
        JLabel lblModele;
        JLabel lblNbRoues;

        panelBloc = new JPanel()
        {
            protected void paintComponent(Graphics g)
            {
                StyleOutils.dessinerArrondi(g, this);
                super.paintComponent(g);
                g.setColor(COULEUR_TRAIT);
                g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            }
        };
        panelEnTete = this.creerEnTete(null,
                                       "Voiture",
                                       false);
        panelEnTete.setAlignmentX( Component.LEFT_ALIGNMENT );
        panelEnTete.setMaximumSize( new Dimension( Integer.MAX_VALUE, panelEnTete.getPreferredSize().height));

        panelAttribut = this.creerCompartiment();
        panelMethodes = this.creerCompartiment();
        lblNbRoues = this.creerAttribut( '+',
                                         "NB_ROUES",
                                         "int",
                                         true);
        lblMarque  = this.creerAttribut( '-',
                                         "marque",
                                         "String",
                                         false);
        lblAnnee   = this.creerAttribut( '-',
                                         "année",
                                         "int",
                                         false);
        lblModele  = this.creerAttribut( '-',
                                         "modèle",
                                         "String",
                                         false);

        panelBloc.setBorder( BorderFactory.createEmptyBorder(1, 1, 1, 1));
        panelBloc.setBackground(COULEUR_BLOC);
        panelBloc.setOpaque(false);
        panelBloc.setLayout(new BoxLayout(panelBloc, BoxLayout.Y_AXIS));

        panelBloc.add(panelEnTete);
        panelBloc.add(panelAttribut);
        panelBloc.add(panelMethodes);
        panelAttribut.add(lblNbRoues);
        panelAttribut.add(lblMarque);
        panelAttribut.add(lblAnnee);
        panelAttribut.add(lblModele);
        this.add(panelBloc);

        panelBloc.setBounds( MARGE,
                             MARGE,
                             panelBloc.getPreferredSize().width,
                             panelBloc.getPreferredSize().height );
    }

    private JLabel creerAttribut(char visibilite, String nom, String type, boolean estStatique )
    {
        String txt = visibilite + " " + nom + " : " + type;
        JLabel lbl = new JLabel( txt );

        if (estStatique)
        {
            HashMap<TextAttribute, Object> attributs = new HashMap<TextAttribute, Object>();
            attributs.put( TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
            lbl.setFont( lbl.getFont().deriveFont( attributs));
        }

        return lbl;
    }

    private JPanel creerEnTete(String stereotype, String nom, boolean estAbstraite)
    {
        JPanel panelEnTete = new JPanel()
        {
            protected void paintComponent(Graphics g)
            {
                StyleOutils.dessinerArrondi(g, this);
                super.paintComponent(g);
            }
        };
        panelEnTete.setLayout(new BoxLayout(panelEnTete, BoxLayout.Y_AXIS ));
        panelEnTete.setOpaque(false);
        panelEnTete.setBackground(COULEUR_ENTETE);
        panelEnTete.setBorder(BorderFactory.createEmptyBorder(4,PADDING,4,PADDING));
        if (stereotype != null)
        {
            JLabel lblStereotype = new JLabel("«"+stereotype+"»");
            lblStereotype.setAlignmentX(Component.CENTER_ALIGNMENT);
            panelEnTete.add(lblStereotype);
        }
        int style = Font.BOLD;
        if (estAbstraite)
        {
            style = Font.BOLD | Font.ITALIC;
        }
        JLabel lblNom = new JLabel(nom);
        lblNom.setFont(lblNom.getFont().deriveFont(style));
        lblNom.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelEnTete.add(lblNom);
        return panelEnTete;
    }

    private JPanel creerCompartiment()
    {
        JPanel panelCompartiment = new JPanel();
        panelCompartiment.setLayout(new GridLayout(0, 1));
        panelCompartiment.setOpaque(false);
        panelCompartiment.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelCompartiment.setBorder(BorderFactory.createCompoundBorder(
                                    BorderFactory.createMatteBorder(1, 0, 0, 0, COULEUR_TRAIT),
                                    BorderFactory.createEmptyBorder(4,PADDING,4,PADDING)));
        return panelCompartiment;
    }

    public void vider()
    {
        this.removeAll();
        this.revalidate();
        this.repaint();
    }
}
    /*public void vider()
    {
        this.lstBlocs.clear();
    }

    public void addClasse( String       nom,
                           String       stereotype,
                           boolean      estAbstraite,
                           List<String> lstConstantes,
                           List<String> lstAttributs,
                           List<String> lstConstructeurs,
                           List<String> lstMethodes )
    {
        this.lstBlocs.add( new Bloc( nom,
                                     stereotype,
                                     estAbstraite,
                                     lstConstantes,
                                     lstAttributs,
                                     lstConstructeurs,
                                     lstMethodes ) );
    }

}  

    /*private class Bloc
    {
        // Données reçues par le constructeur
        private String       nom;
        private String       stereotype;
        private boolean      estAbstraite;
        private List<String> lstConstantes;
        private List<String> lstAttributs;
        private List<String> lstConstructeurs;
        private List<String> lstMethodes;

        private int x;
        private int y;

        public Bloc( String       nom,              Mise en pause pour développent
                     String       stereotype,           et test valeur dur.
                     boolean      estAbstraite,
                     List<String> lstConstantes,
                     List<String> lstAttributs,
                     List<String> lstConstructeurs,
                     List<String> lstMethodes )
        {
            this.nom              = nom;
            this.stereotype       = stereotype;
            this.estAbstraite     = estAbstraite;
            this.lstConstantes    = lstConstantes;
            this.lstAttributs     = lstAttributs;
            this.lstConstructeurs = lstConstructeurs;
            this.lstMethodes      = lstMethodes;
        }
        */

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
