
package src.ihm.configuration.membre.btnTitre;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import src.ihm.LblIconFleche;
import src.ihm.StyleOutils;

public abstract class BtnTitreMembre extends JButton
{
	protected JLabel		lblNbAttribut;
	protected LblIconFleche	lblIconFleche;
	protected JLabel		lblTitre;

	protected BtnTitreMembre()
	{
		StyleOutils.setBackground( this, null );
		StyleOutils.setBackground( this, new Color( 0, 0, 255 ) );
		this.setLayout( new FlowLayout( FlowLayout.LEFT ) );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.lblIconFleche = new LblIconFleche();

		this.lblTitre = new JLabel( "" );
		StyleOutils.addStyleTxtBold( this.lblTitre );

		this.lblNbAttribut = new JLabel( "" );
		StyleOutils.addStyleTxtGray( this.lblNbAttribut );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.lblIconFleche );
		this.add( this.lblTitre );
		this.add( this.lblNbAttribut );
	}


	public void setIconFlecheBas()
	{
		this.lblIconFleche.setIconFlecheBas();
	}


	public void setIconFlecheGauche()
	{
		this.lblIconFleche.setIconFlecheGauche();
	}


	public abstract void setTxtNb( int cpt );
}
