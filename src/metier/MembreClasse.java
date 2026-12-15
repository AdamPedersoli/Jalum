package src.metier;

import java.util.List;

public abstract class MembreClasse
{
	protected String		nom;
	private List<Variable>	lstVariables;
	protected Visibilite	visibilite;

	protected MembreClasse(String nom, List<Variable> lstVariables, Visibilite visibilite)
	{
		this.nom = nom;
		this.lstVariables = lstVariables;
		this.visibilite = visibilite;
	}


	public void addVariable( Variable variable )
	{
		if ( variable == null )
			return;
		this.lstVariables.add( variable );
	}

	// -------------------------------------- //
	// Modification de la classe MembreClasse //
	// -------------------------------------- //


	public void setNom( String nom )
	{
		this.nom = nom;
	}

	public String getNom()
	{
		return this.nom;
	}


	public void setVisibilite( char visibilite )
	{
		this.visibilite = Visibilite.getConstante( visibilite );
	}

	public Visibilite getVisibilite()
	{
		return this.visibilite;
	}


	// ---------------------------------- //
	// Modification de la classe Varaible //
	// ---------------------------------- //
	public void setNomParametre( int idxVariable, String nomVariable )
	{
		this.lstVariables.get( idxVariable ).setNom( nomVariable );
	}

	public String getNomParametre( int idxVariable )
	{
		return this.lstVariables.get( idxVariable ).getNom();
	}


	public void setTypeParametre( int idxVariable, String typeVariable )
	{
		this.lstVariables.get( idxVariable ).setParametre( typeVariable );
	}

	public String getTypeParametre( int idxVariable )
	{
		return this.lstVariables.get( idxVariable ).getType();
	}


	public void addVariable()
	{
		this.lstVariables.add( new Variable() );
	}


	public void setNomVariable( int idxVariable, String nomVariable )
	{
		this.lstVariables.get( idxVariable ).setNom( nomVariable );
	}

	public String getNomVariable( int idxVariable )
	{
		return this.lstVariables.get( idxVariable ).getNom();
	}


	public void setTypeVariable( int idxVariable, String typeVariable )
	{
		this.lstVariables.get( idxVariable ).setParametre( typeVariable );
	}

	public String getTypeVariable( int idxVariable )
	{
		return this.lstVariables.get( idxVariable ).getType();
	}

	// ------------------------------ //
	// Accesseurs de la classe Classe //
	// ------------------------------ //


	public List<Variable> getLstVariables()
	{
		return this.lstVariables;
	}


	public String toString()
	{
		String lstVariable = "";

		for ( Variable v : this.lstVariables )
			lstVariable += v + ", ";

		return this.visibilite.getVisibilite() + " " + this.nom + lstVariable.substring( 0, lstVariable.length() - 2 );
	}
}