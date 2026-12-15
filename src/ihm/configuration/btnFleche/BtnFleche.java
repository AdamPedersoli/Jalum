package src.ihm.configuration.btnFleche;

import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComponent;

import src.ihm.LblIconFleche;
import src.ihm.StyleOutils;

public class BtnFleche extends JButton implements ActionListener
{
	private LblIconFleche	lblIconFleche;
	private boolean			estActif;
	private JComponent		composantEnfant;

	public BtnFleche(JComponent composantEnfant)
	{
		this.estActif = false;
		this.lblIconFleche = new LblIconFleche();
		this.composantEnfant = composantEnfant;

		StyleOutils.removeStyleBtn( this );
		StyleOutils.setBackground( this, null );
		this.setBorder( null );
		this.setMargin( new Insets( 0, 0, 0, 0 ) );

		this.add( this.lblIconFleche );
		this.addActionListener( this );

		this.majVisibiliteEnfants( false );
	}


	public boolean estActif()
	{
		return this.estActif;
	}


	public void setActif( boolean estActif )
	{
		this.estActif = estActif;

		if ( this.estActif )
			this.setIconFlecheBas();
		else
			this.setIconFlecheGauche();

		this.majVisibiliteEnfants( this.estActif );
	}


	public void setIconFlecheBas()
	{
		this.lblIconFleche.setIconFlecheBas();
	}


	public void setIconFlecheGauche()
	{
		this.lblIconFleche.setIconFlecheGauche();
	}


	private void majVisibiliteEnfants( boolean estVisible )
	{
		if ( this.composantEnfant != null )
		{
			this.composantEnfant.setVisible( estVisible );
			if ( this.composantEnfant.getParent() != null )
			{
				this.composantEnfant.getParent().revalidate();
				this.composantEnfant.getParent().repaint();
			}
		}
	}


	@Override
	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this )
			this.setActif( !this.estActif );
	}
}
