package src.ihm.information.membre.btnMembre;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.Image;

import src.ihm.Relation;
import src.ihm.StyleOutils;
import src.ihm.information.PanelArborescence;
import src.ihm.information.membre.PanelMembres;

public class BtnMembre extends JPanel implements ActionListener
{
	protected JLabel		lblNom;
	protected JLabel		lblIcon;
	protected JLabel		lblOccurence;

	private PanelMembres	panelMembres;

	private JButton			btn;
	private Color			couleurBordure;

	private boolean			estActif;

	private Relation		relation;

	public BtnMembre()
	{
		this.estActif = false;
		this.couleurBordure = new Color( 245, 245, 245 );

		this.setLayout( new GridLayout( 0, 1 ) );
		this.setBackground( Color.WHITE );

		this.btn = new JButton()
		{
			protected void paintComponent( Graphics g )
			{
				StyleOutils.dessinerArrondi( g, this );
				super.paintComponent( g );

				Graphics2D g2 = (Graphics2D) g.create();

				g2.setColor( couleurBordure );
				g2.setStroke( new BasicStroke( 1 ) );

				g2.drawRoundRect( 0, 0, getWidth() - 1, getHeight() - 1, 15, 15 );

				g2.dispose();
			}
		};

		JPanel panelText;

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.btn.setLayout( new BorderLayout() );

		this.btn.setContentAreaFilled( false );
		this.btn.setBorderPainted( false );
		this.btn.setFocusPainted( false );
		this.btn.setOpaque( false );

		this.btn.setBackground( new Color( 245, 245, 245 ) );

		this.setMinimumSize( new Dimension( Integer.MAX_VALUE, 50 ) );
		this.setMaximumSize( new Dimension( Integer.MAX_VALUE, 50 ) );

		panelText = new JPanel( new BorderLayout( 8, 0 ) );
		panelText.setOpaque( false );
		panelText.setBorder( BorderFactory.createEmptyBorder( 0, 10, 0, 0 ) );

		this.lblIcon = new JLabel();
		this.lblIcon.setOpaque( false );

		this.lblNom = new JLabel( "" );
		this.lblNom.setOpaque( false );

		if ( this instanceof BtnRelation )
		{
			this.lblOccurence = new JLabel( "" );
			this.lblOccurence.setOpaque( false );
		}


		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		panelText.add( this.lblIcon, BorderLayout.WEST );
		panelText.add( this.lblNom, BorderLayout.CENTER );

		this.btn.add( panelText, BorderLayout.WEST );

		if ( this instanceof BtnRelation )
		{
			this.btn.add( this.lblOccurence, BorderLayout.EAST );
		}

		this.add( this.btn );

		/*---------------------------*/
		// Activation des composants //
		/*---------------------------*/
		this.btn.addActionListener( this );
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.btn )
		{
			this.estActif = !estActif;
			this.panelMembres.setActivBtn( this.btn );

			if ( this instanceof BtnRelation )
			{
				this.relation = this.getRelation();
			}
		}

	}


	public void btnActif( boolean estActif )
	{
		if ( estActif )
		{
			this.btn.setBackground( new Color( 238, 242, 255 ) );
			this.setCouleurBordure( new Color( 199, 209, 255 ) );
		}
		else
		{
			this.btn.setBackground( new Color( 245, 245, 245 ) );
			this.setCouleurBordure( new Color( 245, 245, 245 ) );
			this.estActif = estActif;
		}
	}


	protected void paintComponent( Graphics g )
	{
		StyleOutils.dessinerArrondi( g, this );
		super.paintComponent( g );
	}


	public JButton getBtn()
	{
		return this.btn;
	}


	public boolean getActif()
	{
		return this.estActif;
	}


	public void setCouleurBordure( Color couleur )
	{
		this.couleurBordure = couleur;
		this.btn.repaint();
	}


	public void setPanelMembres( PanelMembres panelMembres )
	{
		this.panelMembres = panelMembres;
	}


	public Relation getRelation()
	{
		return this.relation;
	}
}
