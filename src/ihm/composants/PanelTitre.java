package src.ihm.composants;

import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.JPanel;

import src.ihm.StyleOutils;

public class PanelTitre extends JPanel
{
	private JLabel lblTitre;

	public PanelTitre(String nom)
	{
		StyleOutils.setBackground( this, null );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.lblTitre = new JLabel( nom );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.setMaximumSize( new Dimension( Integer.MAX_VALUE, 50 ) );

		this.add( this.lblTitre );
	}


	public void setOccurenceText( int nbOccurence )
	{
		this.lblTitre.setText( String.valueOf( nbOccurence ) );
	}
}
