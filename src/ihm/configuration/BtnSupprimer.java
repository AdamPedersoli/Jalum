package src.ihm.configuration;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

import src.ihm.StyleOutils;

public class BtnSupprimer extends JButton
{
	private static final ImageIcon ICON_CROIX = new ImageIcon( BtnSupprimer.class.getResource( "/src/ihm/image/icon_supprimer.png" ) );

	public BtnSupprimer()
	{
		StyleOutils.removeStyleBtn( this );
		StyleOutils.setBackground( this, null );
		this.setBorder( null );
		this.setLayout( new BorderLayout() );

		this.setPreferredSize( new Dimension( 20, 20 ) );

		this.add( new JLabel( new ImageIcon( BtnSupprimer.ICON_CROIX.getImage().getScaledInstance( 10, 10, Image.SCALE_SMOOTH ) ) ), BorderLayout.CENTER );
	}
}
