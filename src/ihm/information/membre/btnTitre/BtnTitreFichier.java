package src.ihm.information.membre.btnTitre;

public class BtnTitreFichier extends BtnTitreMembre
{
	public BtnTitreFichier(String name)
	{
		super();
		super.lblTitre.setText( name );
	}


	public void setTxtNb( int cpt )
	{
		super.lblNbClass.setText( cpt + "" );
	}
}
