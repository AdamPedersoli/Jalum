package src.ihm.configuration.membre.panelMembres;

import src.ihm.configuration.membre.btnMembre.BtnConstructeur;
import src.ihm.configuration.membre.panelMembre.PanelConstructeur;
import src.ihm.configuration.membre.panelMembre.PanelMembre;

public class PanelConstructeurs extends PanelMembres
{
    public PanelConstructeurs(PanelMembre panelMembre)
    {
        super( panelMembre );
    }


    public void setVisibiliteConstructeur( BtnConstructeur btn, char visibilite )
    {
        ((PanelConstructeur) super.panelMembre).setVisibiliteConstructeur( super.getIdxMembre( btn ), visibilite );
    }

    // ----------------------------------- //
    // Modification de la classe Parametre //
    // ----------------------------------- //


    public void addParametreConstructeur( BtnConstructeur btn )
    {
        ((PanelConstructeur) super.panelMembre).addParametreConstructeur( super.getIdxMembre( btn ) );
    }


    public void setNomParametreConstructeur( BtnConstructeur btn, int idxParametre, String nomParametre )
    {
        ((PanelConstructeur) super.panelMembre).setNomParametreConstructeur( super.getIdxMembre( btn ), idxParametre, nomParametre );
    }


    public void setTypeParametreConstructeur( BtnConstructeur btn, int idxParametre, String typeParametre )
    {
        ((PanelConstructeur) super.panelMembre).setTypeParametreConstructeur( super.getIdxMembre( btn ), idxParametre, typeParametre );
    }
}
