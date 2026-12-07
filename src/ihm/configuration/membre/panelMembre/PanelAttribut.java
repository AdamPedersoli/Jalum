package src.ihm.configuration.membre.panelMembre;

import java.awt.event.ActionEvent;

import src.ihm.configuration.membre.btnMembre.BtnAttribut;
import src.ihm.StyleOutils;
import src.ihm.configuration.PanelConfiguration;
import src.ihm.configuration.membre.btnTitre.BtnTitreAttribut;

public class PanelAttribut extends PanelMembre
{
	public PanelAttribut(PanelConfiguration panelConfiguration)
	{
		super(panelConfiguration);

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		super.btnTitreMembre = new BtnTitreAttribut();
		StyleOutils.removeStyleBtn(this.btnTitreMembre);
		super.btnAddMembre.setText("+ Ajouter un attribut");

		this.add(btnTitreMembre, 0);

		this.btnTitreMembre.addActionListener(this);

		super.setAttributsVisible(!this.estActif);
	}

	public void addAttribut()
	{
		BtnAttribut btnAttribut = new BtnAttribut();
		super.addMembre(btnAttribut);
	}

	public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == super.btnAddMembre)
			{
				super.setAttributsVisible(true);
				this.addAttribut();
			}

		super.actionPerformed(e);
	}
}
