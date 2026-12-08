package src.ihm.information.membre.panelMembre;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Component;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.BoxLayout;

import src.ihm.StyleOutils;
import src.ihm.information.PanelArborescence;
import src.ihm.information.membre.btnMembre.BtnMembre;
import src.ihm.information.membre.btnTitre.BtnTitreMembre;
import src.ihm.information.membre.PanelMembres;

public class PanelMembre extends JPanel implements ActionListener
{
	protected PanelArborescence	panelArborescence;
	protected BtnTitreMembre	btnTitreMembre;
	protected boolean			estActif;

	private PanelMembres		panelMembres;
	private JScrollPane			spMembres;

	protected PanelMembre(PanelArborescence panelArborescence)
	{
		this.panelArborescence = panelArborescence;
		this.estActif = false;

		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setMinimumSize( new Dimension( Integer.MAX_VALUE, 150 ) );
		this.setMaximumSize( new Dimension( Integer.MAX_VALUE, 400 ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );


		this.panelMembres = new PanelMembres( this );

		this.spMembres = new JScrollPane( this.panelMembres );
		StyleOutils.addStyleScrollPane( this.spMembres );

		this.add( this.spMembres );
	}


	public void addMembre( BtnMembre btnMembre )
	{
		this.panelMembres.addMembre( btnMembre );
		if ( this.btnTitreMembre != null )
			this.btnTitreMembre.setTxtNb( this.panelMembres.getTaille() );
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.btnTitreMembre )
			this.setClassVisible( !this.estActif );
	}


	protected void setClassVisible( boolean isVisible )
	{
		this.estActif = isVisible;

		if ( this.estActif )
		{
			if ( this.spMembres != null )
				this.add( this.spMembres, 1 );

			this.setMinimumSize( new Dimension( Integer.MAX_VALUE, 150 ) );
			this.setMaximumSize( new Dimension( Integer.MAX_VALUE, 400 ) );
			if ( this.btnTitreMembre != null )
				this.btnTitreMembre.setIconFlecheBas();
		}
		else
		{
			if ( this.spMembres != null )
				this.remove( this.spMembres );

			this.setMinimumSize( new Dimension( Integer.MAX_VALUE, 100 ) );
			this.setMaximumSize( new Dimension( Integer.MAX_VALUE, 100 ) );
			if ( this.btnTitreMembre != null )
				this.btnTitreMembre.setIconFlecheGauche();
		}

		this.revalidate();
		this.repaint();
	}
}
