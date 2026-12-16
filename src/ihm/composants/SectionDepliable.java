package src.ihm.composants;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import src.ihm.StyleOutils;

public class SectionDepliable extends JPanel implements ActionListener
{
	private String				titreSingulier;
	private String				titrePluriel;

	private JButton				btnEntete;
	private LblIconFleche		lblIconFleche;
	private JLabel				lblTitre;
	private JLabel				lblCompteur;

	private JPanel				panelContenu;
	private Component			glueContenu;
	private JScrollPane			spContenu;
	private JButton				btnAjouter;

	private List<ItemListeBtn>	lstItems;
	private List<JComponent>	lstComposants;

	private boolean				estDepliee;
	private boolean				selectionExclusive;
	private int					hauteurRepliee;
	private int					hauteurMinDepliee;
	private int					hauteurMaxDepliee;

	private ActionListener		actionAjouter;
	private ActionListener		actionOuverture;

	public SectionDepliable(String titreSingulier, String titrePluriel, String texteBoutonAjouter)
	{
		this.titreSingulier = titreSingulier;
		this.titrePluriel = titrePluriel;
		this.lstItems = new ArrayList<ItemListeBtn>();
		this.lstComposants = new ArrayList<JComponent>();
		this.estDepliee = false;
		this.selectionExclusive = true;
		this.hauteurRepliee = 90;
		this.hauteurMinDepliee = 150;
		this.hauteurMaxDepliee = 150;

		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.btnEntete = new JButton();
		StyleOutils.setBackground( this.btnEntete, null );
		StyleOutils.removeStyleBtn( this.btnEntete );
		this.btnEntete.setLayout( new FlowLayout( FlowLayout.LEFT ) );
		this.btnEntete.setMaximumSize( new Dimension( Integer.MAX_VALUE, 35 ) );
		this.btnEntete.setAlignmentX( Component.LEFT_ALIGNMENT );

		this.lblIconFleche = new LblIconFleche();

		this.lblTitre = new JLabel( titreSingulier != null ? titreSingulier : "" );
		StyleOutils.addStyleTxtBold( this.lblTitre );

		this.lblCompteur = new JLabel( "" );
		StyleOutils.addStyleTxtGray( this.lblCompteur );

		this.btnEntete.add( this.lblIconFleche );
		this.btnEntete.add( this.lblTitre );
		this.btnEntete.add( this.lblCompteur );

		this.panelContenu = new JPanel();
		StyleOutils.setBackground( this.panelContenu, null );
		this.panelContenu.setLayout( new BoxLayout( this.panelContenu, BoxLayout.Y_AXIS ) );

		this.glueContenu = Box.createVerticalGlue();
		this.panelContenu.add( this.glueContenu );

		this.spContenu = new JScrollPane( this.panelContenu );
		StyleOutils.addStyleScrollPane( this.spContenu );
		this.spContenu.setHorizontalScrollBarPolicy( JScrollPane.HORIZONTAL_SCROLLBAR_NEVER );
		this.spContenu.setAlignmentX( Component.LEFT_ALIGNMENT );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.btnEntete );
		this.add( this.spContenu );

		if ( texteBoutonAjouter != null )
		{
			this.btnAjouter = new JButton( texteBoutonAjouter );
			StyleOutils.addStyleBtnAdd( this.btnAjouter );
			this.btnAjouter.setAlignmentX( Component.LEFT_ALIGNMENT );
			this.add( this.btnAjouter );
			this.btnAjouter.addActionListener( this );
		}

		/*---------------------------*/
		// Activation des composants //
		/*---------------------------*/
		this.btnEntete.addActionListener( this );

		this.setDepliee( false );
	}


	public boolean estDepliee()
	{
		return this.estDepliee;
	}


	public void setEnteteVisible( boolean visible )
	{
		this.btnEntete.setVisible( visible );
	}


	public void setTitre( String titre )
	{
		this.titreSingulier = titre;
		this.lblTitre.setText( titre != null ? titre : "" );
	}


	public void setHauteurs( int hauteurRepliee, int hauteurMinDepliee, int hauteurMaxDepliee )
	{
		this.hauteurRepliee = hauteurRepliee;
		this.hauteurMinDepliee = hauteurMinDepliee;
		this.hauteurMaxDepliee = hauteurMaxDepliee;
		this.appliquerHauteur();
	}


	public void setActionAjouter( ActionListener listener )
	{
		this.actionAjouter = listener;
	}


	public void setActionOuverture( ActionListener listener )
	{
		this.actionOuverture = listener;
	}


	public void ajouterItem( ItemListeBtn item )
	{
		this.lstItems.add( item );
		this.lstComposants.add( item );

		item.setSectionParente( this );
		item.setBorder( BorderFactory.createEmptyBorder( 2, 0, 2, 0 ) );

		int indexInsertion = Math.max( 0, this.panelContenu.getComponentCount() - 1 );
		this.panelContenu.add( item, indexInsertion );
		this.majCompteur();

		this.revalidate();
		this.repaint();
	}


	public void ajouterComposant( JComponent composant )
	{
		this.lstComposants.add( composant );
		composant.setBorder( BorderFactory.createEmptyBorder( 2, 0, 2, 0 ) );

		int indexInsertion = Math.max( 0, this.panelContenu.getComponentCount() - 1 );
		this.panelContenu.add( composant, indexInsertion );
		this.majCompteur();

		this.revalidate();
		this.repaint();
	}


	public void supprimerComposant( JComponent composant )
	{
		this.lstComposants.remove( composant );
		this.panelContenu.remove( composant );
		this.majCompteur();

		this.panelContenu.revalidate();
		this.panelContenu.repaint();
		this.revalidate();
		this.repaint();
	}


	public void supprimerItem( ItemListeBtn item )
	{
		if ( item.getComposantAssocie() != null && item.getComposantAssocie().getParent() == this.panelContenu )
			this.panelContenu.remove( item.getComposantAssocie() );

		this.lstItems.remove( item );
		this.lstComposants.remove( item );
		this.panelContenu.remove( item );
		this.majCompteur();

		this.panelContenu.revalidate();
		this.panelContenu.repaint();
		this.revalidate();
		this.repaint();
	}


	public void vider()
	{
		this.lstItems.clear();
		this.lstComposants.clear();
		this.panelContenu.removeAll();
		this.panelContenu.add( this.glueContenu );
		this.majCompteur();

		this.revalidate();
		this.repaint();
	}


	public int getNbItems()
	{
		return this.lstItems.size();
	}


	public ItemListeBtn getItem( int indice )
	{
		if ( indice < 0 || indice >= this.lstItems.size() )
			return null;

		return this.lstItems.get( indice );
	}


	public int getIndexItem( ItemListeBtn item )
	{
		return this.lstItems.indexOf( item );
	}


	public int getIndexComposant( JComponent composant )
	{
		return this.lstComposants.indexOf( composant );
	}


	public ItemListeBtn getItemActif()
	{
		for ( ItemListeBtn item : this.lstItems )
			if ( item.estActif() )
				return item;

		return null;
	}


	public void selectionnerIndex( int indice )
	{
		for ( int i = 0; i < this.lstItems.size(); i++ )
			this.lstItems.get( i ).setActif( i == indice );
	}


	public void activerItem( ItemListeBtn itemCible, boolean actif )
	{
		if ( this.selectionExclusive )
		{
			for ( ItemListeBtn item : this.lstItems )
			{
				if ( item == itemCible )
					item.setActif( actif );
				else if ( item.estActif() )
					item.setActif( false );
			}
		}
		else
		{
			itemCible.setActif( actif );
		}
	}


	public void majVisibiliteComposantAssocie( ItemListeBtn item, JComponent composantAssocie, boolean estVisible )
	{
		int indice = this.getIndexComposantZOrder( item );
		if ( indice == -1 )
			return;

		if ( estVisible )
		{
			if ( composantAssocie.getParent() != this.panelContenu )
				this.panelContenu.add( composantAssocie, indice + 1 );
		}
		else
		{
			if ( composantAssocie.getParent() == this.panelContenu )
				this.panelContenu.remove( composantAssocie );
		}

		this.panelContenu.revalidate();
		this.panelContenu.repaint();
	}


	private int getIndexComposantZOrder( JComponent comp )
	{
		for ( int i = 0; i < this.panelContenu.getComponentCount(); i++ )
			if ( this.panelContenu.getComponent( i ) == comp )
				return i;
		return -1;
	}


	public void setDepliee( boolean depliee )
	{
		this.estDepliee = depliee;

		if ( this.estDepliee )
		{
			if ( this.spContenu.getParent() != this )
			{
				int indexInsertion = this.btnEntete.isVisible() ? 1 : 0;
				this.add( this.spContenu, indexInsertion );
			}

			this.lblIconFleche.setIconFlecheBas();
		}
		else
		{
			if ( this.spContenu.getParent() == this )
				this.remove( this.spContenu );

			this.lblIconFleche.setIconFlecheGauche();
		}

		this.appliquerHauteur();

		if ( this.actionOuverture != null )
			this.actionOuverture.actionPerformed( new ActionEvent( this, ActionEvent.ACTION_PERFORMED, this.estDepliee ? "OUVRIR" : "FERMER" ) );

		this.revalidate();
		this.repaint();
	}


	private void appliquerHauteur()
	{
		if ( this.estDepliee )
		{
			this.setMinimumSize( new Dimension( 0, this.hauteurMinDepliee ) );
			this.setPreferredSize( new Dimension( 0, this.hauteurMinDepliee ) );
			this.setMaximumSize( new Dimension( Integer.MAX_VALUE, this.hauteurMaxDepliee ) );
		}
		else
		{
			this.setMinimumSize( new Dimension( 0, this.hauteurRepliee ) );
			this.setPreferredSize( new Dimension( 0, this.hauteurRepliee ) );
			this.setMaximumSize( new Dimension( Integer.MAX_VALUE, this.hauteurRepliee ) );
		}
	}


	private void majCompteur()
	{
		int cpt = this.lstComposants.size();

		if ( this.titrePluriel != null && this.titreSingulier != null )
			this.lblTitre.setText( cpt > 1 ? this.titrePluriel : this.titreSingulier );

		this.lblCompteur.setText( String.valueOf( cpt ) );
	}


	@Override
	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.btnEntete )
		{
			this.setDepliee( !this.estDepliee );
		}
		else if ( e.getSource() == this.btnAjouter )
		{
			this.setDepliee( true );
			if ( this.actionAjouter != null )
				this.actionAjouter.actionPerformed( new ActionEvent( this, ActionEvent.ACTION_PERFORMED, "AJOUTER" ) );
		}
	}
}
