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


	public void setEstStatiqueAttribut( BtnAttribut btn, boolean estStatique )
	{
		((PanelAttribut) super.panelMembre).setEstStatiqueAttribut( super.getIdxMembre( btn ), estStatique );
	}


	public void setVisibiliteAttribut( BtnAttribut btn, char visibilite )
	{
		((PanelAttribut) super.panelMembre).setVisibiliteAttribut( super.getIdxMembre( btn ), visibilite );
	}
}
