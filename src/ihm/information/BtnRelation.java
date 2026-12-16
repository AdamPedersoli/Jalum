package src.ihm.information;

import java.awt.Image;

import javax.swing.ImageIcon;

import src.ihm.composants.ItemListeBtn;

public class BtnRelation extends ItemListeBtn
{
	private char typeRelation;

	public BtnRelation(String nom, char typeRelation, int nbOccurence)
	{
		super( nom );
		this.typeRelation = typeRelation;

		this.fixerHauteurLigne( 50 );
		this.setIcone( new ImageIcon( new ImageIcon( BtnRelation.class.getResource( "/src/ihm/image/icon_" + nom.toLowerCase() + ".png" ) ).getImage()
			.getScaledInstance( 20, 20, Image.SCALE_SMOOTH ) ) );
		this.setTexteDroite( String.valueOf( nbOccurence ) );
		this.afficherFleche( true );
	}


	public char getTypeRelation()
	{
		return this.typeRelation;
	}


	public void setNbOccurences( int nbOccurence )
	{
		this.setTexteDroite( String.valueOf( nbOccurence ) );
	}
}
