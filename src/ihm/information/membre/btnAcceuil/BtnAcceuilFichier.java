package src.ihm.information.membre.btnAcceuil;

public class BtnAcceuilFichier extends BtnTitreMembre
{
	public BtnAcceuilFichier(String name)
	{
		super();
		super.lblTitre.setText(name);
	}

	public void setTxtNb(int cpt)
	{
		super.lblNbAttribut.setText(cpt + "");
	}
}
