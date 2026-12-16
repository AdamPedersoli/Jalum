package src.ihm.configuration.membre.btnTitre;

public class BtnTitreConstructeur extends BtnTitreMembre
{
	public BtnTitreConstructeur()
	{
		super();
		super.lblTitre.setText("Constructeur");
	}

	public void setTxtNb(int cpt)
	{
		this.lblTitre.setText(cpt > 1 ? "Constructeurs" : "Constructeur");
		super.lblNbAttribut.setText(cpt + "");
	}
}
