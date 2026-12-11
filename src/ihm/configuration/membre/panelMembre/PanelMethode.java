package src.ihm.configuration.membre.panelMembre;

import java.awt.Component;
import java.awt.event.ActionEvent;
import src.ihm.StyleOutils;
import src.ihm.configuration.membre.btnMembre.BtnMethode;
import src.ihm.configuration.membre.btnTitre.BtnTitreMethode;

public class PanelMethode extends PanelMembre
{
	public PanelMethode()
	{
		super();

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		super.btnTitreMembre = new BtnTitreMethode();
		StyleOutils.removeStyleBtn(this.btnTitreMembre);
		super.btnAddMembre.setText("+ Ajouter une methode");
		this.setAlignmentX(Component.LEFT_ALIGNMENT);

		this.add(btnTitreMembre, 0);

		this.btnTitreMembre.addActionListener(this);

		super.setAttributsVisible(!this.estActif);
	}

	public void addMethode()
	{
		BtnMethode btnMethode = new BtnMethode();
		super.addComposant(btnMethode);
	}

	public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == super.btnAddMembre)
			{
				super.setAttributsVisible(true);
				this.addMethode();
			}

		super.actionPerformed(e);
	}
}
