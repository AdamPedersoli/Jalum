package src.ihm.configuration.membre.btnTitre;

public class BtnTitreParametre extends BtnTitreMembre
{
	public BtnTitreParametre()
	{
		super();
		super.lblTitre.setText("Parametre");
	}

	public void setTxtNb(int cpt)
	{
		this.lblTitre.setText(cpt > 1 ? "Parametres" : "Parametre");
		super.lblNbAttribut.setText(cpt + "");
	}
}
