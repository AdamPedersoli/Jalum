package src.ihm.configuration.membre.btnMembre;

import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationConstanteEnum;
import src.ihm.configuration.membre.panelMembres.PanelConstantesEnum;

public class BtnConstanteEnum extends BtnMembre
{
	public BtnConstanteEnum()
	{
		super();

		super.panelConfigurationMembre = new PanelConfigurationConstanteEnum( this );
	}


	public void setNomConstanteEnum( String nomConstante )
	{
		((PanelConstantesEnum) super.panelMembres).setNomConstanteEnum( this, nomConstante );
	}

	// ----------------------------------- //
	// Modification de la classe Parametre //
	// ----------------------------------- //


	public void addParametreConstanteEnum()
	{
		((PanelConstantesEnum) super.panelMembres).addParametreConstanteEnum( this );
	}


	public void setNomParametreConstanteEnum( int idxParametre, String nomParametre )
	{
		((PanelConstantesEnum) super.panelMembres).setNomParametreConstanteEnum( this, idxParametre, nomParametre );
	}
}
