package src.ihm.composants;
 
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import src.ihm.StyleOutils;
 
public class ItemListeBtn extends JPanel implements ActionListener
{
    private static final Color  COULEUR_INACTIF         = new Color( 245, 245, 245 );
    private static final Color  COULEUR_ACTIF           = new Color( 238, 242, 255 );
    private static final Color  COULEUR_BORDURE_ACTIF   = new Color( 199, 209, 255 );
 
    private SectionDepliable    sectionParente;
    private JComponent          composantAssocie;

    private BoutonArrondiItem   btn;
    private Color               couleurBordure;
 
    private JLabel              lblIcone;
    private JLabel              lblPrefixe;
    private JLabel              lblNom;
    private JLabel              lblDroite;
    private LblIconFleche       lblIconFleche;

	private BtnSupprimer        btnSupprimer;
 
    private boolean             estActif;
 
    public ItemListeBtn(String texte)
    {
        this.estActif = false;
        this.couleurBordure = COULEUR_INACTIF;

        this.setLayout( new BorderLayout() );
        StyleOutils.setBackground( this, null );

        /*-------------------------*/
        // Creation des composants //
        /*-------------------------*/
        this.btn = new BoutonArrondiItem();
        this.btn.setLayout( new BorderLayout() );
        this.btn.setContentAreaFilled( false );
        this.btn.setBorderPainted( false );
        this.btn.setFocusPainted( false );
        this.btn.setOpaque( false );
        this.btn.setBackground( COULEUR_INACTIF );

        JPanel panelGauche = new JPanel( new BorderLayout( 8, 0 ) );
        panelGauche.setOpaque( false );
        panelGauche.setBorder( BorderFactory.createEmptyBorder( 0, 10, 0, 0 ) );

        JPanel panelPrefixe = new JPanel( new BorderLayout( 4, 0 ) );
        panelPrefixe.setOpaque( false );

        this.lblIcone = new JLabel();
        this.lblIcone.setOpaque( false );

        this.lblPrefixe = new JLabel( "" );
        this.lblPrefixe.setOpaque( false );

        this.lblNom = new JLabel( texte != null ? texte : "" );
        this.lblNom.setOpaque( false );

        this.lblDroite = new JLabel( "" );
        this.lblDroite.setOpaque( false );
        this.lblDroite.setBorder( BorderFactory.createEmptyBorder( 0, 0, 0, 10 ) );

        this.lblIconFleche = new LblIconFleche();
        this.lblIconFleche.setOpaque( false );
        this.lblIconFleche.setVisible( false );
 
        JPanel panelDroite = new JPanel( new BorderLayout() );
        panelDroite.setOpaque( false );

		this.btnSupprimer = new BtnSupprimer();
        this.btnSupprimer.setOpaque( false );
        this.btnSupprimer.setVisible( false );
 
        /*-------------------------------*/
        // Positionnement des composants //
        /*-------------------------------*/
        panelPrefixe.add( this.lblIcone, BorderLayout.WEST );
        panelPrefixe.add( this.lblPrefixe, BorderLayout.EAST );
 
        panelGauche.add( panelPrefixe, BorderLayout.WEST );
        panelGauche.add( this.lblNom, BorderLayout.CENTER );
 
        panelDroite.add( this.lblDroite, BorderLayout.WEST );
        panelDroite.add( this.lblIconFleche, BorderLayout.EAST );
 
        this.btn.add( panelGauche, BorderLayout.WEST );
        this.btn.add( panelDroite, BorderLayout.EAST );
 
        this.add( this.btn, BorderLayout.CENTER );
        this.add( this.btnSupprimer, BorderLayout.EAST );

        /*---------------------------*/
        // Activation des composants //
        /*---------------------------*/
        this.btn.addActionListener( this );
        this.btnSupprimer.addActionListener( this );
    }

    public void fixerHauteurLigne( int hauteur )
    {
        this.setMinimumSize( new Dimension( Integer.MAX_VALUE, hauteur ) );
        this.setMaximumSize( new Dimension( Integer.MAX_VALUE, hauteur ) );
        this.setPreferredSize( new Dimension( 0, hauteur ) );
    }
	
 
    public void setSectionParente( SectionDepliable sectionParente )
    {
        this.sectionParente = sectionParente;
    }


    public void setComposantAssocie( JComponent composantAssocie )
    {
        this.composantAssocie = composantAssocie;
    }
 
    public JComponent getComposantAssocie()
    {
        return this.composantAssocie;
    }
 
    public JButton getBtn()
    {
        return this.btn;
    }
 
    public void setTexte( String texte )
    {
        this.lblNom.setText( texte != null ? texte : "" );
    }
 
    public String getTexte()
    {
        return this.lblNom.getText();
    }

    public void setPrefixe( String prefixe )
    {
        this.lblPrefixe.setText( prefixe != null ? prefixe : "" );
    }
 
    public void setIcone( ImageIcon icone )
    {
        this.lblIcone.setIcon( icone );
    }
 
    public void setTexteDroite( String texte )
    {
        this.lblDroite.setText( texte != null ? texte : "" );
    }
 
    public void afficherFleche( boolean afficher )
    {
        this.lblIconFleche.setVisible( afficher );
    }

	public void afficherCroix( boolean supprimer )
	{
		this.btnSupprimer.setVisible( supprimer );
	}
 
    public boolean estActif()
    {
        return this.estActif;
    }

    public void setActif( boolean estActif )
    {
        this.estActif = estActif;
 
        if ( this.estActif )
        {
            this.btn.setBackground( COULEUR_ACTIF );
            this.setCouleurBordure( COULEUR_BORDURE_ACTIF );
            if ( this.lblIconFleche.isVisible() )
                this.lblIconFleche.setIconFlecheBas();
        }
        else
        {
            this.btn.setBackground( COULEUR_INACTIF );
            this.setCouleurBordure( COULEUR_INACTIF );
            if ( this.lblIconFleche.isVisible() )
                this.lblIconFleche.setIconFlecheGauche();
        }
 
        if ( this.sectionParente != null && this.composantAssocie != null )
            this.sectionParente.majVisibiliteComposantAssocie( this, this.composantAssocie, this.estActif );
    }

    public void setCouleurBordure( Color couleur )
    {
        this.couleurBordure = couleur;
        this.btn.repaint();
    }

    public void addActionListener( ActionListener listener )
    {
        this.btn.addActionListener( listener );
    }
 
    
    public void actionPerformed( ActionEvent e )
    {
        if ( e.getSource() == this.btn )
        {
            boolean nouvelEtat = !this.estActif;
 
            if ( this.sectionParente != null )
                this.sectionParente.activerItem( this, nouvelEtat );
            else
                this.setActif( nouvelEtat );
        } 
		else if ( e.getSource() == this.btnSupprimer )
		{
			this.sectionParente.supprimerItem( this );
            this.remove(sectionParente);
		}
    }

    
    protected void paintComponent( Graphics g )
    {
        StyleOutils.dessinerArrondi( g, this );
        super.paintComponent( g );
    }
 
    private class BoutonArrondiItem extends JButton
    {
        
        protected void paintComponent( Graphics g )
        {
            StyleOutils.dessinerArrondi( g, this );
            super.paintComponent( g );

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setColor( ItemListeBtn.this.couleurBordure );
            g2.setStroke( new BasicStroke( 1 ) );
            g2.drawRoundRect( 0, 0, this.getWidth() - 1, this.getHeight() - 1, 15, 15 );

            g2.dispose();
        }
    }
}