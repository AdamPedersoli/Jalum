package src.ihm.configuration.editeurs;

import src.ihm.composants.ItemListeBtn;
import src.ihm.composants.SectionDepliable;
import src.ihm.configuration.PanelConfiguration;

public class BtnMembreConfig extends ItemListeBtn
{
	private SectionDepliable sectionParente;
	private PanelConfiguration panelConfiguration;

	public BtnMembreConfig( PanelConfiguration panelConfiguration, SectionDepliable sectionParente, char visibilite, String nom)
	{
		super( nom );
		this.panelConfiguration = panelConfiguration;
		this.sectionParente = sectionParente;

		this.fixerHauteurLigne( 50 );

		if ( visibilite != '\0' )
			this.setPrefixe( String.valueOf( visibilite ) );

		this.afficherFleche( true );
		this.afficherCroix ( true );
	}

	protected void supprimer()
	{
		this.panelConfiguration.supprimerMembre( this );
	}

	public SectionDepliable getSectionParente()
	{
		return this.sectionParente;
	}

	public int getIndexDansSection()
	{
		if ( this.sectionParente == null )
			return -1;

		return this.sectionParente.getIndexItem( this );
	}
}
