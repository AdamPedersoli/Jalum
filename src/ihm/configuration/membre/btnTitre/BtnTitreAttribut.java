package src.ihm.configuration.membre.btnTitre;

public class BtnTitreAttribut extends BtnTitreMembre
{
	public BtnTitreAttribut()
	{
		super();
		super.lblTitre.setText("Attribut");
	}

	public void setTxtNb(int cpt)
	{
		this.lblTitre.setText(cpt > 1 ? "Attributs" : "Attribut");
		super.lblNbAttribut.setText(cpt + "");
	}
}
