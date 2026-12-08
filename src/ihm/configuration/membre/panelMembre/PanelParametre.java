package src.ihm.configuration.membre.panelMembre;

import java.awt.event.ActionEvent;
import java.awt.Dimension;

import src.ihm.StyleOutils;
import src.ihm.configuration.membre.btnTitre.BtnTitreParametre;
import src.ihm.configuration.membre.btnMembre.BtnMethode;

public class PanelParametre extends PanelMembre
{
	public PanelParametre()
	{
		super();
		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		super.btnTitreMembre = new BtnTitreParametre();
		StyleOutils.removeStyleBtn(this.btnTitreMembre);
		super.btnAddMembre.setText("+ Ajouter un parametre");

		this.add(btnTitreMembre, 0);

		this.btnTitreMembre.addActionListener(this);

		this.setAttributsVisible(!this.estActif);
	}

	public void addMethode()
	{
		BtnMethode btnMethode = new BtnMethode();
		super.addMembre(btnMethode);
	}

	public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == super.btnAddMembre)
        {
            //super.setAttributsVisible(true);
            //this.addMethode();
        }

		super.actionPerformed(e);
	}

    @Override
    protected void setAttributsVisible(boolean isVisible)
    {
        this.estActif = isVisible;

        if (this.estActif)
        {
            if (this.spMembres != null)
                this.add(this.spMembres, 1);

            this.setMinimumSize(new Dimension(0, 70));
            this.setPreferredSize(new Dimension(getPreferredSize().width, 70));
            this.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));

            this.btnTitreMembre.setIconFlecheBas();
        }
        else
        {
            if (this.spMembres != null)
                this.remove(this.spMembres);

            this.setMinimumSize(new Dimension(0, 70));
            this.setPreferredSize(new Dimension(getPreferredSize().width, 70));
            this.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));

            this.btnTitreMembre.setIconFlecheGauche();
        }

        this.revalidate();
        this.repaint();
        this.setAlignmentX( CENTER_ALIGNMENT );
    }
}
