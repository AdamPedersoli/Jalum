package src.ihm.information;

import javax.swing.BoxLayout;
import javax.swing.JPanel;

import src.ihm.StyleOutils;
import src.ihm.Frame;
import src.ihm.PanelTitre;

import java.awt.Component;
import java.awt.Dimension;

public class PanelInformation extends JPanel
{
	private Frame				frame;

	private PanelArborescence	panelArborescence;
	private PanelRelations		panelRelations;

	public PanelInformation(Frame frame)
	{
		this.frame = frame;

		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.panelArborescence = new PanelArborescence( this );
		this.panelRelations = new PanelRelations( this );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.panelArborescence );
		this.add( this.panelRelations );

		this.setPreferredSize( new Dimension( 350, Integer.MAX_VALUE ) );
	}
}
