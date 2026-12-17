package src.metier;

import java.util.List;

public abstract class MembreClasse
{
	protected String			nom;
	protected List<Variable>	lstParametres;
	protected Visibilite		visibilite;

	protected MembreClasse(String nom, List<Variable> lstParametres, Visibilite visibilite)
	{
		this.nom			= nom;
		this.lstParametres	= lstParametres;
		this.visibilite		= visibilite;
	}


	/*---------------*/
	/* Modificateurs */
	/*---------------*/
	public void setNom( String nom )
	{
		this.nom = nom;
	}


	public void setVisibilite( Visibilite visibilite )
	{
		if ( visibilite != null )
			this.visibilite = visibilite;
	}


	public void setVisibilite( char visibilite )
	{
		this.setVisibilite( Visibilite.getConstante( visibilite ) );
	}


	public void addParametre()
	{
		this.lstParametres.add( new Variable() );
	}

	public void removeParametre( int idxParametre )
	{
		this.lstParametres.remove(idxParametre);
	}

	public void addParametre( Variable parametre )
	{
		if ( parametre != null )
			this.lstParametres.add( parametre );
	}


	public void setNomParametre( int idxParametre, String nomParametre )
	{
		if ( idxParametre >= 0 && idxParametre < this.lstParametres.size() )
			this.lstParametres.get( idxParametre ).setNom( nomParametre );
	}


	public void setTypeParametre( int idxParametre, String typeParametre )
	{
		if ( idxParametre >= 0 && idxParametre < this.lstParametres.size() )
			this.lstParametres.get( idxParametre ).setType( typeParametre );
	}


	/*------------*/
	/* Accesseurs */
	/*------------*/
	public String getNom()
	{
		return this.nom;
	}


	public List<Variable> getLstParametres()
	{
		return this.lstParametres;
	}


	public Visibilite getVisibilite()
	{
		return this.visibilite;
	}


	public String toString()
	{
		String params = "";

		for ( Variable v : this.lstParametres )
			params += v + ", ";

		if ( !params.isEmpty() )
			params = params.substring( 0, params.length() - 2 );

		char	symboleVisibilite	= (this.visibilite != null) ? this.visibilite.getVisibilite() : '+';
		String	nomAffiche			= (this.nom != null) ? this.nom : "";

		return symboleVisibilite + " " + nomAffiche + "(" + params + ")";
	}
}