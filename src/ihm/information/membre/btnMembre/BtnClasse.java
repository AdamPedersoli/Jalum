package src.ihm.information.membre.btnMembre;

import java.awt.Image;

import javax.swing.ImageIcon;

public class BtnClasse extends BtnMembre
{
	public BtnClasse(String name)
	{
		super();
		super.lblNom.setText( name );
		super.lblIcon.setIcon( new ImageIcon(
			new ImageIcon( BtnMembre.class.getResource( "/src/ihm/image/icon_classe.png" ) ).getImage().getScaledInstance( 20, 20, Image.SCALE_SMOOTH ) ) );
	}
}
