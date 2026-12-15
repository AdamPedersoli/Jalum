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


<<<<<<< HEAD
	// ---------- //
	// Accesseurs //
	// ---------- //
=======
	public void setNom( String nom )
	{
		this.nom = nom;
	}


	public void setPath( File path )
	{
		this.path = path;
	}


	public String getNom()
	{
		return this.nom;
	}
>>>>>>> 9b5d8c21ff5a8245df49d3bfcd152014d43e1810


	public List<Classe> getClasses()
	{
		return this.lstClasse;
	}


	private Classe getClasse( int idxClasse )
	{
		return this.lstClasse.get( idxClasse );
	}


	// ------------- //
	// Modificateurs //
	// ------------- //


	public void setNom( String nom )
	{
		this.nom = nom;
	}

	public String getNom()
	{
		return this.nom;
	}


	public void setPath( File path )
	{
		this.path = path;
	}

	public File getPath()
	{
		return this.path;
	}


	// -------------------------------- //
	// Modification de la classe Classe //
	// -------------------------------- //

	public int getSizeClasse()
	{
		return this.lstClasse.size();
	}

	public void setPosXClasse( int idxClasse, int posX )
	{
		this.getClasse( idxClasse ).setPosX( posX );
	}

	public int getPosXClasse( int idxClasse )
	{
		return this.getClasse( idxClasse ).getPosX();
	}


	public void setPosYClasse( int idxClasse, int posY )
	{
		this.getClasse( idxClasse ).setPosY( posY );
	}

	public int getPosYClasse( int idxClasse )
	{
		return this.getClasse( idxClasse ).getPosY();
	}


	public void setNomClasse( int idxClasse, String nom )
	{
		this.getClasse( idxClasse ).setNom( nom );
	}

	public String getNomClasse( int idxClasse )
	{
		return this.getClasse( idxClasse ).getNom();
	}


	public void setVisibiliteClasse( int idxClasse, char visibilite )
	{
		this.getClasse( idxClasse ).setVisibilite( visibilite );
	}

	public Visibilite getVisibiliteClasse( int idxClasse )
	{
		return this.getClasse( idxClasse ).getVisibilite();
	}


	public void addProprieteClasse( int idxClasse, String propriete )
	{
		this.getClasse( idxClasse ).addPropriete( propriete );
	}


	public void setProprieteClasse( int idxClasse, int idxPropriete, String propriete )
	{
		this.getClasse( idxClasse ).setPropriete( idxPropriete, propriete );
	}

	public String getProprietesClasse( int idxClasse, int idxPropriete )
	{
		return this.getClasse( idxClasse ).getProprietes( idxPropriete );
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

	public String getStereotypesClasse( int idxClasse, int idxStereotype )
	{
		return this.getClasse( idxClasse ).getStereotypes( idxStereotype );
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

	public String getNomConstructeur( int idxClasse, int idxConstructeur )
	{
		return this.getClasse( idxClasse ).getNomConstructeur( idxConstructeur );
	}


	public void setVisibiliteConstructeur( int idxClasse, int idxConstructeur, char visibilite )
	{
		this.getClasse( idxClasse ).setVisibiliteConstructeur( idxConstructeur, visibilite );
	}

	public Visibilite getVisibiliteConstructeur( int idxClasse, int idxConstructeur )
	{
		return this.getClasse( idxClasse ).getVisibiliteConstructeur( idxConstructeur );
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

	public String getNomParametreConstructeur( int idxClasse, int idxConstructeur, int idxVariable )
	{
		return this.getClasse( idxClasse ).getNomParametreConstructeur( idxConstructeur, idxVariable );
	}


	public void setTypeParametreConstructeur( int idxClasse, int idxConstructeur, int idxVariable, String typeVariable )
	{
		this.getClasse( idxClasse ).setTypeParametreConstructeur( idxConstructeur, idxVariable, typeVariable );
	}

	public String getTypeParametreConstructeur( int idxClasse, int idxConstructeur, int idxVariable )
	{
		return this.getClasse( idxClasse ).getTypeParametreConstructeur( idxConstructeur, idxVariable );
	}


	public void addParametreMethode( int idxClasse, int idxMethode )
	{
		this.getClasse( idxClasse ).addVariableMethode( idxMethode );
	}


	public void setNomParametreMethode( int idxClasse, int idxMethode, int idxVariable, String nomVariable )
	{
		this.getClasse( idxClasse ).setNomParametreMethode( idxMethode, idxVariable, nomVariable );
	}

	public String getNomParametreMethode( int idxClasse, int idxMethode, int idxVariable )
	{
		return this.getClasse( idxClasse ).getNomParametreMethode( idxMethode, idxVariable );
	}


	public void setTypeParametreMethode( int idxClasse, int idxMethode, int idxVariable, String typeVariable )
	{
		this.getClasse( idxClasse ).setTypeParametreMethode( idxMethode, idxVariable, typeVariable );
	}

	public String getTypeParametreMethode( int idxClasse, int idxMethode, int idxVariable )
	{
		return this.getClasse( idxClasse ).getTypeParametreMethode( idxMethode, idxVariable );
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

	public String getNomMethode( int idxClasse, int idxMethode )
	{
		return this.getClasse( idxClasse ).getNomMethode( idxMethode );
	}


	public void setVisibiliteMethode( int idxClasse, int idxMethode, char visibilite )
	{
		this.getClasse( idxClasse ).setVisibiliteMethode( idxMethode, visibilite );
	}

	public Visibilite getVisibiliteMethode( int idxClasse, int idxMethode )
	{
		return this.getClasse( idxClasse ).getVisibiliteMethode( idxMethode );
	}


	public void setPorteeMethode( int idxClasse, int idxMethode, Portee portee )
	{
		this.getClasse( idxClasse ).setPorteeMethode( idxMethode, portee );
	}

	public Portee getPorteeMethode( int idxClasse, int idxMethode )
	{
		return this.getClasse( idxClasse ).getPorteeMethode( idxMethode );
	}


	public void setTypeRetourMethode( int idxClasse, int idxMethode, String typeRetour )
	{
		this.getClasse( idxClasse ).setTypeRetourMethode( idxMethode, typeRetour );
	}

	public String getTypeRetourMethode( int idxClasse, int idxMethode )
	{
		return this.getClasse( idxClasse ).getTypeRetourMethode( idxMethode );
	}


	public void addProprieteMethode( int idxClasse, int idxMethode, String propriete )
	{
		this.getClasse( idxClasse ).addProprieteMethode( idxMethode, propriete );
	}


	public void setProprieteMethode( int idxClasse, int idxMethode, int idxPropriete, String propriete )
	{
		this.getClasse( idxClasse ).setProprieteMethode( idxMethode, idxPropriete, propriete );
	}

	public String getProprietesMethode( int idxClasse, int idxMethode, int idxPropriete )
	{
		return this.getClasse( idxClasse ).getProprietesMethode( idxMethode, idxPropriete );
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

	public String getStereotypesMethode( int idxClasse, int idxMethode, int idxStereotype )
	{
		return this.getClasse( idxClasse ).getStereotypesMethode( idxMethode, idxStereotype );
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

	public String getNomVariableConstructeur( int idxClasse, int idxConstructeur, int idxVariable )
	{
		return this.getClasse( idxClasse ).getNomVariableConstructeur( idxConstructeur, idxVariable );
	}


	public void setTypeVariableConstructeur( int idxClasse, int idxConstructeur, int idxVariable, String typeVariable )
	{
		this.getClasse( idxClasse ).setTypeVariableConstructeur( idxConstructeur, idxVariable, typeVariable );
	}

	public String getTypeVariableConstructeur( int idxClasse, int idxConstructeur, int idxVariable )
	{
		return this.getClasse( idxClasse ).getTypeVariableConstructeur( idxConstructeur, idxVariable );
	}


	public void addVariableMethode( int idxClasse, int idxMethode )
	{
		this.getClasse( idxClasse ).addVariableMethode( idxMethode );
	}


	public void setNomVariableMethode( int idxClasse, int idxMethode, int idxVariable, String nomVariable )
	{
		this.getClasse( idxClasse ).setNomVariableMethode( idxMethode, idxVariable, nomVariable );
	}

	public String getNomVariableMethode( int idxClasse, int idxMethode, int idxVariable )
	{
		return this.getClasse( idxClasse ).getNomVariableMethode( idxMethode, idxVariable );
	}


	public void setTypeVariableMethode( int idxClasse, int idxMethode, int idxVariable, String typeVariable )
	{
		this.getClasse( idxClasse ).setTypeVariableMethode( idxMethode, idxVariable, typeVariable );
	}

	public String getTypeVariableMethode( int idxClasse, int idxMethode, int idxVariable )
	{
		return this.getClasse( idxClasse ).getTypeVariableMethode( idxMethode, idxVariable );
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

	public Visibilite getVisibiliteAttribut( int idxClasse, int idxAttribut )
	{
		return this.getClasse( idxClasse ).getVisibiliteAttribut( idxAttribut );
	}


	public void setPorteeAttribut( int idxClasse, int idxAttribut, Portee portee )
	{
		this.getClasse( idxClasse ).setPorteeAttribut( idxAttribut, portee );
	}

	public Portee getPorteeAttribut( int idxClasse, int idxAttribut )
	{
		return this.getClasse( idxClasse ).getPorteeAttribut( idxAttribut );
	}


	public void setMultipliciteAttribut( int idxClasse, int idxAttribut, String multiplicite )
	{
		this.getClasse( idxClasse ).setMultipliciteAttribut( idxAttribut, multiplicite );
	}

	public String getMultipliciteAttribut( int idxClasse, int idxAttribut )
	{
		return this.getClasse( idxClasse ).getMultipliciteAttribut( idxAttribut );
	}


	public void setNomAttribut( int idxClasse, int idxAttribut, String nomAttribut )
	{
		this.getClasse( idxClasse ).setNomAttribut( idxAttribut, nomAttribut );
	}

	public String getNomAttribut( int idxClasse, int idxAttribut )
	{
		return this.getClasse( idxClasse ).getNomAttribut( idxAttribut );
	}


	public void setTypeAttribut( int idxClasse, int idxAttribut, String typeAttribut )
	{
		this.getClasse( idxClasse ).setTypeAttribut( idxAttribut, typeAttribut );
	}

	public String getTypeAttribut( int idxClasse, int idxAttribut )
	{
		return this.getClasse( idxClasse ).getTypeAttribut( idxAttribut );
	}


	public void setValeurAttribut( int idxClasse, int idxAttribut, String valeur )
	{
		this.getClasse( idxClasse ).setValeurAttribut( idxAttribut, valeur );
	}

	public String getValeurAttribut( int idxClasse, int idxAttribut )
	{
		return this.getClasse( idxClasse ).getValeurAttribut( idxAttribut );
	}


	public void addProprieteAttribut( int idxClasse, int idxAttribut, String propriete )
	{
		this.getClasse( idxClasse ).addProprieteAttribut( idxAttribut, propriete );
	}


	public void setProprieteAttribut( int idxClasse, int idxAttribut, int idxPropriete, String propriete )
	{
		this.getClasse( idxClasse ).setProprieteAttribut( idxAttribut, idxPropriete, propriete );
	}

	public String getProprietesAttribut( int idxClasse, int idxAttribut, int idxPropriete )
	{
		return this.getClasse( idxClasse ).getProprietesAttribut( idxAttribut, idxPropriete );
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

	public String getStereotypesAttribut( int idxClasse, int idxAttribut, int idxStereotype )
	{
		return this.getClasse( idxClasse ).getStereotypesAttribut( idxAttribut, idxStereotype );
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

	public String getNomConstanteEnum( int idxClasse, int idxConstante )
	{
		return this.getClasse( idxClasse ).getNomConstanteEnum( idxConstante );
	}


	public void addTypeConstanteEnum( int idxClasse, int idxConstante, String type )
	{
		this.getClasse( idxClasse ).addTypeConstanteEnum( idxConstante, type );
	}


	public void setTypeConstanteEnum( int idxClasse, int idxConstante, int idxType, String type )
	{
		this.getClasse( idxClasse ).setTypeConstanteEnum( idxConstante, idxType, type );
	}

	public String getTypeConstanteEnum( int idxClasse, int idxConstante, int idxType )
	{
		return this.getClasse( idxClasse ).getTypeConstanteEnum( idxConstante, idxType );
	}


	public void addParametreConstanteEnum( int idxClasse, int idxConstante )
	{
		this.getClasse( idxClasse ).addParametreConstanteEnum( idxConstante );
	}


	public void setNomParametreConstanteEnum( int idxClasse, int idxConstante, int idxParametre, String nomParametre )
	{
		this.getClasse( idxClasse ).setNomParametreConstanteEnum( idxConstante, idxParametre, nomParametre );
	}

	public String getNomParametreConstanteEnum( int idxClasse, int idxConstante, int idxParametre )
	{
		return this.getClasse( idxClasse ).getNomParametreConstanteEnum( idxConstante, idxParametre );
	}
}
