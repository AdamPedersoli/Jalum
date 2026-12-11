package src.metier;

public class Attribut
{
	private Visibilite	visibilite;
	private boolean		estStatic;
	private Variable	variable;

	public Attribut()
	{
		this( false, Visibilite.PRIVATE, new Variable() );
	}


	public Attribut(boolean estStatic, Visibilite visibilite, Variable variable)
	{
		this.visibilite = visibilite;
		this.estStatic = estStatic;
		this.variable = variable;
	}


	public void setVisibilite( Visibilite visibilite )
	{
		if ( visibilite == null )
			return;
		this.visibilite = visibilite;
	}


	public void setEstStatic( boolean estStatic )
	{
		this.estStatic = estStatic;
	}


	public void setVariable( Variable variable )
	{
		if ( variable == null )
			return;
		this.variable = variable;
	}


	public void setVisibilite( char visibilite )
	{
		this.setVisibilite( Visibilite.getConstante( visibilite ) );
	}


	public void setNom( String nom )
	{
		this.variable.setNom( nom );
	}


	public void setType( String type )
	{
		this.variable.setVariable( type );
	}


	public Visibilite getVisibilite()
	{
		return this.visibilite;
	}


	public boolean estStatic()
	{
		return this.estStatic;
	}


	public Variable getVariable()
	{
		return this.variable;
	}


	public String getNom()
	{
		return this.variable.getNom();
	}


	public String getType()
	{
		return this.variable.getType();
	}


	public String toString()
	{
		return this.visibilite.getVisibilite() + " " + this.variable;
	}
}
