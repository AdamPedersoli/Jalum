package src.ihm.configuration.membre.panelMembres;

import src.ihm.configuration.membre.btnMembre.BtnMethode;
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


    public void setEstAbstraiteMethode( BtnMethode btn, boolean estAbstraite )
    {
        ((PanelMethode) super.panelMembre).setEstAbstraiteMethode( super.getIdxMembre( btn ), estAbstraite );
    }


    public void setEstStatiqueMethode( BtnMethode btn, boolean estStatique )
    {
        ((PanelMethode) super.panelMembre).setEstStatiqueMethode( super.getIdxMembre( btn ), estStatique );
    }


    public void setEstConstanteMethode( BtnMethode btn, boolean estConstante )
    {
        ((PanelMethode) super.panelMembre).setEstConstanteMethode( super.getIdxMembre( btn ), estConstante );
    }


    public void setEstSyncroMethode( BtnMethode btn, boolean estSyncro )
    {
        ((PanelMethode) super.panelMembre).setEstSyncroMethode( super.getIdxMembre( btn ), estSyncro );
    }


    public void setTypeRetourMethode( BtnMethode btn, String typeRetour )
    {
        ((PanelMethode) super.panelMembre).setTypeRetourMethode( super.getIdxMembre( btn ), typeRetour );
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
