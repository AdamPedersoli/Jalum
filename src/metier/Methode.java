package src.metier;

import java.util.ArrayList;
import java.util.List;

public class Methode extends MembreClasse
{
	private Portee			portee;
	private List<String>	proprietes;
	private List<String>	stereotypes;

	private String			typeRetour;

	public Methode()
	{
		this( null, new ArrayList<Variable>(), Visibilite.PUBLIC, Portee.INSTANCE, new ArrayList<String>(), new ArrayList<String>(), null );
	}


	public Methode(String nom, List<Variable> lstParametres, Visibilite visibilite, Portee portee, List<String> proprietes, List<String> stereotypes,
		String typeRetour)
	{
		super( nom, lstParametres, visibilite );

		this.portee			= portee;
		this.proprietes		= proprietes;
		this.stereotypes	= stereotypes;

		this.typeRetour		= typeRetour;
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
	}


	public void setTypeRetour( String typeRetour )
	{
		this.typeRetour = typeRetour;
	}


	public List<String> getProprietes()
	{
		return this.proprietes;
	}


	public List<String> getStereotypes()
	{
		return this.stereotypes;
	}


	public String getTypeRetour()
	{
		return this.typeRetour;
	}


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

	public String getProprietes( int idx )
	{
		return this.proprietes.get( idx );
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
		return super.toString() + " : " + this.typeRetour;
	}
}