package src.ihm.configuration.membre.btnTitre;

public class BtnTitreMethode extends BtnTitreMembre
{
	public BtnTitreMethode()
	{
		super();
		super.lblTitre.setText("Methode");
	}

	public void setTxtNb(int cpt)
	{
		this.lblTitre.setText(cpt > 1 ? "Methodes" : "Methode");
		super.lblNbAttribut.setText(cpt + "");
	}
}
