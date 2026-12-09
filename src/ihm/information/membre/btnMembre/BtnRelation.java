package src.ihm.information.membre.btnMembre;

import java.awt.Image;

import javax.swing.ImageIcon;

public class BtnRelation extends BtnMembre
{
	public BtnRelation(String name, String nbOccurence)
	{
		super();
		super.lblNom.setText( name );
		super.lblIcon.setIcon( new ImageIcon( new ImageIcon( BtnMembre.class.getResource( "/src/ihm/image/icon_" + name.toLowerCase() + ".png" ) ).getImage()
			.getScaledInstance( 20, 20, Image.SCALE_SMOOTH ) ) );
		super.lblOccurence.setText( nbOccurence );

	}
}
