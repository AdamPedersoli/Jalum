package src;

import java.io.File;

import src.ihm.Frame;
import src.metier.Classe;
import src.metier.Portee;
import src.metier.Projet;
import src.xml.EcritureXML;
import src.xml.LectureXML;

public class Controleur
{
	private Frame		frame;
	private LectureXML	lectureXML;
	private EcritureXML	ecritureXML;
	private Projet		projet;

	public Controleur()
	{
		this.frame = new Frame( this );
		this.lectureXML = new LectureXML();
		this.ecritureXML = new EcritureXML();
		this.projet = new Projet( null );
	}


	public void scannerFichier( File path )
	{
		if ( path.isFile() && path.getName().toLowerCase().endsWith( ".xml" ) )
		{
			this.projet = this.lectureXML.scannerFichier( path );
		}

	}


	public void enregistrer()
	{
		if ( this.projet == null || this.projet.getPath() == null )
			return;

		this.enregistrerSous( this.projet.getPath() );
	}


	public void enregistrerSous( File path )
	{
		if ( this.projet == null || path == null )
			return;

		if ( !path.getName().toLowerCase().endsWith( ".xml" ) )
			path = new File( path.getAbsolutePath() + ".xml" );

		if ( this.ecritureXML.ecrireFichier( this.projet, path ) )
		{
			this.projet.setPath( path );
		}
	}

	// -------------------------------- //
	// Modification de la classe Projet //
	// -------------------------------- //


	public void setNomProjet( String nom )
	{
		this.projet.setNom( nom );
	}

	// -------------------------------- //
	// Modification de la classe Classe //
	// -------------------------------- //


	public void setPosXClasse( int idxClasse, int posX )
	{
		this.projet.setPosXClasse( idxClasse, posX );
	}


	public void setPosYClasse( int idxClasse, int posY )
	{
		this.projet.setPosYClasse( idxClasse, posY );
	}


	public void setNomClasse( int idxClasse, String nom )
	{
		this.projet.setNomClasse( idxClasse, nom );
	}


	public void setVisibiliteClasse( int idxClasse, char visibilite )
	{
		this.projet.setVisibiliteClasse( idxClasse, visibilite );
	}


	public void addProprieteClasse( int idxClasse, String propriete )
	{
		this.projet.addProprieteClasse( idxClasse, propriete );
	}


	public void setProprieteClasse( int idxClasse, int idxPropriete, String propriete )
	{
		this.projet.setProprieteClasse( idxClasse, idxPropriete, propriete );
	}


	public void removeProprieteClasse( int idxClasse, String propriete )
	{
		this.projet.removeProprieteClasse( idxClasse, propriete );
	}


	public void addStereotypeClasse( int idxClasse, String stereotype )
	{
		this.projet.addStereotypeClasse( idxClasse, stereotype );
	}


	public void setStereotypeClasse( int idxClasse, int idxStereotype, String stereotype )
	{
		this.projet.setStereotypeClasse( idxClasse, idxStereotype, stereotype );
	}


	public void removeStereotypeClasse( int idxClasse, String stereotype )
	{
		this.projet.removeStereotypeClasse( idxClasse, stereotype );
	}

	// -------------------------------------- //
	// Modification de la classe Constructeur //
	// -------------------------------------- //


	public void addConstructeur( int idxClasse )
	{
		this.projet.addConstructeur( idxClasse );
	}


	public void setNomConstructeur( int idxClasse, int idxConstructeur, String nomConstructeur )
	{
		this.projet.setNomConstructeur( idxClasse, idxConstructeur, nomConstructeur );
	}


	public void setVisibiliteConstructeur( int idxClasse, int idxConstructeur, char visibilite )
	{
		this.projet.setVisibiliteConstructeur( idxClasse, idxConstructeur, visibilite );
	}

	// ---------------------------------- //
	// Modification de la classe Varaible //


	public void addParametreConstructeur( int idxClasse, int idxConstructeur )
	{
		this.projet.addParametreConstructeur( idxClasse, idxConstructeur );
	}


	public void setNomParametreConstructeur( int idxClasse, int idxConstructeur, int idxParametre, String nomParametre )
	{
		this.projet.setNomParametreConstructeur( idxClasse, idxConstructeur, idxParametre, nomParametre );
	}


	public void setTypeParametreConstructeur( int idxClasse, int idxConstructeur, int idxParametre, String typeParametre )
	{
		this.projet.setTypeParametreConstructeur( idxClasse, idxConstructeur, idxParametre, typeParametre );
	}

	// --------------------------------- //
	// Modification de la classe Methode //
	// --------------------------------- //


	public void addMethode( int idxClasse )
	{
		this.projet.addMethode( idxClasse );
	}


	public void setNomMethode( int idxClasse, int idxMethode, String nomMethode )
	{
		this.projet.setNomMethode( idxClasse, idxMethode, nomMethode );
	}


	public void setVisibiliteMethode( int idxClasse, int idxMethode, char visibilite )
	{
		this.projet.setVisibiliteMethode( idxClasse, idxMethode, visibilite );
	}


	public void setPorteeMethode( int idxClasse, int idxMethode, Portee portee )
	{
		this.projet.setPorteeMethode( idxClasse, idxMethode, portee );
	}


	public void addProprieteMethode( int idxClasse, int idxMethode, String propriete )
	{
		this.projet.addProprieteMethode( idxClasse, idxMethode, propriete );
	}


	public void setProprieteMethode( int idxClasse, int idxMethode, int idxPropriete, String propriete )
	{
		this.projet.setProprieteMethode( idxClasse, idxMethode, idxPropriete, propriete );
	}


	public void removeProprieteMethode( int idxClasse, int idxMethode, String propriete )
	{
		this.projet.removeProprieteMethode( idxClasse, idxMethode, propriete );
	}


	public void addStereotypeMethode( int idxClasse, int idxMethode, String stereotype )
	{
		this.projet.addStereotypeMethode( idxClasse, idxMethode, stereotype );
	}


	public void setStereotypeMethode( int idxClasse, int idxMethode, int idxStereotype, String stereotype )
	{
		this.projet.setStereotypeMethode( idxClasse, idxMethode, idxStereotype, stereotype );
	}


	public void removeStereotypeMethode( int idxClasse, int idxMethode, String stereotype )
	{
		this.projet.removeStereotypeMethode( idxClasse, idxMethode, stereotype );
	}


	public void setTypeRetourMethode( int idxClasse, int idxMethode, String typeRetour )
	{
		this.projet.setTypeRetourMethode( idxClasse, idxMethode, typeRetour );
	}


	// ----------------------------------- //
	// Modification de la classe Parametre //


	public void addParametreMethode( int idxClasse, int idxMethode )
	{
		this.projet.addParametreMethode( idxClasse, idxMethode );
	}


	public void setNomParametreMethode( int idxClasse, int idxMethode, int idxParametre, String nomParametre )
	{
		this.projet.setNomParametreMethode( idxClasse, idxMethode, idxParametre, nomParametre );
	}


	public void setTypeParametreMethode( int idxClasse, int idxMethode, int idxParametre, String typeParametre )
	{
		this.projet.setTypeParametreMethode( idxClasse, idxMethode, idxParametre, typeParametre );
	}


	// ---------------------------------- //
	// Modification de la classe Varaible //


	public void addVariableConstructeur( int idxClasse, int idxConstructeur )
	{
		this.projet.addVariableConstructeur( idxClasse, idxConstructeur );
	}


	public void setNomVariableConstructeur( int idxClasse, int idxConstructeur, int idxVariable, String nomVariable )
	{
		this.projet.setNomVariableConstructeur( idxClasse, idxConstructeur, idxVariable, nomVariable );
	}


	public void setTypeVariableConstructeur( int idxClasse, int idxConstructeur, int idxVariable, String typeVariable )
	{
		this.projet.setTypeVariableConstructeur( idxClasse, idxConstructeur, idxVariable, typeVariable );
	}


	// ---------------------------------- //
	// Modification de la classe Variable //


	public void addVariableMethode( int idxClasse, int idxMethode )
	{
		this.projet.addVariableMethode( idxClasse, idxMethode );
	}


	public void setNomVariableMethode( int idxClasse, int idxMethode, int idxVariable, String nomVariable )
	{
		this.projet.setNomVariableMethode( idxClasse, idxMethode, idxVariable, nomVariable );
	}


	public void setTypeVariableMethode( int idxClasse, int idxMethode, int idxVariable, String typeVariable )
	{
		this.projet.setTypeVariableMethode( idxClasse, idxMethode, idxVariable, typeVariable );
	}

	// ---------------------------------- //
	// Modification de la classe Attribut //
	// ---------------------------------- //


	public void addAttribut( int idxClasse )
	{
		this.projet.addAttribut( idxClasse );
	}


	public void setVisibiliteAttribut( int idxClasse, int idxAttribut, char visibilite )
	{
		this.projet.setVisibiliteAttribut( idxClasse, idxAttribut, visibilite );
	}


	public void setPorteeAttribut( int idxClasse, int idxAttribut, Portee portee )
	{
		this.projet.setPorteeAttribut( idxClasse, idxAttribut, portee );
	}


	public void setMultipliciteAttribut( int idxClasse, int idxAttribut, String multiplicite )
	{
		this.projet.setMultipliciteAttribut( idxClasse, idxAttribut, multiplicite );
	}


	public void setNomAttribut( int idxClasse, int idxAttribut, String nomAttribut )
	{
		this.projet.setNomAttribut( idxClasse, idxAttribut, nomAttribut );
	}


	public void setTypeAttribut( int idxClasse, int idxAttribut, String typeAttribut )
	{
		this.projet.setTypeAttribut( idxClasse, idxAttribut, typeAttribut );
	}


	public void setValeurAttribut( int idxClasse, int idxAttribut, String valeur )
	{
		this.projet.setValeurAttribut( idxClasse, idxAttribut, valeur );
	}


	public void addProprieteAttribut( int idxClasse, int idxAttribut, String propriete )
	{
		this.projet.addProprieteAttribut( idxClasse, idxAttribut, propriete );
	}


	public void setProprieteAttribut( int idxClasse, int idxAttribut, int idxPropriete, String propriete )
	{
		this.projet.setProprieteAttribut( idxClasse, idxAttribut, idxPropriete, propriete );
	}


	public void removeProprieteAttribut( int idxClasse, int idxAttribut, String propriete )
	{
		this.projet.removeProprieteAttribut( idxClasse, idxAttribut, propriete );
	}


	public void addStereotypeAttribut( int idxClasse, int idxAttribut, String stereotype )
	{
		this.projet.addStereotypeAttribut( idxClasse, idxAttribut, stereotype );
	}


	public void setStereotypeAttribut( int idxClasse, int idxAttribut, int idxStereotype, String stereotype )
	{
		this.projet.setStereotypeAttribut( idxClasse, idxAttribut, idxStereotype, stereotype );
	}


	public void removeStereotypeAttribut( int idxClasse, int idxAttribut, String stereotype )
	{
		this.projet.removeStereotypeAttribut( idxClasse, idxAttribut, stereotype );
	}

	// --------------------------------------- //
	// Modification de la classe ConstanteEnum //
	// --------------------------------------- //


	public void addConstanteEnum( int idxClasse )
	{
		this.projet.addConstanteEnum( idxClasse );
	}


	public void setNomConstanteEnum( int idxClasse, int idxConstante, String nomConstante )
	{
		this.projet.setNomConstanteEnum( idxClasse, idxConstante, nomConstante );
	}


	public void addTypeConstanteEnum( int idxClasse, int idxConstante, String type )
	{
		this.projet.addTypeConstanteEnum( idxClasse, idxConstante, type );
	}


	public void setTypeConstanteEnum( int idxClasse, int idxConstante, int idxType, String type )
	{
		this.projet.setTypeConstanteEnum( idxClasse, idxConstante, idxType, type );
	}


	public void addParametreConstanteEnum( int idxClasse, int idxConstante )
	{
		this.projet.addParametreConstanteEnum( idxClasse, idxConstante );
	}


	public void setNomParametreConstanteEnum( int idxClasse, int idxConstante, int idxParametre, String nomParametre )
	{
		this.projet.setNomParametreConstanteEnum( idxClasse, idxConstante, idxParametre, nomParametre );
	}


	public static void main( String[] args )
	{
		new Controleur();
	}
}
