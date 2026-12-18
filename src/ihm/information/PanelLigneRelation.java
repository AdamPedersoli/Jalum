package src.ihm.information;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Line2D;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.ListCellRenderer;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicComboBoxUI;

import src.ihm.StyleOutils;
import src.ihm.composants.BtnSupprimer;
import src.ihm.configuration.choix.PanelChoix;
import src.ihm.configuration.choix.PanelChoixClasse;

public class PanelLigneRelation extends JPanel implements ActionListener
{
	private static final Color			COULEUR_FOND	= new Color( 245, 245, 245 );
	private static final Color			COULEUR_TRAIT	= new Color( 90, 90, 90 );

	private PanelConfigurationRelation	panelParent;
	private JComboBox<PanelChoix>		cmbSource;
	private JComboBox<PanelChoix>		cmbCible;
	private BoutonSens					btnSens;
	private BtnSupprimer				btnSupprimer;
	private boolean						enChargement;
	private char						sens;

	private JTextField					txtMultSourceMin;
	private JTextField					txtMultSourceMax;
	private JTextField					txtMultCibleMin;
	private JTextField					txtMultCibleMax;

	public PanelLigneRelation(PanelConfigurationRelation panelParent, List<String> nomsClasses, String source, String cible, String multiplicite,
		boolean afficherMultiplicites)
	{
		this( panelParent, nomsClasses, source, cible, multiplicite, null, '>', afficherMultiplicites );
	}


	public PanelLigneRelation(PanelConfigurationRelation panelParent, List<String> nomsClasses, String source, String cible, String multCible,
		String multSource, char sens, boolean afficherMultiplicites)
	{
		this.panelParent = panelParent;
		this.enChargement = true;
		this.sens = normaliserSens( sens );

		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setOpaque( false );
		this.setBackground( COULEUR_FOND );
		this.setBorder( BorderFactory.createEmptyBorder( 6, 6, 6, 6 ) );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		JPanel panelRelations = new JPanel();
		panelRelations.setLayout( new BoxLayout( panelRelations, BoxLayout.X_AXIS ) );
		panelRelations.setOpaque( false );
		panelRelations.setAlignmentX( Component.LEFT_ALIGNMENT );

		this.cmbSource = this.creerComboClasses( nomsClasses, source );
		this.cmbCible = this.creerComboClasses( nomsClasses, cible );
		this.btnSupprimer = new BtnSupprimer();
		StyleOutils.setBackground( this.btnSupprimer, COULEUR_FOND );

		Dimension dimBtn = this.btnSupprimer.getPreferredSize();
		this.btnSupprimer.setMinimumSize( dimBtn );
		this.btnSupprimer.setMaximumSize( dimBtn );

		this.cmbSource.setAlignmentY( Component.CENTER_ALIGNMENT );
		this.cmbCible.setAlignmentY( Component.CENTER_ALIGNMENT );
		this.btnSupprimer.setAlignmentY( Component.CENTER_ALIGNMENT );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		panelRelations.add( this.cmbSource );

		if ( afficherMultiplicites )
		{
			this.btnSens = new BoutonSens( this.sens );
			panelRelations.add( this.btnSens );
		}
		else
		{
			panelRelations.add( Box.createHorizontalStrut( 20 ) );
		}

		panelRelations.add( this.cmbCible );
		panelRelations.add( Box.createHorizontalStrut( 6 ) );
		panelRelations.add( this.btnSupprimer );

		this.add( panelRelations );

		if ( afficherMultiplicites )
		{
			this.txtMultSourceMin = this.creerChampMultiplicite();
			this.txtMultSourceMax = this.creerChampMultiplicite();
			this.txtMultCibleMin = this.creerChampMultiplicite();
			this.txtMultCibleMax = this.creerChampMultiplicite();

			this.remplirMultiplicite( multSource, this.txtMultSourceMin, this.txtMultSourceMax );
			this.remplirMultiplicite( multCible, this.txtMultCibleMin, this.txtMultCibleMax );

			JPanel panelMultiplicites = new JPanel();
			panelMultiplicites.setLayout( new BoxLayout( panelMultiplicites, BoxLayout.X_AXIS ) );
			panelMultiplicites.setOpaque( false );
			panelMultiplicites.setAlignmentX( Component.LEFT_ALIGNMENT );

			panelMultiplicites.add( this.creerPanelMultiplicite( this.txtMultSourceMin, this.txtMultSourceMax ) );
			panelMultiplicites.add( Box.createHorizontalStrut( 30 ) );
			panelMultiplicites.add( this.creerPanelMultiplicite( this.txtMultCibleMin, this.txtMultCibleMax ) );
			panelMultiplicites.add( Box.createHorizontalStrut( 6 + dimBtn.width ) );

			this.add( Box.createVerticalStrut( 6 ) );
			this.add( panelMultiplicites );

			this.txtMultSourceMin.addActionListener( this );
			this.txtMultSourceMax.addActionListener( this );
			this.txtMultCibleMin.addActionListener( this );
			this.txtMultCibleMax.addActionListener( this );
			this.btnSens.addActionListener( this );
		}

		/*---------------------------*/
		// Activation des composants //
		/*---------------------------*/
		this.cmbSource.addActionListener( this );
		this.cmbCible.addActionListener( this );
		this.btnSupprimer.addActionListener( this );

		this.enChargement = false;
	}


	private static char normaliserSens( char sens )
	{
		return (sens == '<' || sens == '-' || sens == '>') ? sens : '>';
	}


	private JTextField creerChampMultiplicite()
	{
		JTextField txt = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( txt );
		txt.setBorder( BorderFactory.createEmptyBorder( 2, 4, 2, 4 ) );
		txt.setMinimumSize( new Dimension( 20, 28 ) );
		txt.setPreferredSize( new Dimension( 32, 28 ) );
		txt.setMaximumSize( new Dimension( Short.MAX_VALUE, 28 ) );
		txt.setHorizontalAlignment( JTextField.CENTER );
		txt.setAlignmentY( Component.CENTER_ALIGNMENT );

		return txt;
	}


	private JPanel creerPanelMultiplicite( JTextField txtMin, JTextField txtMax )
	{
		JPanel panel = new JPanel();
		panel.setLayout( new BoxLayout( panel, BoxLayout.X_AXIS ) );
		panel.setOpaque( false );
		panel.setMinimumSize( new Dimension( 55, 28 ) );
		panel.setPreferredSize( new Dimension( 80, 28 ) );
		panel.setMaximumSize( new Dimension( Short.MAX_VALUE, 28 ) );

		JLabel lblPoint = new JLabel( ".." );
		lblPoint.setBorder( BorderFactory.createEmptyBorder( 0, 2, 0, 2 ) );
		lblPoint.setAlignmentY( Component.CENTER_ALIGNMENT );

		panel.add( txtMin );
		panel.add( lblPoint );
		panel.add( txtMax );

		return panel;
	}


	private void remplirMultiplicite( String multiplicite, JTextField txtMin, JTextField txtMax )
	{
		if ( multiplicite == null || multiplicite.isBlank() )
			return;

		String propre = multiplicite.replace( "[", "" ).replace( "]", "" ).trim();
		if ( propre.isEmpty() )
			return;

		if ( propre.contains( ".." ) )
		{
			String[] parts = propre.split( "\\.\\.", -1 );
			txtMin.setText( parts[0].trim() );
			if ( parts.length >= 2 )
				txtMax.setText( parts[1].trim() );
		}
		else
		{
			txtMin.setText( propre );
		}
	}


	private JComboBox<PanelChoix> creerComboClasses( List<String> nomsClasses, String selection )
	{
		JComboBox<PanelChoix> combo = StyleOutils.getCombo();
		ListCellRenderer<? super PanelChoix> renduBase = StyleOutils.getLstCellRend();

		Border border = combo.getBorder();
		Color bg = combo.getBackground();
		Color fg = combo.getForeground();
		Font font = combo.getFont();
		boolean opaque = combo.isOpaque();

		combo.setUI( new ComboCentreUI() );

		combo.setBorder( border );
		combo.setBackground( bg );
		combo.setForeground( fg );
		combo.setFont( font );
		combo.setOpaque( opaque );

		combo.setRenderer( new RendCelluleCentre( renduBase ) );
		combo.setMinimumSize( new Dimension( 55, 32 ) );
		combo.setPreferredSize( new Dimension( 80, 32 ) );
		combo.setMaximumSize( new Dimension( Short.MAX_VALUE, 32 ) );

		this.remplirCombo( combo, nomsClasses, selection );
		return combo;
	}


	private void remplirCombo( JComboBox<PanelChoix> combo, List<String> nomsClasses, String selection )
	{
		combo.removeAllItems();
		if ( nomsClasses == null )
			return;

		for ( String nom : nomsClasses )
		{
			PanelChoixClasse item = new PanelChoixClasse( nom );
			combo.addItem( item );
			if ( nom != null && nom.equals( selection ) )
				combo.setSelectedItem( item );
		}
	}


	public void majNomsClasses( List<String> nomsClasses )
	{
		this.enChargement = true;

		String sourceActuelle = this.getSource();
		String cibleActuelle = this.getCible();

		this.remplirCombo( this.cmbSource, nomsClasses, sourceActuelle );
		this.remplirCombo( this.cmbCible, nomsClasses, cibleActuelle );

		this.enChargement = false;
	}


	public String getSource()
	{
		Object item = this.cmbSource.getSelectedItem();
		return item != null ? item.toString() : null;
	}


	public String getCible()
	{
		Object item = this.cmbCible.getSelectedItem();
		return item != null ? item.toString() : null;
	}


	public char getSens()
	{
		return this.sens;
	}


	public void setSens( char sens )
	{
		this.sens = normaliserSens( sens );
		if ( this.btnSens != null )
			this.btnSens.setSens( this.sens );
	}


	private String getMultiplicite( JTextField txtMin, JTextField txtMax )
	{
		if ( txtMin == null || txtMax == null )
			return null;

		String min = txtMin.getText().trim();
		String max = txtMax.getText().trim();

		if ( min.isEmpty() && max.isEmpty() )
			return null;
		if ( max.isEmpty() )
			return min;
		if ( min.isEmpty() )
			return max;

		return min + ".." + max;
	}


	public String getMultipliciteSource()
	{
		return this.getMultiplicite( this.txtMultSourceMin, this.txtMultSourceMax );
	}


	public String getMultipliciteCible()
	{
		return this.getMultiplicite( this.txtMultCibleMin, this.txtMultCibleMax );
	}


	public void setMultipliciteSource( String multiplicite )
	{
		if ( this.txtMultSourceMin == null || this.txtMultSourceMax == null )
			return;

		this.txtMultSourceMin.setText( "" );
		this.txtMultSourceMax.setText( "" );
		this.remplirMultiplicite( multiplicite, this.txtMultSourceMin, this.txtMultSourceMax );
	}


	@Override
	protected void paintComponent( Graphics g )
	{
		StyleOutils.dessinerArrondi( g, this );
		super.paintComponent( g );

		if ( this.btnSens != null )
			return;

		Point ptSource = SwingUtilities.convertPoint( this.cmbSource, this.cmbSource.getWidth(), this.cmbSource.getHeight() / 2, this );
		Point ptCible = SwingUtilities.convertPoint( this.cmbCible, 0, this.cmbCible.getHeight() / 2, this );

		int xDebut = ptSource.x + 3;
		int xFin = ptCible.x - 3;
		int yMilieu = ptSource.y;

		if ( this.cmbSource.getWidth() > 0 && this.cmbCible.getWidth() > 0 && xFin > xDebut )
		{
			Graphics2D g2 = (Graphics2D) g.create();
			g2.setColor( COULEUR_TRAIT );
			g2.setStroke( new BasicStroke( 2 ) );
			g2.drawLine( xDebut, yMilieu, xFin, yMilieu );
			g2.dispose();
		}
	}


	@Override
	public void actionPerformed( ActionEvent e )
	{
		if ( this.enChargement )
			return;

		if ( e.getSource() == this.btnSupprimer )
		{
			if ( this.panelParent != null )
				this.panelParent.supprimerLigneRelation( this );
		}
		else if ( this.btnSens != null && e.getSource() == this.btnSens )
		{
			if ( this.sens == '>' )
				this.sens = '<';
			else if ( this.sens == '<' )
				this.sens = '-';
			else
				this.sens = '>';

			this.btnSens.setSens( this.sens );
			if ( this.panelParent != null )
				this.panelParent.notifierModification( this );
		}
		else
		{
			if ( this.panelParent != null && (e.getSource() == this.cmbSource || e.getSource() == this.cmbCible || e.getSource() == this.txtMultSourceMin
				|| e.getSource() == this.txtMultSourceMax || e.getSource() == this.txtMultCibleMin || e.getSource() == this.txtMultCibleMax) )
			{
				this.panelParent.notifierModification( this );
			}
		}
	}


	private static class ComboCentreUI extends BasicComboBoxUI
	{
		@Override
		protected JButton createArrowButton()
		{
			return null;
		}


		@Override
		protected LayoutManager createLayoutManager()
		{
			return new LayoutComboCentre();
		}


		@Override
		protected Rectangle rectangleForCurrentValue()
		{
			return new Rectangle( 0, 0, this.comboBox.getWidth(), this.comboBox.getHeight() );
		}


		@Override
		public void paintCurrentValueBackground( Graphics g, Rectangle bounds, boolean hasFocus )
		{
		}


		@Override
		public void paintCurrentValue( Graphics g, Rectangle bounds, boolean hasFocus )
		{
			super.paintCurrentValue( g, bounds, false );
		}
	}


	private static class LayoutComboCentre implements LayoutManager
	{
		@Override
		public void addLayoutComponent( String name, Component comp )
		{
		}


		@Override
		public void removeLayoutComponent( Component comp )
		{
		}


		@Override
		public Dimension preferredLayoutSize( Container parent )
		{
			return new Dimension( 80, 32 );
		}


		@Override
		public Dimension minimumLayoutSize( Container parent )
		{
			return new Dimension( 55, 32 );
		}


		@Override
		public void layoutContainer( Container parent )
		{
		}
	}


	private static class RendCelluleCentre implements ListCellRenderer<PanelChoix>
	{
		private final ListCellRenderer<? super PanelChoix>	renduBase;
		private final JLabel								labelCentre;

		public RendCelluleCentre(ListCellRenderer<? super PanelChoix> renduBase)
		{
			this.renduBase = renduBase;
			this.labelCentre = new JLabel();
			this.labelCentre.setHorizontalAlignment( SwingConstants.CENTER );
			this.labelCentre.setVerticalAlignment( SwingConstants.CENTER );
			this.labelCentre.setBorder( BorderFactory.createEmptyBorder( 0, 2, 0, 2 ) );
		}


		private static JLabel trouverPremierLabel( Component comp )
		{
			if ( comp instanceof JLabel )
				return (JLabel) comp;

			if ( comp instanceof Container )
			{
				for ( Component enfant : ((Container) comp).getComponents() )
				{
					JLabel lbl = trouverPremierLabel( enfant );
					if ( lbl != null )
						return lbl;
				}
			}

			return null;
		}


		@Override
		public Component getListCellRendererComponent( JList<? extends PanelChoix> list, PanelChoix value, int index, boolean isSelected, boolean cellHasFocus )
		{
			Component comp = this.renduBase.getListCellRendererComponent( list, value, index, isSelected, cellHasFocus );
			JLabel lblSource = trouverPremierLabel( comp );

			if ( lblSource != null )
			{
				String texte = lblSource.getText();
				this.labelCentre.setText( (texte != null && !texte.isEmpty()) ? texte : (value != null ? value.toString() : "") );
				this.labelCentre.setFont( lblSource.getFont() );
				this.labelCentre.setForeground( lblSource.getForeground() );
				this.labelCentre.setIcon( lblSource.getIcon() );
				this.labelCentre.setBackground( lblSource.isOpaque() ? lblSource.getBackground() : comp.getBackground() );
			}
			else
			{
				this.labelCentre.setText( value != null ? value.toString() : "" );
				this.labelCentre.setFont( comp.getFont() );
				this.labelCentre.setForeground( comp.getForeground() );
				this.labelCentre.setIcon( null );
				this.labelCentre.setBackground( comp.getBackground() );
			}

			this.labelCentre.setOpaque( index != -1 );
			return this.labelCentre;
		}
	}


	private static class BoutonSens extends JButton
	{
		private char sens;

		public BoutonSens(char sens)
		{
			this.sens = sens;

			Dimension dim = new Dimension( 30, 32 );
			this.setMinimumSize( dim );
			this.setPreferredSize( dim );
			this.setMaximumSize( dim );
			this.setAlignmentY( Component.CENTER_ALIGNMENT );
			this.setBorder( BorderFactory.createEmptyBorder() );
			this.setMargin( new Insets( 0, 0, 0, 0 ) );
			this.setBorderPainted( false );
			this.setContentAreaFilled( false );
			this.setFocusPainted( false );
			this.setOpaque( false );
			this.setCursor( Cursor.getPredefinedCursor( Cursor.HAND_CURSOR ) );
			this.setToolTipText( "Cliquer pour changer le sens (→, ←, —)" );
		}


		public void setSens( char sens )
		{
			this.sens = sens;
			this.repaint();
		}


		@Override
		protected void paintComponent( Graphics g )
		{
			Graphics2D g2 = (Graphics2D) g.create();
			g2.setRenderingHint( RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON );
			g2.setColor( COULEUR_TRAIT );
			g2.setStroke( new BasicStroke( 2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND ) );

			double cy = this.getHeight() / 2.0;
			double x1 = this.getWidth() / 2.0 - 8.0;
			double x2 = this.getWidth() / 2.0 + 8.0;

			g2.draw( new Line2D.Double( x1, cy, x2, cy ) );

			if ( this.sens == '>' )
			{
				g2.draw( new Line2D.Double( x2, cy, x2 - 4.5, cy - 4.0 ) );
				g2.draw( new Line2D.Double( x2, cy, x2 - 4.5, cy + 4.0 ) );
			}
			else if ( this.sens == '<' )
			{
				g2.draw( new Line2D.Double( x1, cy, x1 + 4.5, cy - 4.0 ) );
				g2.draw( new Line2D.Double( x1, cy, x1 + 4.5, cy + 4.0 ) );
			}

			g2.dispose();
		}
	}
}
