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
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

import src.Controleur;

public class PanelVision extends JPanel
{
    private static final int   PADDING     = 8;
    private static final int   MARGE       = 30;
    private static final int   LARGEUR_MIN = 120;
    private static final int   HAUTEUR_MIN = 60;

    private static final double ZOOM_MIN  = 0.25;   // 25 %
    private static final double ZOOM_MAX  = 2.0;    // 200 %
    private static final double ZOOM_PAS  = 0.1;    // 10 % par cran de molette

    private static final Color COULEUR_BLOC   = new Color(255, 255, 255);
    private static final Color COULEUR_ENTETE = new Color(242, 242, 238);
    private static final Color COULEUR_TRAIT  = new Color( 60,  60,  60);
    private static final Color COULEUR_TXT    = new Color( 30,  30,  30);

    private static final Font  POLICE = new Font( "SansSerif", Font.PLAIN, 13 );

    private Frame frame;
    private List<Bloc> lstBlocs;
    private Bloc       blocDeplace;
    private Bloc       blocSelectionne;
    private double     zoom;
    private int        derniereX;
    private int        derniereY;
    private int        decalageX;
    private int        decalageY;

    public PanelVision(Frame frame)
    {
        this.frame     = frame;
        this.lstBlocs = new ArrayList<Bloc>();
        this.zoom     = 1.0;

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

        GSouris gSouris = new GSouris();
        panelBloc.addMouseListener( gSouris );
        panelBloc.addMouseMotionListener( gSouris );
        panelBloc.addMouseWheelListener( gSouris );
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
        this.lstBlocs.clear();
        this.blocDeplace     = null;
        this.blocSelectionne = null;
        this.removeAll();
        this.revalidate();
        this.repaint();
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

    public double getZoom()
    {
        return this.zoom;
    }

    public void paint( Graphics g )
    {
        Graphics2D g2 = (Graphics2D) g;

        g2.setColor( this.getBackground() );
        g2.fillRect( 0, 0, this.getWidth(), this.getHeight() );
        g2.scale( this.zoom, this.zoom );

        super.paint( g2 );
    }

    private int getZoomX( MouseEvent e )
    {
        return (int) ( e.getX() / this.zoom );
    }

    private int getZoomY( MouseEvent e )
    {
        return (int) ( e.getY() / this.zoom );
    }

    private void majTaille()
    {
        int maxX = 0;
        int maxY = 0;

        for ( Bloc b : this.lstBlocs )
        {
            maxX = Math.max( maxX, b.getX() + b.getLargeur() );
            maxY = Math.max( maxY, b.getY() + b.getHauteur() );
        }

        this.setPreferredSize( new Dimension( (int) ( ( maxX + MARGE ) * this.zoom ),
                                            (int) ( ( maxY + MARGE ) * this.zoom ) ) );
        this.revalidate();
        this.repaint();
    }

    private Bloc blocEn( int x, int y )
    {
        for ( int i = this.lstBlocs.size() - 1; i >= 0; i-- )
            if ( this.lstBlocs.get( i ).contient( x, y ) )
                return this.lstBlocs.get( i );
        return null;
    }

    private class GSouris extends MouseAdapter
    {
        public void mousePressed( MouseEvent e )
        {
            derniereX = e.getX();
            derniereY = e.getY();

            int x = getZoomX( e );
            int y = getZoomY( e );

            blocDeplace = blocEn( x, y );

            if ( blocDeplace != null )
            {
                decalageX = x - blocDeplace.getX();
                decalageY = y - blocDeplace.getY();
            }
        }

        public void mouseReleased( MouseEvent e )
        {
            blocDeplace = null;
        }

        public void mouseDragged( MouseEvent e )
        {
            if ( blocDeplace != null )
            {
                blocDeplace.setPosition( getZoomX( e ) - decalageX,
                                         getZoomY( e ) - decalageY );
                majTaille();
            }
        }

        public void mouseClicked( MouseEvent e )
        {
            blocSelectionne = blocEn( getZoomX( e ), getZoomY( e ) );
          // frame.setPanelConfig( blocSelectionne );
            repaint();
        }
        
        public void mouseWheelMoved( MouseWheelEvent e )
        {
            int crans = e.getWheelRotation();   

            double nouveau = zoom - crans * ZOOM_PAS;
            nouveau = Math.max( ZOOM_MIN, Math.min( ZOOM_MAX, nouveau ) );
            nouveau = Math.round( nouveau * 100 ) / 100.0;  

            if ( nouveau != zoom )
            {
                zoom = nouveau;
                majTaille();
            }
        }
    }

    private class Bloc
    {
        // Données reçues par le constructeur
        private String       nom;
        private String       stereotype;
        private boolean      estAbstraite;
        private List<String> lstConstantes;
        private List<String> lstAttributs;
        private List<String> lstConstructeurs;
        private List<String> lstMethodes;
        private JPanel panel;
        private int x;
        private int y;
        private int largeur;
        private int hauteur;

        public Bloc( JPanel panel )
        {
            this.panel   = panel;
            this.largeur = this.panel.getPreferredSize().width;
            this.hauteur = this.panel.getPreferredSize().height;
        }
 
        public Bloc( String       nom,             
                     String       stereotype,         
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

            this.panel = new JPanel();
            this.panel.setBorder( BorderFactory.createLineBorder( COULEUR_TRAIT ) );
            this.panel.setBackground( COULEUR_BLOC );
            this.panel.setLayout( new BoxLayout( this.panel, BoxLayout.Y_AXIS ) );

            this.panel.add( new JLabel( nom ) );

            if ( lstConstantes != null )
                for ( String s : lstConstantes )    this.panel.add( new JLabel( s ) );
            if ( lstAttributs != null )
                for ( String s : lstAttributs )     this.panel.add( new JLabel( s ) );
            if ( lstConstructeurs != null )
                for ( String s : lstConstructeurs ) this.panel.add( new JLabel( s ) );
            if ( lstMethodes != null )
                for ( String s : lstMethodes )      this.panel.add( new JLabel( s ) );

            PanelVision.this.add( this.panel );

            this.largeur = this.panel.getPreferredSize().width;
            this.hauteur = this.panel.getPreferredSize().height;
        }
        public int getX() { return this.x; }
        public int getY() { return this.y; }
        public int getLargeur() { return this.largeur; }
        public int getHauteur() { return this.hauteur; }
 
        public void setPosition( int x, int y )
        {
            this.x = Math.max( 0, x );
            this.y = Math.max( 0, y );
            this.panel.setBounds( this.x, this.y, this.largeur, this.hauteur );
        }
 
        public boolean contient( int px, int py )
        {
            return px >= this.x && px <= this.x + this.largeur
                && py >= this.y && py <= this.y + this.hauteur;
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
     *   (penser a faire g2.scale( zoom, zoom ) et a mettre un contour different pour blocSelectionne)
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
     * - Zone de consultation (E3) :
     *     - deplacement de la vue par glisser-deplacer sur le fond (derniereX, derniereY)
     *     - ajustement de la vue a la fenetre
     *
     * - Classes imbriquees : non affichees
     *
     * - Gestion d'erreurs (E4) : afficher un message si le fichier XML est invalide
     *
     * - Export image / PDF de la vue (I3)
     */
