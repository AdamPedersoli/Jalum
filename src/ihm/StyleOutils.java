package src.ihm;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListCellRenderer;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.plaf.basic.BasicComboBoxUI;

public class StyleOutils
{
	public final static int HEIGHT = 1;

	public static void setBackground( JComponent comp, Color color )
	{
		comp.setBackground( color == null ? Color.WHITE : color );
		comp.setOpaque( true );
	}


	public static void addStyleBorder( JComponent comp, int haut, int gauche, int bas, int droite )
	{
		comp.setBorder(
			BorderFactory.createCompoundBorder( BorderFactory.createMatteBorder( haut * 2, gauche * 2, bas * 2, droite * 2, Color.decode( "#e2e4e6" ) ),
				BorderFactory.createEmptyBorder( 10, 10, 10, 10 ) ) );
	}


	public static void dessinerArrondi( Graphics g, JComponent comp )
	{
		Graphics2D g2 = (Graphics2D) g.create();

		g2.setColor( comp.getBackground() );
		g2.fillRoundRect( 0, 0, comp.getWidth(), comp.getHeight(), 15, 15 );
		g2.dispose();
	}


	public static void addStyleScrollPane( JScrollPane sp )
	{
		sp.setBorder( null );
		sp.setBackground( null );
		sp.getViewport().setBackground( null );
		sp.setViewportBorder( BorderFactory.createEmptyBorder( 0, 0, 0, 10 ) );
		sp.setWheelScrollingEnabled( true );
		sp.getVerticalScrollBar().setUnitIncrement( 2 );
	}


	public static void removeStyleBtn( JButton btn )
	{
		btn.setBorderPainted( false );
		btn.setContentAreaFilled( false );
		btn.setFocusPainted( false );
	}


	public static void addStyleBtnAdd( JButton btn )
	{
		StyleOutils.removeStyleBtn( btn );
		btn.setHorizontalAlignment( SwingConstants.LEFT );
		btn.setForeground( new Color( 56, 107, 255 ) );
		btn.setCursor( new Cursor( Cursor.HAND_CURSOR ) );
	}


	public static void addStyleBtnGray( JButton btn )
	{
		StyleOutils.removeStyleBtn( btn );
		btn.setContentAreaFilled( true );
		btn.setBackground( Color.LIGHT_GRAY );
		btn.setBorder( BorderFactory.createLineBorder( Color.GRAY, 1, true ) );
	}


	public static void addStyleTxtBold( JLabel lbl )
	{
		lbl.setFont( new Font( "Arial", Font.BOLD, 14 ) );
	}


	public static void addStyleTxtGray( JLabel lbl )
	{
		lbl.setForeground( Color.GRAY );
	}


	public static void addSyleTxt( JTextField txt )
	{
		txt.setOpaque( false );
		txt.setBorder( BorderFactory.createEmptyBorder( 5, 10, 5, 10 ) );
		txt.setBackground( Color.WHITE );
		txt.setPreferredSize( new Dimension( 200, 40 ) );
	}


	public static JTextField getTxt()
	{
		return new TxtArrondi();
	}


	public static ListCellRenderer<Object> getLstCellRend()
	{
		return new RendCelluleCombo();
	}


	public static <T> JComboBox<T> getCombo()
	{
		return new ComboArrondi<T>();
	}


	public static void setTextFR()
	{
		UIManager.put( "FileChooser.openButtonText", "Ouvrir" );
		UIManager.put( "FileChooser.directoryOpenButtonText", "Ouvrir" );
		UIManager.put( "FileChooser.cancelButtonText", "Annuler" );
		UIManager.put( "FileChooser.saveButtonText", "Enregistrer" );
		UIManager.put( "FileChooser.lookInLabelText", "Rechercher dans :" );
		UIManager.put( "FileChooser.fileNameLabelText", "Nom du fichier :" );
		UIManager.put( "FileChooser.filesOfTypeLabelText", "Type de fichiers :" );
		UIManager.put( "FileChooser.upFolderToolTipText", "Dossier parent" );
		UIManager.put( "FileChooser.homeFolderToolTipText", "Dossier personnel" );
		UIManager.put( "FileChooser.newFolderToolTipText", "Nouveau dossier" );
		UIManager.put( "FileChooser.listViewButtonToolTipText", "Liste" );
		UIManager.put( "FileChooser.detailsViewButtonToolTipText", "Détails" );
	}


	public static void setTxtChooserFr()
	{
		StyleOutils.setTextFR();
	}

	/*----------------------------------------*/
	/* Classes internes nommées de composants */
	/*----------------------------------------*/

	private static class TxtArrondi extends JTextField
	{

		protected void paintComponent( Graphics g )
		{
			Graphics2D g2 = (Graphics2D) g.create();

			g2.setColor( this.getBackground() );
			g2.fillRoundRect( 0, 0, this.getWidth(), this.getHeight(), 15, 15 );
			g2.setColor( new Color( 215, 215, 215 ) );
			g2.setStroke( new BasicStroke( 2 ) );
			g2.drawRoundRect( 0, 0, this.getWidth() - 1, this.getHeight() - 1, 15, 15 );

			super.paintComponent( g );
			g2.dispose();
		}
	}

	private static class RendCelluleCombo implements ListCellRenderer<Object>
	{

		public Component getListCellRendererComponent( JList<? extends Object> list, Object choix, int index, boolean isSelected, boolean cellHasFocus )
		{
			if ( index == -1 )
				return new JLabel( choix != null ? choix.toString() : "" );

			if ( choix instanceof Component )
				return (Component) choix;

			return new JLabel( choix != null ? choix.toString() : "" );
		}
	}

	private static class ComboArrondi<T> extends JComboBox<T>
	{
		public ComboArrondi()
		{
			this.setOpaque( false );
			this.setBackground( Color.WHITE );
			this.setBorder( null );
			this.setFocusable( false );
			this.setPreferredSize( new Dimension( 200, 40 ) );
			this.setUI( new ComboArrondiUI() );
		}


		protected void paintComponent( Graphics g )
		{
			StyleOutils.dessinerArrondi( g, this );

			super.paintComponent( g );

			Graphics2D g2 = (Graphics2D) g.create();

			g2.setColor( new Color( 245, 245, 245 ) );
			g2.setStroke( new BasicStroke( 2 ) );
			g2.drawRoundRect( 1, 1, this.getWidth() - 3, this.getHeight() - 3, 15, 15 );

			g2.dispose();
		}
	}

	private static class ComboArrondiUI extends BasicComboBoxUI
	{

		protected JButton createArrowButton()
		{
			JButton btn = new JButton();
			btn.setBorder( null );
			btn.setContentAreaFilled( false );
			btn.setFocusPainted( false );
			btn.setOpaque( false );
			return btn;
		}


		public void paintCurrentValueBackground( Graphics g, Rectangle bounds, boolean hasFocus )
		{
		}
	}
}
