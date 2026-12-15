package src.ihm.configuration.membre.panelMembres;

import src.ihm.configuration.membre.btnMembre.BtnAttribut;
import src.ihm.configuration.membre.panelMembre.PanelAttribut;
import src.ihm.configuration.membre.panelMembre.PanelMembre;

public class PanelAttributs extends PanelMembres
{
	public PanelAttributs(PanelMembre panelMembre)
	{
		super( panelMembre );
	}


	public void setNomAttribut( BtnAttribut btn, String nomAttribut )
	{
		((PanelAttribut) super.panelMembre).setNomAttribut( super.getIdxMembre( btn ), nomAttribut );
	}


	public void setTypeAttribut( BtnAttribut btn, String typeAttribut )
	{
		((PanelAttribut) super.panelMembre).setTypeAttribut( super.getIdxMembre( btn ), typeAttribut );
	}


	public void setVisibiliteAttribut( BtnAttribut btn, char visibilite )
	{
		((PanelAttribut) super.panelMembre).setVisibiliteAttribut( super.getIdxMembre( btn ), visibilite );
	}


	public void addProprieteAttribut( BtnAttribut btn, String propriete )
	{
		((PanelAttribut) super.panelMembre).addProprieteAttribut( super.getIdxMembre( btn ), propriete );
	}


	public void setProprieteAttribut( BtnAttribut btn, int idxPropriete, String propriete )
	{
		((PanelAttribut) super.panelMembre).setProprieteAttribut( super.getIdxMembre( btn ), idxPropriete, propriete );
	}


	public void removeProprieteAttribut( BtnAttribut btn, String propriete )
	{
		((PanelAttribut) super.panelMembre).removeProprieteAttribut( super.getIdxMembre( btn ), propriete );
	}


	public void addStereotypeAttribut( BtnAttribut btn, String stereotype )
	{
		((PanelAttribut) super.panelMembre).addStereotypeAttribut( super.getIdxMembre( btn ), stereotype );
	}


	public void setStereotypeAttribut( BtnAttribut btn, int idxStereotype, String stereotype )
	{
		((PanelAttribut) super.panelMembre).setStereotypeAttribut( super.getIdxMembre( btn ), idxStereotype, stereotype );
	}


	public void removeStereotypeAttribut( BtnAttribut btn, String stereotype )
	{
		((PanelAttribut) super.panelMembre).removeStereotypeAttribut( super.getIdxMembre( btn ), stereotype );
	}
}
