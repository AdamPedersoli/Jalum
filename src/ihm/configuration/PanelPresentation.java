package src.ihm.configuration;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import src.ihm.StyleOutils;

public class PanelPresentation extends JPanel
{
	private JLabel	lblIcon;
	private JLabel	lblNom;
	private JLabel	lblDeclaration;

	public PanelPresentation()
	{
		StyleOutils.setBackground( this, null );
		this.setLayout( new FlowLayout() );

		JPanel panelNom = new JPanel();
		StyleOutils.setBackground( panelNom, null );
		panelNom.setLayout( new BoxLayout( panelNom, BoxLayout.Y_AXIS ) );
		panelNom.setAlignmentX( Component.LEFT_ALIGNMENT );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.lblIcon		= new JLabel( new ImageIcon( new ImageIcon( PanelPresentation.class.getResource( "/src/ihm/image/icon_classe.png" ) ).getImage()
			.getScaledInstance( 50, 50, Image.SCALE_SMOOTH ) ) );

		this.lblNom			= new JLabel( "Commande" );
		this.lblDeclaration	= new JLabel( "Classe" );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		panelNom.add( this.lblNom );
		panelNom.add( this.lblDeclaration );

		this.setMaximumSize( new Dimension( Integer.MAX_VALUE, 100 ) );

		this.add( this.lblIcon );
		this.add( panelNom );
	}


	public void setNom( String nom )
	{
		this.lblNom.setText( nom != null ? nom : "" );
	}


	public void setDeclaration( String declaration )
	{
		this.lblDeclaration.setText( declaration != null ? declaration : "Classe" );
	}
}
