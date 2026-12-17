package src.metier;

import java.util.ArrayList;
import java.util.List;

public class ConstanteEnum
{
	private String			nom;
	private List<String>	lstParametres;

	public ConstanteEnum()
	{
		this( null, new ArrayList<String>() );
	}


	public ConstanteEnum(String nom, List<String> lstParametres)
	{
		this.nom			= nom;
		this.lstParametres	= lstParametres;
	}


	public void setNom( String nom )
	{
		if ( nom == null )
			return;
		this.nom = nom;
	}


	public void addParametre()
	{
		this.lstParametres.add( "" );
	}


	public void addParametre( String nomParametre )
	{
		if ( nomParametre == null )
			return;
		this.lstParametres.add( nomParametre );
	}

	public void removeParametre( int idxParametre )
	{
		this.lstParametres.remove(idxParametre);
	}


	public void setNomParametre( int idxParametre, String nomParametre )
	{
		if ( nomParametre == null )
			return;
		if ( idxParametre >= 0 && idxParametre < this.lstParametres.size() )
			this.lstParametres.set( idxParametre, nomParametre );
	}


	public String getNom()
	{
		return this.nom;
	}


	public List<String> getLstParametres()
	{
		return this.lstParametres;
	}


	public String toString()
	{
		String nomAffiche = (this.nom != null) ? this.nom : "";

		if ( this.lstParametres.isEmpty() )
			return nomAffiche;

		String params = "";

		for ( String v : this.lstParametres )
			params += v + ", ";

		return nomAffiche + " ( " + params.substring( 0, params.length() - 2 ) + " )";
	}
}