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


	// -------------------------------- //
	// Modification de la classe Classe //
	// -------------------------------- //


	public void setPosXClasse( int idxClasse, int posX )
	{
		this.getClasse( idxClasse ).setPosX( posX );
	}


	public void setPosYClasse( int idxClasse, int posY )
	{
		this.getClasse( idxClasse ).setPosX( posY );
	}


	public void setidxClasse( int idxClasse, String nom )
	{
		this.getClasse( idxClasse ).setNom( nom );
	}


	public void setDeclarationClasse( int idxClasse, String declaration )
	{
		this.getClasse( idxClasse ).setDeclaration( declaration );
	}


	public void setVisibiliteClasse( int idxClasse, char visibilite )
	{
		this.getClasse( idxClasse ).setVisibilite( visibilite );
	}


	public void setEstAbstraiteClasse( int idxClasse, boolean estAbstraite )
	{
		this.getClasse( idxClasse ).setEstAbstraite( estAbstraite );
	}


	public void setEstStatiqueClasse( int idxClasse, boolean estStatique )
	{
		this.getClasse( idxClasse ).setEstStatique( estStatique );
	}


	public void setEstConstanteClasse( int idxClasse, boolean estConstante )
	{
		this.getClasse( idxClasse ).setEstConstante( estConstante );
	}

	// -------------------------------------- //
	// Modification de la classe Constructeur //
	// -------------------------------------- //


	public void addConstructeur( int idxClasse )
	{
		this.getClasse( idxClasse ).addConstructeur();
	}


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


	public void setNomConstructeur( int idxClasse, int idxConstructeur, String nomConstructeur )
	{
		this.getClasse( idxClasse ).setNomConstructeur( idxConstructeur, nomConstructeur );
	}


	public void setVisibiliteConstructeur( int idxClasse, int idxConstructeur, char visibilite )
	{
		this.getClasse( idxClasse ).setVisibiliteConstructeur( idxConstructeur, visibilite );
	}

	// ---------------------------------- //
	// Modification de la classe Varaible //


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


	public void setEstAbstraiteMethode( int idxClasse, int idxMethode, boolean estAbstraite )
	{
		this.getClasse( idxClasse ).setEstAbstraiteMethode( idxMethode, estAbstraite );
	}


	public void setEstStatiqueMethode( int idxClasse, int idxMethode, boolean estStatique )
	{
		this.getClasse( idxClasse ).setEstStatiqueMethode( idxMethode, estStatique );
	}


	public void setEstConstanteMethode( int idxClasse, int idxMethode, boolean estConstante )
	{
		this.getClasse( idxClasse ).setEstConstanteMethode( idxMethode, estConstante );
	}


	public void setEstSyncroMethode( int idxClasse, int idxMethode, boolean estSyncro )
	{
		this.getClasse( idxClasse ).setEstSyncroMethode( idxMethode, estSyncro );
	}


	public void setTypeRetourMethode( int idxClasse, int idxMethode, String typeRetour )
	{
		this.getClasse( idxClasse ).setTypeRetourMethode( idxMethode, typeRetour );
	}

	// ---------------------------------- //
	// Modification de la classe Parametre //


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


	// ---------------------------------- //
	// Modification de la classe Variable //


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


	public void setEstStatiqueAttribut( int idxClasse, int idxAttribut, boolean estStatique )
	{
		this.getClasse( idxClasse ).setEstStatiqueAttribut( idxAttribut, estStatique );
	}


	public void setNomAttribut( int idxClasse, int idxAttribut, String nomAttribut )
	{
		this.getClasse( idxClasse ).setNomAttribut( idxAttribut, nomAttribut );
	}


	public void setTypeAttribut( int idxClasse, int idxAttribut, String typeAttribut )
	{
		this.getClasse( idxClasse ).setTypeAttribut( idxAttribut, typeAttribut );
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
