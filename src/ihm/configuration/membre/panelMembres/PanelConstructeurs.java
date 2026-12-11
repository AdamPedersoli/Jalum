package src.ihm.configuration.membre.panelMembres;

import src.ihm.configuration.membre.panelMembre.PanelConstructeur;
import src.ihm.configuration.membre.panelMembre.PanelMembre;

public class PanelConstructeurs extends PanelMembres
{
    public PanelConstructeurs(PanelMembre panelMembre)
    {
        super(panelMembre);
    }

	public void setVisibiliteConstructeur( char visibilite )
	{
		( ( PanelConstructeur ) super.panelMembre ).setVisibiliteConstructeur( super.getIdxMembre( this ), visibilite );
	}

    // ----------------------------------- //
    // Modification de la classe Parametre //
    // ----------------------------------- //

    public void setNomParametreConstructeur( int idxParametre, String nomParametre )
    {
        ( ( PanelConstructeur ) super.panelMembre ).setNomParametreConstructeur( super.getIdxMembre( this ), idxParametre, nomParametre );
    }

    public void setTypeParametreConstructeur( int idxParametre, String typeParametre )
    {
        ( ( PanelConstructeur ) super.panelMembre ).setTypeParametreConstructeur( super.getIdxMembre( this ), idxParametre, typeParametre );
    }
}
