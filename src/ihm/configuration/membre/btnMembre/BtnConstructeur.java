package src.ihm.configuration.membre.btnMembre;

import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationConstructeur;
import src.ihm.configuration.membre.panelMembres.PanelConstructeurs;

public class BtnConstructeur extends BtnMembre
{
	public BtnConstructeur()
	{
		super();

		super.panelConfigurationMembre = new PanelConfigurationConstructeur(this);
	}

	public void setVisibiliteConstructeur( char visibilite )
	{
		( ( PanelConstructeurs ) super.panelMembres ).setVisibiliteConstructeur(visibilite);
	}

    // ----------------------------------- //
    // Modification de la classe Parametre //
    // ----------------------------------- //

    public void setNomParametreConstructeur( int idxParametre, String nomParametre )
    {
        ( ( PanelConstructeurs ) super.panelMembres ).setNomParametreConstructeur( idxParametre, nomParametre );
    }

    public void setTypeParametreConstructeur( int idxParametre, String typeParametre )
    {
        ( ( PanelConstructeurs ) super.panelMembres ).setTypeParametreConstructeur( idxParametre, typeParametre );
    }
}
