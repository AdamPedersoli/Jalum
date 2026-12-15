package src.metier;

import java.util.ArrayList;
import java.util.List;

public class ConstanteEnum
{
	private String			nom;
	private List<String>	lstNomVariable;

	public ConstanteEnum()
	{
		this( null, new ArrayList<String>() );
	}


	public ConstanteEnum(String nom, ArrayList<String> lstNomVariable)
	{
		this.nom			= nom;
		this.lstNomVariable	= lstNomVariable;
	}


	public void setNom( String nom )
	{
		if ( nom == null )
			return;
		this.nom = nom;
	}

	public String getNom()
	{
		return this.nom;
	}


	public void addType( String nomVariable )
	{
		if ( nomVariable == null )
			return;
		this.lstNomVariable.add( nomVariable );
	}


	public void setType( int idxType, String type )
	{
		if ( type == null )
			return;
		this.lstNomVariable.set( idxType, type );
	}

	public void addParametre()
	{
		this.lstNomVariable.add( "" );
	}


	public void setNomParametre( int idxParametre, String nomParametre )
	{
		if ( nomParametre == null )
			return;
		this.lstNomVariable.set( idxParametre, nomParametre );
	}


	public String getNom()
	{
		return this.lstNomVariable.get( idxType );
	}


	public void addParametre()
	{
		this.lstNomVariable.add( "" );
	}


	public void setNomParametre( int idxParametre, String nomParametre )
	{
		if ( nomParametre == null )
			return;
		this.lstNomVariable.set( idxParametre, nomParametre );
	}

	public String getNomParametre( int idxParametre )
	{
		return this.lstNomVariable.get( idxParametre );
	}


	public List<String> getLstNomVariable()
	{
		return this.lstNomVariable;
	}


	public String toString()
	{
		if ( this.lstNomVariable.isEmpty() )
			return this.nom;

		String lstNomVariable = "";

		for ( String v : this.lstNomVariable )
			lstNomVariable += v + ", ";

		return this.nom + " ( " + lstNomVariable.substring( 0, lstNomVariable.length() - 2 ) + " )";
	}
}