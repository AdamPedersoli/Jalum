package src.ihm.information.membre;

import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

import src.ihm.StyleOutils;
import src.ihm.information.membre.btnMembre.BtnMembre;
import src.ihm.information.membre.panelMembre.PanelMembre;

public class PanelMembres extends JPanel
{
	private PanelMembre		panelMembre;

	private List<BtnMembre>	lstBtnMembre;

	public PanelMembres(PanelMembre panelMembre)
	{
		this.panelMembre = panelMembre;


		this.lstBtnMembre = new ArrayList<BtnMembre>();

		StyleOutils.setBackground( this, null );

		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
	}


	public int getTaille()
	{
		return this.lstBtnMembre.size();
	}


	public BtnMembre getBtnMembre( int indice )
	{
		return this.lstBtnMembre.get( indice );
	}


	public void addMembre( BtnMembre btnMembre )
	{
		this.lstBtnMembre.add( btnMembre );

		btnMembre.setPanelMembres( this );

		btnMembre.setBorder( BorderFactory.createEmptyBorder( 2, 0, 2, 0 ) );

		this.add( btnMembre );

		this.revalidate();
		this.repaint();
	}


	public void setActivBtn( JButton btn )
	{
		for ( BtnMembre btnMembre : this.lstBtnMembre )
			if ( btnMembre.getBtn() == btn )
				btnMembre.btnActif( btnMembre.getActif() );
			else
				btnMembre.btnActif( false );
	}


	public BtnMembre getBtnActif()
	{
		for ( BtnMembre btnMembre : this.lstBtnMembre )
		{
			if ( btnMembre.getActif() )
				return btnMembre;
		}
		return null;
	}
}
