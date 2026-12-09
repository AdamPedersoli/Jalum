package src.ihm.information;

import java.awt.Component;
import java.awt.Dimension;
import javax.swing.BoxLayout;
import javax.swing.JPanel;
import src.ihm.PanelTitre;
import src.ihm.StyleOutils;
import src.ihm.information.membre.panelMembre.PanelClass;

public class PanelArborescence extends JPanel
{
	private PanelTitre	panelTitre;
	private PanelClass	panelClass;

	public PanelArborescence()
	{
		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );


		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.panelTitre = new PanelTitre( "Arborescence" ); //Remplacer par nom dossier
		this.panelClass = new PanelClass( this );

		StyleOutils.addStyleBorder( this.panelTitre, 1, 1, 0, 1 );
		StyleOutils.addStyleBorder( this.panelClass, 0, 1, 1, 1 );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.panelTitre );
		this.add( this.panelClass );

		this.setPreferredSize( new Dimension( 400, Integer.MAX_VALUE ) );
		this.panelTitre.setMaximumSize( new Dimension( Integer.MAX_VALUE, this.panelTitre.getPreferredSize().height ) );
		this.panelTitre.setAlignmentY( Component.TOP_ALIGNMENT );

	}
}
