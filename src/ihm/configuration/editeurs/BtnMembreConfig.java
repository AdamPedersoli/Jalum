package src.ihm.configuration.editeurs;

import src.ihm.composants.ItemListeBtn;
import src.ihm.composants.SectionDepliable;

public class BtnMembreConfig extends ItemListeBtn
{
	private SectionDepliable sectionParente;

	public BtnMembreConfig(SectionDepliable sectionParente, char visibilite, String nom)
	{
		super( nom );
		this.sectionParente = sectionParente;

		this.fixerHauteurLigne( 50 );

		if ( visibilite != '\0' )
			this.setPrefixe( String.valueOf( visibilite ) );

		this.afficherFleche( true );
		this.afficherCroix( true );
	}


	public int getIndexDansSection()
	{
		if ( this.sectionParente == null )
			return -1;

		return this.sectionParente.getIndexItem( this );
	}
}
