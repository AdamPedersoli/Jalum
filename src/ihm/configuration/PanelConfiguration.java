package src.ihm.configuration;

import java.awt.Component;
import java.awt.Dimension;
import javax.swing.BoxLayout;
import javax.swing.JPanel;
import src.ihm.Frame;
import src.ihm.StyleOutils;
import src.ihm.configuration.membre.panelMembre.PanelAttribut;
import src.ihm.configuration.membre.panelMembre.PanelMethode;

public class PanelConfiguration extends JPanel
{
	private Frame				frame;

	private PanelTitre			panelTitre;
	private PanelPresentation	panelPresentation;
	private PanelInfo			panelInfo;
	private PanelAttribut		panelAttribut;
	private PanelMethode		panelMethode;

	public PanelConfiguration(Frame frame)
	{
		this.frame = frame;

		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );
		this.setPreferredSize( new Dimension( 350, Integer.MAX_VALUE ) );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.panelTitre = new PanelTitre();
		this.panelPresentation = new PanelPresentation();
		this.panelInfo = new PanelInfo( this );
		this.panelAttribut = new PanelAttribut();
		this.panelMethode = new PanelMethode();

		StyleOutils.addStyleBorder( this.panelTitre, 1, 1, 1, 1 );
		StyleOutils.addStyleBorder( this.panelPresentation, 0, 1, 1, 1 );
		StyleOutils.addStyleBorder( this.panelInfo, 0, 1, 1, 1 );
		StyleOutils.addStyleBorder( this.panelAttribut, 0, 1, 1, 1 );
		StyleOutils.addStyleBorder( this.panelMethode, 0, 1, 1, 1 );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.panelTitre );
		this.add( this.panelPresentation );
		this.add( this.panelInfo );
		this.add( this.panelAttribut );
		this.add( this.panelMethode );
	}

	public void setNomClasse( String nomClasse )
	{
		frame.setNomClasse( this, nomClasse );
	}

    public void setDeclarationClasse( String nomDeclaration )
    {
        frame.setDeclarationClasse( this, nomDeclaration );
    }

	public void setVisibiliteDeclaration( char visibilite )
	{
		frame.setVisibiliteClasse( this, visibilite );
	}
}
