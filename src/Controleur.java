package src;

import java.io.File;
import src.ihm.Frame;
import src.metier.Projet;
import src.xml.GestionC;

public class Controleur
{
	private Frame		frame;
	private GestionC	gestC;
	private Projet      projet;

	public Controleur()
	{
		this.frame = new Frame( this );
		this.gestC = new GestionC();
	}

	public void scannerFichier( File path )
	{
		this.projet = this.gestC.scannerFichier( path );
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
        this.projet.setPosXClasse(idxClasse, posX);
    }

    public void setPosYClasse( int idxClasse, int posY )
    {
        this.projet.setPosYClasse(idxClasse, posY);
    }

	public void setNomClasse( int idxClasse, String nom )
	{
		this.projet.setNomClasse(idxClasse, nom);
	}

	public void setDeclarationClasse( int idxClasse, String declaration )
	{
		this.projet.setDeclarationClasse( idxClasse, declaration );
	}

	public void setVisibiliteClasse( int idxClasse, char visibilite )
	{
		this.projet.setVisibiliteClasse( idxClasse, visibilite );
	}

    public void setEstAbstraiteClasse( int idxClasse, boolean estAbstraite )
    {
        this.projet.setEstAbstraiteClasse( idxClasse, estAbstraite );
    }

    public void setEstStatiqueClasse( int idxClasse, boolean estStatique )
    {
        this.projet.setEstStatiqueClasse( idxClasse, estStatique );
    }

    public void setEstConstanteClasse( int idxClasse, boolean estConstante )
    {
        this.projet.setEstConstanteClasse( idxClasse, estConstante );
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

    public void setEstAbstraiteMethode( int idxClasse, int idxMethode, boolean estAbstraite )
    {
        this.projet.setEstAbstraiteMethode( idxClasse, idxMethode, estAbstraite );
    }

    public void setEstStatiqueMethode( int idxClasse, int idxMethode, boolean estStatique )
    {
        this.projet.setEstStatiqueMethode( idxClasse, idxMethode, estStatique );
    }

    public void setEstConstanteMethode( int idxClasse, int idxMethode, boolean estConstante )
    {
        this.projet.setEstConstanteMethode( idxClasse, idxMethode, estConstante );
    }

    public void setEstSyncroMethode( int idxClasse, int idxMethode, boolean estSyncro )
    {
        this.projet.setEstSyncroMethode( idxClasse, idxMethode, estSyncro );
    }

    public void setTypeRetourMethode( int idxClasse, int idxMethode, String typeRetour )
    {
        this.projet.setTypeRetourMethode( idxClasse, idxMethode, typeRetour );
    }

    // ---------------------------------- //
    // Modification de la classe Variable //

    public void addVariableMethode( int idxClasse, int idxMethode )
    {
        this.projet.addVariableMethode( idxClasse, idxMethode );
    }

    public void setNomParametreMethode( int idxClasse, int idxMethode, int idxVariable, String nomVariable )
    {
        this.projet.setNomParametreMethode( idxClasse, idxMethode, idxVariable, nomVariable );
    }

    public void setTypeParametreMethode( int idxClasse, int idxMethode, int idxVariable, String typeVariable )
    {
        this.projet.setTypeParametreMethode( idxClasse, idxMethode, idxVariable, typeVariable );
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

    public void setEstStatiqueAttribut( int idxClasse, int idxAttribut, boolean estStatique )
    {
        this.projet.setEstStatiqueAttribut( idxClasse, idxAttribut, estStatique );
    }

    public void setNomAttribut( int idxClasse, int idxAttribut, String nomAttribut )
    {
        this.projet.setNomAttribut( idxClasse, idxAttribut, nomAttribut );
    }

    public void setTypeAttribut( int idxClasse, int idxAttribut, String typeAttribut )
    {
        this.projet.setTypeAttribut( idxClasse, idxAttribut, typeAttribut );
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

	public static void main( String[] args )
	{
		new Controleur();
	}
}