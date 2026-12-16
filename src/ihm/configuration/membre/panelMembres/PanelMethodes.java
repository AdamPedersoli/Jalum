package src.ihm.configuration.membre.panelMembres;

import src.ihm.configuration.membre.btnMembre.BtnAttribut;
import src.ihm.configuration.membre.btnMembre.BtnMethode;
import src.ihm.configuration.membre.panelMembre.PanelAttribut;
import src.ihm.configuration.membre.panelMembre.PanelMembre;
import src.ihm.configuration.membre.panelMembre.PanelMethode;

public class PanelMethodes extends PanelMembres
{
	public PanelMethodes(PanelMembre panelMembre)
	{
		super( panelMembre );
	}


	public void setNomMethode( BtnMethode btn, String nomMethode )
	{
		((PanelMethode) super.panelMembre).setNomMethode( super.getIdxMembre( btn ), nomMethode );
	}


	public void setVisibiliteMethode( BtnMethode btn, char visibilite )
	{
		((PanelMethode) super.panelMembre).setVisibiliteMethode( super.getIdxMembre( btn ), visibilite );
	}


	public void setTypeRetourMethode( BtnMethode btn, String typeRetour )
	{
		((PanelMethode) super.panelMembre).setTypeRetourMethode( super.getIdxMembre( btn ), typeRetour );
	}


	public void addProprieteMethode( BtnMethode btn, String propriete )
	{
		((PanelMethode) super.panelMembre).addProprieteMethode( super.getIdxMembre( btn ), propriete );
	}


	public void setProprieteMethode( BtnMethode btn, int idxPropriete, String propriete )
	{
		((PanelMethode) super.panelMembre).setProprieteMethode( super.getIdxMembre( btn ), idxPropriete, propriete );
	}


	public void removeProprieteMethode( BtnMethode btn, String propriete )
	{
		((PanelMethode) super.panelMembre).removeProprieteMethode( super.getIdxMembre( btn ), propriete );
	}


	public void addStereotypeMethode( BtnMethode btn, String stereotype )
	{
		((PanelMethode) super.panelMembre).addStereotypeMethode( super.getIdxMembre( btn ), stereotype );
	}


	public void setStereotypeMethode( BtnMethode btn, int idxStereotype, String stereotype )
	{
		((PanelMethode) super.panelMembre).setStereotypeMethode( super.getIdxMembre( btn ), idxStereotype, stereotype );
	}


	public void removeStereotypeMethode( BtnMethode btn, String stereotype )
	{
		((PanelMethode) super.panelMembre).removeStereotypeMethode( super.getIdxMembre( btn ), stereotype );
	}

	// ----------------------------------- //
	// Modification de la classe Parametre //
	// ----------------------------------- //


	public void addParametreMethode( BtnMethode btn )
	{
		((PanelMethode) super.panelMembre).addParametreMethode( super.getIdxMembre( btn ) );
	}


	public void setNomParametreMethode( BtnMethode btn, int idxParametre, String nomParametre )
	{
		((PanelMethode) super.panelMembre).setNomParametreMethode( super.getIdxMembre( btn ), idxParametre, nomParametre );
	}


	public void setTypeParametreMethode( BtnMethode btn, int idxParametre, String typeParametre )
	{
		((PanelMethode) super.panelMembre).setTypeParametreMethode( super.getIdxMembre( btn ), idxParametre, typeParametre );
	}
}
