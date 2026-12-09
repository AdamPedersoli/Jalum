package src.ihm.information;

import javax.swing.JPanel;
import java.awt.BorderLayout;

import src.ihm.StyleOutils;
import src.ihm.PanelTitre;
import src.ihm.information.membre.panelMembre.PanelClasse;

public class PanelArborescence extends JPanel
{
	private PanelTitre	panelTitre;
	private PanelClasse	panelClasse;

	public PanelArborescence(PanelInformation panelInformation)
	{
		StyleOutils.setBackground( this, null );
		this.setLayout( new BorderLayout() );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.panelTitre = new PanelTitre( "Arborescence" );
		this.panelClasse = new PanelClasse( panelInformation );

		StyleOutils.addStyleBorder( this.panelTitre, 1, 1, 0, 1 );
		StyleOutils.addStyleBorder( this.panelClasse, 0, 1, 1, 1 );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.panelTitre, BorderLayout.NORTH );
		this.add( this.panelClasse, BorderLayout.CENTER );
	}
}
