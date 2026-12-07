package src.ihm.information.membre.btnAcceuil;

public class BtnAcceuilFichier extends BtnAcceuil
{
	public BtnAcceuilFichier(String name)
	{
		super();
		super.lblTitre.setText( name );
	}


	public void setTxtNb( int cpt )
	{
		super.lblNbAttribut.setText( cpt + "" );
	}
}
