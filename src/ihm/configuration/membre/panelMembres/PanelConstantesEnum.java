package src.ihm.configuration.membre.panelMembres;

import src.ihm.configuration.membre.panelMembre.PanelConstanteEnum;
import src.ihm.configuration.membre.panelMembre.PanelMembre;

public class PanelConstantesEnum extends PanelMembres
{
    public PanelConstantesEnum(PanelMembre panelMembre)
    {
        super(panelMembre);
    }

    // ----------------------------------- //
    // Modification de la classe Parametre //
    // ----------------------------------- //

    public void setNomParametreConstanteEnum( int idxParametre, String nomParametre )
    {
        ( ( PanelConstanteEnum ) super.panelMembre ).setNomParametreConstanteEnum( idxParametre, nomParametre );
    }
}