package src.metier;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Projet
{
	private String			nom;
	private List<Classe>	lstClasse;
	private File			path;

	public Projet(File path)
	{
		this.lstClasse	= new ArrayList<Classe>();
		this.path		= path;
	}


	public void addClasse( Classe classe )
	{
		if ( classe == null )
			return;
		this.lstClasse.add( classe );
	}


	// ---------- //
	// Accesseurs //
	// ---------- //


	public String getNom()
	{
		return this.nom;
	}


	public List<Classe> getClasses()
	{
		return this.lstClasse;
	}


	private Classe getClasse( int idxClasse )
	{
		return this.lstClasse.get( idxClasse );
	}


	public File getPath()
	{
		return this.path;
	}


	// ------------- //
	// Modificateurs //
	// ------------- //


	public void setNom( String nom )
	{
		this.nom = nom;
	}


	public void setPath( File path )
	{
		this.path = path;
	}


	// -------------------------------- //
	// Modification de la classe Classe //
	// -------------------------------- //


	public void setPosXClasse( int idxClasse, int posX )
	{
		this.getClasse( idxClasse ).setPosX( posX );
	}


	public void setPosYClasse( int idxClasse, int posY )
	{
		this.getClasse( idxClasse ).setPosY( posY );
	}


	public void setNomClasse( int idxClasse, String nom )
	{
		this.getClasse( idxClasse ).setNom( nom );
	}


	public void setVisibiliteClasse( int idxClasse, char visibilite )
	{
		this.getClasse( idxClasse ).setVisibilite( visibilite );
	}


	public void addProprieteClasse( int idxClasse, String propriete )
	{
		this.getClasse( idxClasse ).addPropriete( propriete );
	}


	public void setProprieteClasse( int idxClasse, int idxPropriete, String propriete )
	{
		this.getClasse( idxClasse ).setPropriete( idxPropriete, propriete );
	}


	public void removeProprieteClasse( int idxClasse, String propriete )
	{
		this.getClasse( idxClasse ).removePropriete( propriete );
	}


	public void addStereotypeClasse( int idxClasse, String stereotype )
	{
		this.getClasse( idxClasse ).addStereotype( stereotype );
	}


	public void setStereotypeClasse( int idxClasse, int idxStereotype, String stereotype )
	{
		this.getClasse( idxClasse ).setStereotype( idxStereotype, stereotype );
	}


	public void removeStereotypeClasse( int idxClasse, String stereotype )
	{
		this.getClasse( idxClasse ).removeStereotype( stereotype );
	}


	// -------------------------------------- //
	// Modification de la classe Constructeur //
	// -------------------------------------- //


	public void addConstructeur( int idxClasse )
	{
		this.getClasse( idxClasse ).addConstructeur();
	}


	public void setNomConstructeur( int idxClasse, int idxConstructeur, String nomConstructeur )
	{
		this.getClasse( idxClasse ).setNomConstructeur( idxConstructeur, nomConstructeur );
	}


	public void setVisibiliteConstructeur( int idxClasse, int idxConstructeur, char visibilite )
	{
		this.getClasse( idxClasse ).setVisibiliteConstructeur( idxConstructeur, visibilite );
	}


	// ---------------------------------- //
	// Modification de la classe Parametre //
	// ---------------------------------- //


	public void addParametreConstructeur( int idxClasse, int idxConstructeur )
	{
		this.getClasse( idxClasse ).addParametreConstructeur( idxConstructeur );
	}


	public void setNomParametreConstructeur( int idxClasse, int idxConstructeur, int idxVariable, String nomVariable )
	{
		this.getClasse( idxClasse ).setNomParametreConstructeur( idxConstructeur, idxVariable, nomVariable );
	}


	public void setTypeParametreConstructeur( int idxClasse, int idxConstructeur, int idxVariable, String typeVariable )
	{
		this.getClasse( idxClasse ).setTypeParametreConstructeur( idxConstructeur, idxVariable, typeVariable );
	}


	public void addParametreMethode( int idxClasse, int idxMethode )
	{
		this.getClasse( idxClasse ).addVariableMethode( idxMethode );
	}


	public void setNomParametreMethode( int idxClasse, int idxMethode, int idxVariable, String nomVariable )
	{
		this.getClasse( idxClasse ).setNomParametreMethode( idxMethode, idxVariable, nomVariable );
	}


	public void setTypeParametreMethode( int idxClasse, int idxMethode, int idxVariable, String typeVariable )
	{
		this.getClasse( idxClasse ).setTypeParametreMethode( idxMethode, idxVariable, typeVariable );
	}


	// --------------------------------- //
	// Modification de la classe Methode //
	// --------------------------------- //


	public void addMethode( int idxClasse )
	{
		this.getClasse( idxClasse ).addMethode();
	}


	public void setNomMethode( int idxClasse, int idxMethode, String nomMethode )
	{
		this.getClasse( idxClasse ).setNomMethode( idxMethode, nomMethode );
	}


	public void setVisibiliteMethode( int idxClasse, int idxMethode, char visibilite )
	{
		this.getClasse( idxClasse ).setVisibiliteMethode( idxMethode, visibilite );
	}


	public void setPorteeMethode( int idxClasse, int idxMethode, Portee portee )
	{
		this.getClasse( idxClasse ).setPorteeMethode( idxMethode, portee );
	}


	public void setTypeRetourMethode( int idxClasse, int idxMethode, String typeRetour )
	{
		this.getClasse( idxClasse ).setTypeRetourMethode( idxMethode, typeRetour );
	}


	public void addProprieteMethode( int idxClasse, int idxMethode, String propriete )
	{
		this.getClasse( idxClasse ).addProprieteMethode( idxMethode, propriete );
	}


	public void setProprieteMethode( int idxClasse, int idxMethode, int idxPropriete, String propriete )
	{
		this.getClasse( idxClasse ).setProprieteMethode( idxMethode, idxPropriete, propriete );
	}


	public void removeProprieteMethode( int idxClasse, int idxMethode, String propriete )
	{
		this.getClasse( idxClasse ).removeProprieteMethode( idxMethode, propriete );
	}


	public void addStereotypeMethode( int idxClasse, int idxMethode, String stereotype )
	{
		this.getClasse( idxClasse ).addStereotypeMethode( idxMethode, stereotype );
	}


	public void setStereotypeMethode( int idxClasse, int idxMethode, int idxStereotype, String stereotype )
	{
		this.getClasse( idxClasse ).setStereotypeMethode( idxMethode, idxStereotype, stereotype );
	}


	public void removeStereotypeMethode( int idxClasse, int idxMethode, String stereotype )
	{
		this.getClasse( idxClasse ).removeStereotypeMethode( idxMethode, stereotype );
	}


	// ---------------------------------- //
	// Modification de la classe Variable //
	// ---------------------------------- //


	public void addVariableConstructeur( int idxClasse, int idxConstructeur )
	{
		this.getClasse( idxClasse ).addVariableConstructeur( idxConstructeur );
	}


	public void setNomVariableConstructeur( int idxClasse, int idxConstructeur, int idxVariable, String nomVariable )
	{
		this.getClasse( idxClasse ).setNomVariableConstructeur( idxConstructeur, idxVariable, nomVariable );
	}


	public void setTypeVariableConstructeur( int idxClasse, int idxConstructeur, int idxVariable, String typeVariable )
	{
		this.getClasse( idxClasse ).setTypeVariableConstructeur( idxConstructeur, idxVariable, typeVariable );
	}


	public void addVariableMethode( int idxClasse, int idxMethode )
	{
		this.getClasse( idxClasse ).addVariableMethode( idxMethode );
	}


	public void setNomVariableMethode( int idxClasse, int idxMethode, int idxVariable, String nomVariable )
	{
		this.getClasse( idxClasse ).setNomVariableMethode( idxMethode, idxVariable, nomVariable );
	}


	public void setTypeVariableMethode( int idxClasse, int idxMethode, int idxVariable, String typeVariable )
	{
		this.getClasse( idxClasse ).setTypeVariableMethode( idxMethode, idxVariable, typeVariable );
	}


	// ---------------------------------- //
	// Modification de la classe Attribut //
	// ---------------------------------- //


	public void addAttribut( int idxClasse )
	{
		this.getClasse( idxClasse ).addAttribut();
	}


	public void setVisibiliteAttribut( int idxClasse, int idxAttribut, char visibilite )
	{
		this.getClasse( idxClasse ).setVisibiliteAttribut( idxAttribut, visibilite );
	}


	public void setPorteeAttribut( int idxClasse, int idxAttribut, Portee portee )
	{
		this.getClasse( idxClasse ).setPorteeAttribut( idxAttribut, portee );
	}


	public void setMultipliciteAttribut( int idxClasse, int idxAttribut, String multiplicite )
	{
		this.getClasse( idxClasse ).setMultipliciteAttribut( idxAttribut, multiplicite );
	}


	public void setNomAttribut( int idxClasse, int idxAttribut, String nomAttribut )
	{
		this.getClasse( idxClasse ).setNomAttribut( idxAttribut, nomAttribut );
	}


	public void setTypeAttribut( int idxClasse, int idxAttribut, String typeAttribut )
	{
		this.getClasse( idxClasse ).setTypeAttribut( idxAttribut, typeAttribut );
	}


	public void setValeurAttribut( int idxClasse, int idxAttribut, String valeur )
	{
		this.getClasse( idxClasse ).setValeurAttribut( idxAttribut, valeur );
	}


	public void addProprieteAttribut( int idxClasse, int idxAttribut, String propriete )
	{
		this.getClasse( idxClasse ).addProprieteAttribut( idxAttribut, propriete );
	}


	public void setProprieteAttribut( int idxClasse, int idxAttribut, int idxPropriete, String propriete )
	{
		this.getClasse( idxClasse ).setProprieteAttribut( idxAttribut, idxPropriete, propriete );
	}


	public void removeProprieteAttribut( int idxClasse, int idxAttribut, String propriete )
	{
		this.getClasse( idxClasse ).removeProprieteAttribut( idxAttribut, propriete );
	}


	public void addStereotypeAttribut( int idxClasse, int idxAttribut, String stereotype )
	{
		this.getClasse( idxClasse ).addStereotypeAttribut( idxAttribut, stereotype );
	}


	public void setStereotypeAttribut( int idxClasse, int idxAttribut, int idxStereotype, String stereotype )
	{
		this.getClasse( idxClasse ).setStereotypeAttribut( idxAttribut, idxStereotype, stereotype );
	}


	public void removeStereotypeAttribut( int idxClasse, int idxAttribut, String stereotype )
	{
		this.getClasse( idxClasse ).removeStereotypeAttribut( idxAttribut, stereotype );
	}


	// --------------------------------------- //
	// Modification de la classe ConstanteEnum //
	// --------------------------------------- //


	public void addConstanteEnum( int idxClasse )
	{
		this.getClasse( idxClasse ).addConstanteEnum();
	}


	public void setNomConstanteEnum( int idxClasse, int idxConstante, String nomConstante )
	{
		this.getClasse( idxClasse ).setNomConstanteEnum( idxConstante, nomConstante );
	}


	public void addTypeConstanteEnum( int idxClasse, int idxConstante, String type )
	{
		this.getClasse( idxClasse ).addTypeConstanteEnum( idxConstante, type );
	}


	public void setTypeConstanteEnum( int idxClasse, int idxConstante, int idxType, String type )
	{
		this.getClasse( idxClasse ).setTypeConstanteEnum( idxConstante, idxType, type );
	}


	public void addParametreConstanteEnum( int idxClasse, int idxConstante )
	{
		this.getClasse( idxClasse ).addParametreConstanteEnum( idxConstante );
	}


	public void setNomParametreConstanteEnum( int idxClasse, int idxConstante, int idxParametre, String nomParametre )
	{
		this.getClasse( idxClasse ).setNomParametreConstanteEnum( idxConstante, idxParametre, nomParametre );
	}
}
