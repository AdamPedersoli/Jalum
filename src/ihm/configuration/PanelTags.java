package src.ihm.configuration;

import java.awt.Component;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

import src.ihm.StyleOutils;

public class PanelTags extends JPanel
{
	private GestionTag		gestionTag;
	private List<PanelTag>	lstTags;
	private Dimension		dimChamp;

	public PanelTags(GestionTag gestionTag, Dimension dimChamp)
	{
		this.gestionTag = gestionTag;
		this.dimChamp = dimChamp;
		this.lstTags = new ArrayList<PanelTag>();

		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );
		this.setBorder( BorderFactory.createEmptyBorder( 0, 0, 4, 0 ) );
	}


	public boolean contientTag( String txt )
	{
		for ( PanelTag panel : this.lstTags )
			if ( panel.getTag().equalsIgnoreCase( txt ) )
				return true;
		return false;
	}


	public void vider()
	{
		this.lstTags.clear();
		this.removeAll();
		this.revalidate();
		this.repaint();
	}


	public void ajouterTag( String tag )
	{
		PanelTag panelTag = new PanelTag( this, tag, this.dimChamp );

		this.lstTags.add( panelTag );
		this.add( panelTag );

		this.revalidate();
		if ( this.getParent() != null )
			this.getParent().revalidate();
		this.repaint();

		if ( tag.isEmpty() )
			panelTag.focuser();
	}


	public void setTag( PanelTag panel, String tag )
	{
		int idx = this.lstTags.indexOf( panel );
		if ( idx != -1 )
			this.gestionTag.setTag( idx, tag );
	}


	public void supprimerTag( PanelTag panel )
	{
		if ( !panel.getTag().isEmpty() )
			this.gestionTag.removeTag( panel.getTag() );

		this.lstTags.remove( panel );
		this.remove( panel );

		this.revalidate();
		if ( this.getParent() != null )
			this.getParent().revalidate();
		this.repaint();
	}
}
