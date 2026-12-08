package src.ihm.information.membre.btnTitre;

import javax.swing.JButton;
import javax.swing.JLabel;

import java.awt.FlowLayout;

import src.ihm.StyleOutils;
import src.ihm.LblIconFleche;

public abstract class BtnTitreMembre extends JButton
{
	protected JLabel		lblNbClass;
	protected LblIconFleche	lblIconFleche;
	protected JLabel		lblTitre;

	protected BtnTitreMembre()
	{
		StyleOutils.setBackground( this, null );

		this.setLayout( new FlowLayout( FlowLayout.LEFT ) );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.lblIconFleche = new LblIconFleche();

		this.lblTitre = new JLabel( "" );
		StyleOutils.addStyleTxtBold( this.lblTitre );

		this.lblNbClass = new JLabel( "" );
		StyleOutils.addStyleTxtGray( this.lblNbClass );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.lblIconFleche );
		this.add( this.lblTitre );
		this.add( this.lblNbClass );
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
