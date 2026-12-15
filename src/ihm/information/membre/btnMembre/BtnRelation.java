package src.ihm.information.membre.btnMembre;

import java.awt.Image;
import javax.swing.ImageIcon;
import src.ihm.Relation;

public class BtnRelation extends BtnMembre
{
	private String name;

	public BtnRelation(String name, String nbOccurence)
	{
		super();
		this.name = name;
		super.lblNom.setText( name );
		super.lblIcon.setIcon( new ImageIcon( new ImageIcon( BtnMembre.class.getResource( "/src/ihm/image/icon_" + name.toLowerCase() + ".png" ) ).getImage()
			.getScaledInstance( 20, 20, Image.SCALE_SMOOTH ) ) );
		super.lblOccurence.setText( nbOccurence );
	}


	@Override
	public Relation getRelation()
	{
		if ( this.name == null )
			return null;

		switch (this.name)
		{
		case "Heritage":
			return Relation.HERITAGE;
		case "Implementation":
			return Relation.IMPLEMENTATION;
		case "Association":
			return Relation.ASSOCIATION;
		default:
			return null;
		}
	}
}
