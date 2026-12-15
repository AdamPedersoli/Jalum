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
<<<<<<< HEAD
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


	// ---------- //
	// Accesseurs //
	// ---------- //


	public List<String> getProprietes()
	{
		return this.proprietes;
	}


	public List<String> getStereotypes()
	{
		return this.stereotypes;
	}


	// ------------- //
	// Modificateurs //
	// ------------- //


	public void setPortee( Portee portee )
	{
		if ( portee != null )
			this.portee = portee;
	}

	public Portee getPortee()
	{
		return this.portee;
=======
>>>>>>> main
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


<<<<<<< HEAD
	public void setVisibilite( char visibilite )
	{
		this.setVisibilite( Visibilite.getConstante( visibilite ) );
	}

=======
	// ---------- //
	// Accesseurs //
	// ---------- //


	public Portee getPortee()
	{
		return this.portee;
	}


>>>>>>> main
	public Visibilite getVisibilite()
	{
		return this.visibilite;
	}


<<<<<<< HEAD
	public void setVariable( Variable variable )
	{
		if ( variable == null )
			return;
		this.variable = variable;
	}

=======
>>>>>>> main
	public Variable getVariable()
	{
		return this.variable;
	}


<<<<<<< HEAD
	public void setNom( String nom )
	{
		this.variable.setNom( nom );
	}

=======
>>>>>>> main
	public String getNom()
	{
		return this.variable.getNom();
	}


	public void setType( String type )
	{
		this.variable.setParametre( type );
	}

	public String getType()
	{
		return this.variable.getType();
	}


<<<<<<< HEAD
	public void setMultiplicite( String multiplicite )
	{
		this.multiplicite = multiplicite;
	}

=======
>>>>>>> main
	public String getMultiplicite()
	{
		return this.multiplicite;
	}


<<<<<<< HEAD
	public void setValeur( String valeur )
	{
		this.valeur = valeur;
	}

=======
>>>>>>> main
	public String getValeur()
	{
		return this.valeur;
	}


<<<<<<< HEAD
=======
	public List<String> getProprietes()
	{
		return this.proprietes;
	}


	public List<String> getStereotypes()
	{
		return this.stereotypes;
	}


	// ------------- //
	// Modificateurs //
	// ------------- //


	public void setPortee( Portee portee )
	{
		if ( portee != null )
			this.portee = portee;
	}


	public void setVisibilite( Visibilite visibilite )
	{
		if ( visibilite == null )
			return;
		this.visibilite = visibilite;
	}


	public void setVisibilite( char visibilite )
	{
		this.setVisibilite( Visibilite.getConstante( visibilite ) );
	}


	public void setVariable( Variable variable )
	{
		if ( variable == null )
			return;
		this.variable = variable;
	}


	public void setNom( String nom )
	{
		this.variable.setNom( nom );
	}


	public void setType( String type )
	{
		this.variable.setParametre( type );
	}


	public void setMultiplicite( String multiplicite )
	{
		this.multiplicite = multiplicite;
	}


	public void setValeur( String valeur )
	{
		this.valeur = valeur;
	}


>>>>>>> main
	public void addPropriete( String propriete )
	{
		if ( propriete == null || propriete.isBlank() || this.proprietes.contains( propriete ) )
			return;
		this.proprietes.add( propriete );
	}


	public void setPropriete( int idxPropriete, String propriete )
	{
		this.proprietes.set( idxPropriete, propriete );
	}

<<<<<<< HEAD
	public String getProprietes( int idx )
	{
		return this.proprietes.get( idx );
	}

=======
>>>>>>> main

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
		this.stereotypes.set( idxStereotype, stereotype );
	}

<<<<<<< HEAD
	public String getStereotypes( int idx )
	{
		return this.stereotypes.get( idx );
	}

=======
>>>>>>> main

	public void removeStereotype( String stereotype )
	{
		this.stereotypes.remove( stereotype );
	}


	public String toString()
	{
		String res = this.visibilite.getVisibilite() + " " + this.variable;

		if ( this.multiplicite != null && !this.multiplicite.isBlank() && !this.multiplicite.equals( "1" ) )
			res += " [" + this.multiplicite + "]";

		if ( this.valeur != null && !this.valeur.isBlank() )
			res += " = " + this.valeur;

		return res;
	}
}