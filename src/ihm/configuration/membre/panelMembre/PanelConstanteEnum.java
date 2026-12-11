package src.ihm.configuration.membre.panelMembre;

import java.awt.Component;
import java.awt.event.ActionEvent;
import src.ihm.StyleOutils;
import src.ihm.configuration.PanelConfiguration;
import src.ihm.configuration.membre.btnMembre.BtnConstanteEnum;
import src.ihm.configuration.membre.btnMembre.BtnMethode;
import src.ihm.configuration.membre.btnTitre.BtnTitreonstanteEnum;
import src.ihm.configuration.membre.panelMembres.PanelConstantesEnum;

public class PanelConstanteEnum extends PanelMembre
{
	public PanelConstanteEnum( PanelConfiguration panelConfiguration )
	{
		super( panelConfiguration );
		this.setPanelMembres(new PanelConstantesEnum(this));
		
		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		super.btnTitreMembre = new BtnTitreonstanteEnum();
		StyleOutils.removeStyleBtn(this.btnTitreMembre);
		super.btnAddMembre.setText("+ Ajouter une constante d'enumeration");
		this.setAlignmentX(Component.LEFT_ALIGNMENT);

		this.add(btnTitreMembre, 0);

		this.btnTitreMembre.addActionListener(this);

		super.setAttributsVisible(!this.estActif);
	}

	public void addMethode()
	{
		BtnConstanteEnum btnConstanteEnum = new BtnConstanteEnum();
		super.addComposant(btnConstanteEnum);
	}

	public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == super.btnAddMembre)
			{
				super.setAttributsVisible(true);
				this.addMethode();
				super.panelConfiguration.addMethode();
			}

		super.actionPerformed(e);
	}

	// ----------------------------------- //
    // Modification de la classe Parametre //
    // ----------------------------------- //

    public void setNomParametreConstanteEnum( int idxParametre, String nomParametre )
    {
        this.panelConfiguration.setNomParametreConstanteEnum( idxParametre, nomParametre );
    }
}
