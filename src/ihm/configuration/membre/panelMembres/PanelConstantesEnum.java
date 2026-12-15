package src.ihm.configuration.membre.panelMembres;

import src.ihm.configuration.membre.btnMembre.BtnConstanteEnum;
import src.ihm.configuration.membre.panelMembre.PanelConstanteEnum;
import src.ihm.configuration.membre.panelMembre.PanelMembre;

public class PanelConstantesEnum extends PanelMembres
{
    public PanelConstantesEnum(PanelMembre panelMembre)
    {
        super( panelMembre );
    }


    public void setNomConstanteEnum( BtnConstanteEnum btn, String nomConstante )
    {
        ((PanelConstanteEnum) super.panelMembre).setNomConstanteEnum( super.getIdxMembre( btn ), nomConstante );
    }

    // ----------------------------------- //
    // Modification de la classe Parametre //
    // ----------------------------------- //


    public void addParametreConstanteEnum( BtnConstanteEnum btn )
    {
        ((PanelConstanteEnum) super.panelMembre).addParametreConstanteEnum( super.getIdxMembre( btn ) );
    }


    public void setNomParametreConstanteEnum( BtnConstanteEnum btn, int idxParametre, String nomParametre )
    {
        ((PanelConstanteEnum) super.panelMembre).setNomParametreConstanteEnum( super.getIdxMembre( btn ), idxParametre, nomParametre );
    }
}
