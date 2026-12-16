package src.metier;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Projet
{
	private String			nom;
	private List<Classe>	lstClasses;
	private File			path;

	public Projet(File path)
	{
		this.lstClasses	= new ArrayList<Classe>();
		this.path		= path;
	}


	public void addClasse( Classe classe )
	{
		if ( classe == null )
			return;
		this.lstClasses.add( classe );
	}


	/*------------*/
	/* Accesseurs */
	/*------------*/
	public String getNom()
	{
		return this.nom;
	}


	public List<Classe> getClasses()
	{
		return this.lstClasses;
	}


	public int getNbClasses()
	{
		return this.lstClasses.size();
	}


	public Classe getClasse( int idxClasse )
	{
		if ( idxClasse < 0 || idxClasse >= this.lstClasses.size() )
			return null;

		return this.lstClasses.get( idxClasse );
	}


	public int getIndexClasse( Classe classe )
	{
		return this.lstClasses.indexOf( classe );
	}


	public File getPath()
	{
		return this.path;
	}


	/*---------------*/
	/* Modificateurs */
	/*---------------*/
	public void setNom( String nom )
	{
		this.nom = nom;
	}


	public void setPath( File path )
	{
		this.path = path;
	}
}
