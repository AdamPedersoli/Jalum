package src.metier;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Methode extends MembreClasse
{
	private Portee			portee;
	private List<String>	proprietes;
	private List<String>	stereotypes;
	private String			typeRetour;

	public Methode()
	{
		this( null, new ArrayList<Variable>(), Visibilite.PUBLIC, Portee.INSTANCE,
			new ArrayList<String>(), new ArrayList<String>(), null );
	}

	public Methode( String nom, List<Variable> lstParametres, Visibilite visibilite, Portee portee,
		List<String> proprietes, List<String> stereotypes, String typeRetour )
	{
		super( nom, lstParametres, visibilite );

		this.portee      = ( portee != null ) ? portee : Portee.INSTANCE;
		this.proprietes  = ( proprietes != null ) ? new ArrayList<>( proprietes ) : new ArrayList<>();
		this.stereotypes = ( stereotypes != null ) ? new ArrayList<>( stereotypes ) : new ArrayList<>();
		this.typeRetour  = typeRetour;
	}

	// ---------- //
	// Accesseurs //
	// ---------- //

	public Portee getPortee()
	{
		return this.portee;
	}

	public List<String> getProprietes()
	{
		return Collections.unmodifiableList( this.proprietes );
	}

	public String getPropriete( int idx )
	{
		return this.proprietes.get( idx );
	}

	public List<String> getStereotypes()
	{
		return Collections.unmodifiableList( this.stereotypes );
	}

	public String getStereotype( int idx )
	{
		return this.stereotypes.get( idx );
	}

	public String getTypeRetour()
	{
		return this.typeRetour;
	}

	// ------------- //
	// Modificateurs //
	// ------------- //

	public void setPortee( Portee portee )
	{
		if ( portee != null )
			this.portee = portee;
	}

	public void setTypeRetour( String typeRetour )
	{
		this.typeRetour = typeRetour;
	}

	public void addPropriete( String propriete )
	{
		if ( propriete == null || propriete.isBlank() || this.proprietes.contains( propriete ) )
			return;
		this.proprietes.add( propriete );
	}

	public void setPropriete( int idxPropriete, String propriete )
	{
		if ( propriete == null || propriete.isBlank() )
			return;
		if ( idxPropriete < 0 || idxPropriete >= this.proprietes.size() )
			return;
		if ( !this.proprietes.get( idxPropriete ).equals( propriete ) && this.proprietes.contains( propriete ) )
			return;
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
		if ( stereotype == null || stereotype.isBlank() )
			return;
		if ( idxStereotype < 0 || idxStereotype >= this.stereotypes.size() )
			return;
		if ( !this.stereotypes.get( idxStereotype ).equals( stereotype ) && this.stereotypes.contains( stereotype ) )
			return;
		this.stereotypes.set( idxStereotype, stereotype );
	}

	public void removeStereotype( String stereotype )
	{
		this.stereotypes.remove( stereotype );
	}

	@Override
	public String toString()
	{
		return super.toString() + " : " + this.typeRetour;
	}
}