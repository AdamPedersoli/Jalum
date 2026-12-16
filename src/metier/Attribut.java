package src.metier;

import java.util.ArrayList;
import java.util.List;

public class Attribut
{
	private Portee			portee;
	private Visibilite		visibilite;
	private Variable		variable;

	private String			multiplicite;
	private String			valeur;
	private List<String>	proprietes;
	private List<String>	stereotypes;

	public Attribut()
	{
		this( Portee.INSTANCE, Visibilite.PRIVATE, new Variable(), null, null, new ArrayList<String>(), new ArrayList<String>() );
	}


	public Attribut(Portee portee, Visibilite visibilite, Variable variable)
	{
		this( portee, visibilite, variable, null, null, new ArrayList<String>(), new ArrayList<String>() );
	}


	public Attribut(Portee portee, Visibilite visibilite, Variable variable, String multiplicite, String valeur, List<String> proprietes,
		List<String> stereotypes)
	{
		this.portee			= portee;
		this.visibilite		= visibilite;
		this.variable		= variable;

		this.multiplicite	= multiplicite;
		this.valeur			= valeur;
		this.proprietes		= proprietes;
		this.stereotypes	= stereotypes;
	}


	/*------------*/
	/* Accesseurs */
	/*------------*/
	public Portee getPortee()
	{
		return this.portee;
	}


	public Visibilite getVisibilite()
	{
		return this.visibilite;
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


	public String getMultiplicite()
	{
		return this.multiplicite;
	}


	public String getValeur()
	{
		return this.valeur;
	}


	public List<String> getProprietes()
	{
		return this.proprietes;
	}


	public List<String> getStereotypes()
	{
		return this.stereotypes;
	}


	public boolean estStatique()
	{
		return this.portee == Portee.CLASSE;
	}


	/*---------------*/
	/* Modificateurs */
	/*---------------*/
	public void setPortee( Portee portee )
	{
		if ( portee != null )
			this.portee = portee;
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


	public void setVariable( Variable variable )
	{
		if ( variable != null )
			this.variable = variable;
	}


	public void setNom( String nom )
	{
		this.variable.setNom( nom );
	}


	public void setType( String type )
	{
		this.variable.setType( type );
	}


	public void setMultiplicite( String multiplicite )
	{
		this.multiplicite = multiplicite;
	}


	public void setValeur( String valeur )
	{
		this.valeur = valeur;
	}


	public void addPropriete( String propriete )
	{
		if ( propriete == null || propriete.isBlank() || this.proprietes.contains( propriete ) )
			return;
		this.proprietes.add( propriete );
	}


	public void setPropriete( int idxPropriete, String propriete )
	{
		if ( idxPropriete >= 0 && idxPropriete < this.proprietes.size() )
			this.proprietes.set( idxPropriete, propriete );
	}


	public void removePropriete( String propriete )
	{
		this.proprietes.remove( propriete );
	}


	public void addStereotype( String stereotype )
	{
		if ( stereotype == null || stereotype.isBlank() || this.stereotypes.contains( stereotype ) )
			return;
		this.stereotypes.add( stereotype );
	}


	public void setStereotype( int idxStereotype, String stereotype )
	{
		if ( idxStereotype >= 0 && idxStereotype < this.stereotypes.size() )
			this.stereotypes.set( idxStereotype, stereotype );
	}


	public void removeStereotype( String stereotype )
	{
		this.stereotypes.remove( stereotype );
	}


	public String toString()
	{
		char	symboleVisibilite	= (this.visibilite != null) ? this.visibilite.getVisibilite() : '-';
		String	res					= symboleVisibilite + " " + this.variable;

		if ( this.multiplicite != null && !this.multiplicite.isBlank() && !this.multiplicite.equals( "1" ) )
			res += " [" + this.multiplicite + "]";

		if ( this.valeur != null && !this.valeur.isBlank() )
			res += " = " + this.valeur;

		return res;
	}
}
