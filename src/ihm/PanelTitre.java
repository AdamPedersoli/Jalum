package src.ihm;

import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelTitre extends JPanel
{
	private JLabel lblOccurence;

	public PanelTitre(String nom)
	{
		StyleOutils.setBackground( this, null );
		JLabel lblTitre;
		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		lblTitre = new JLabel( nom );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/

		this.setMaximumSize( new Dimension( Integer.MAX_VALUE, 50 ) );

		this.add( lblTitre );

	}


	public void setOccurenceText( int nbOccurence )
	{
		this.lblOccurence.setText( String.valueOf( nbOccurence ) );
	}
}
