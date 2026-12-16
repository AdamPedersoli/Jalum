package src.ihm.configuration.membre.btnTitre;

public class BtnTitreonstanteEnum extends BtnTitreMembre
{
	public BtnTitreonstanteEnum()
	{
		super();
		super.lblTitre.setText("Constante d'enumeration");
	}

	public void setTxtNb(int cpt)
	{
		this.lblTitre.setText(cpt > 1 ? "Constantes d'enumeration" : "Constante d'enumeration");
		super.lblNbAttribut.setText(cpt + "");
	}
}
