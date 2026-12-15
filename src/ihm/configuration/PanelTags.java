package src.ihm.configuration;

import java.awt.Color;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.JPanel;

import src.ihm.StyleOutils;

public class PanelTags extends JPanel
{
	private String				type;
	private GestionTag			gestionTag;
	private ArrayList<PanelTag>	lstTags;

	public PanelTags(String type, GestionTag gestionTag)
	{
		this.type = type;
		this.gestionTag = gestionTag;
		this.lstTags = new ArrayList<PanelTag>();

		this.setLayout( new FlowLayout( FlowLayout.LEFT, 5, 5 ) );
		StyleOutils.setBackground( this, Color.WHITE );
	}


	public void ajouterTag( String texte )
	{
		PanelTag panelTag = new PanelTag( this, texte );
		this.lstTags.add( panelTag );
		this.add( panelTag );

		this.revalidate();
		this.repaint();
	}


	public void modifierTag( PanelTag panelTag, String nouveauTexte )
	{
		int idx = this.lstTags.indexOf( panelTag );
		if ( idx != -1 )
			this.gestionTag.setTag( this.type, idx, nouveauTexte );
	}


	public void supprimerTag( PanelTag panelTag )
	{
		if ( this.lstTags.remove( panelTag ) )
		{
			this.gestionTag.removeTag( this.type, panelTag.getTexte() );
			this.remove( panelTag );

			if ( this.getParent() != null )
			{
				this.getParent().revalidate();
				this.getParent().repaint();
			}
			else
			{
				this.revalidate();
				this.repaint();
			}
		}
	}


	public boolean contientTag( String texte )
	{
		for ( PanelTag p : this.lstTags )
			if ( p.getTexte().equalsIgnoreCase( texte ) )
				return true;
		return false;
	}
}
