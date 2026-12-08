package src.ihm.information.membre.btnTitre;

public class BtnTitrleFichier extends BtnTitreMembre
{
	public BtnTitrleFichier(String name)
	{
		super();
		super.lblTitre.setText( name );
	}


	public void setTxtNb( int cpt )
	{
		super.lblNbClass.setText( cpt + "" );
	}
}
