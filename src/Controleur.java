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

    public void setPosXClasse( String nomClasse, int posX )
    {
        this.projet.setPosXClasse(nomClasse, posX);
    }

    public void setPosYClasse( String nomClasse, int posY )
    {
        this.projet.setPosYClasse(nomClasse, posY);
    }

	public void setNomClasse( String nomClasse, String nom )
	{
		this.projet.setNomClasse(nomClasse, nom);
	}

	public void setDeclarationClasse( String nomClasse, String declaration )
	{
		this.projet.setDeclarationClasse( nomClasse, declaration );
	}

	public void setVisibiliteClasse( String nomClasse, char visibilite )
	{
		this.projet.setVisibiliteClasse( nomClasse, visibilite );
	}

    public void setEstAbstraiteClasse( String nomClasse, boolean estAbstraite )
    {
        this.projet.setEstAbstraiteClasse( nomClasse, estAbstraite );
    }

    public void setEstStatiqueClasse( String nomClasse, boolean estStatique )
    {
        this.projet.setEstStatiqueClasse( nomClasse, estStatique );
    }

    public void setEstConstanteClasse( String nomClasse, boolean estConstante )
    {
        this.projet.setEstConstanteClasse( nomClasse, estConstante );
    }

    // -------------------------------------- //
    // Modification de la classe Constructeur //
    // -------------------------------------- //

    public void addConstructeur( String nomClasse )
    {
        this.projet.addConstructeur( nomClasse );
    }

    public void setNomConstructeur( String nomClasse, int idxConstructeur, String nomConstructeur )
    {
        this.projet.setNomConstructeur( nomClasse, idxConstructeur, nomConstructeur );
    }

    public void setVisibiliteConstructeur( String nomClasse, int idxConstructeur, char visibilite )
    {
        this.projet.setVisibiliteConstructeur( nomClasse, idxConstructeur, visibilite );
    }

    // ---------------------------------- //
    // Modification de la classe Varaible //

    public void addVariableConstructeur( String nomClasse, int idxConstructeur )
    {
       this.projet.addVariableConstructeur( nomClasse, idxConstructeur );
    }

    public void setNomVariableConstructeur( String nomClasse, int idxConstructeur, int idxVariable, String nomVariable )
    {
        this.projet.setNomVariableConstructeur( nomClasse, idxConstructeur, idxVariable, nomVariable );
    }

    public void setTypeVariableConstructeur( String nomClasse, int idxConstructeur, int idxVariable, String typeVariable )
    {
        this.projet.setTypeVariableConstructeur( nomClasse, idxConstructeur, idxVariable, typeVariable );
    }

	// --------------------------------- //
    // Modification de la classe Methode //
    // --------------------------------- //

    public void addMethode( String nomClasse )
    {
        this.projet.addMethode( nomClasse );
    }

    public void setNomMethode( String nomClasse, int idxMethode, String nomMethode )
    {
        this.projet.setNomMethode( nomClasse, idxMethode, nomMethode );
    }

    public void setVisibiliteMethode( String nomClasse, int idxMethode, char visibilite )
    {
        this.projet.setVisibiliteMethode( nomClasse, idxMethode, visibilite );
	}

    public void setEstAbstraiteMethode( String nomClasse, int idxMethode, boolean estAbstraite )
    {
        this.projet.setEstAbstraiteMethode( nomClasse, idxMethode, estAbstraite );
    }

    public void setEstStatiqueMethode( String nomClasse, int idxMethode, boolean estStatique )
    {
        this.projet.setEstStatiqueMethode( nomClasse, idxMethode, estStatique );
    }

    public void setEstConstanteMethode( String nomClasse, int idxMethode, boolean estConstante )
    {
        this.projet.setEstConstanteMethode( nomClasse, idxMethode, estConstante );
    }

    public void setEstSyncroMethode( String nomClasse, int idxMethode, boolean estSyncro )
    {
        this.projet.setEstSyncroMethode( nomClasse, idxMethode, estSyncro );
    }

    public void setTypeRetourMethode( String nomClasse, int idxMethode, String typeRetour )
    {
        this.projet.setTypeRetourMethode( nomClasse, idxMethode, typeRetour );
    }

    // ---------------------------------- //
    // Modification de la classe Variable //

    public void addVariableMethode( String nomClasse, int idxMethode )
    {
        this.projet.addVariableMethode( nomClasse, idxMethode );
    }

    public void setNomVariableMethode( String nomClasse, int idxMethode, int idxVariable, String nomVariable )
    {
        this.projet.setNomVariableMethode( nomClasse, idxMethode, idxVariable, nomVariable );
    }

    public void setTypeVariableMethode( String nomClasse, int idxMethode, int idxVariable, String typeVariable )
    {
        this.projet.setTypeVariableMethode( nomClasse, idxMethode, idxVariable, typeVariable );
    }

    // ---------------------------------- //
    // Modification de la classe Attribut //
    // ---------------------------------- //

    public void addAttribut( String nomClasse )
    {
        this.projet.addAttribut( nomClasse );
    }

    public void setVisibiliteAttribut( String nomClasse, int idxAttribut, char visibilite )
    {
        this.projet.setVisibiliteAttribut( nomClasse, idxAttribut, visibilite );
    }

    public void setEstStatiqueAttribut( String nomClasse, int idxAttribut, boolean estStatique )
    {
        this.projet.setEstStatiqueAttribut( nomClasse, idxAttribut, estStatique );
    }

    public void setNomAttribut( String nomClasse, int idxAttribut, String nomAttribut )
    {
        this.projet.setNomAttribut( nomClasse, idxAttribut, nomAttribut );
    }

    public void setTypeAttribut( String nomClasse, int idxAttribut, String typeAttribut )
    {
        this.projet.setTypeAttribut( nomClasse, idxAttribut, typeAttribut );
    }

    // --------------------------------------- //
    // Modification de la classe ConstanteEnum //
    // --------------------------------------- //

    public void addConstanteEnum( String nomClasse )
    {
        this.projet.addConstanteEnum( nomClasse );
    }

    public void setNomConstanteEnum( String nomClasse, int idxConstante, String nomConstante )
    {
        this.projet.setNomConstanteEnum( nomClasse, idxConstante, nomConstante );
    }

    public void addTypeConstanteEnum( String nomClasse, int idxConstante, String type )
    {
        this.projet.addTypeConstanteEnum( nomClasse, idxConstante, type );
    }

    public void setTypeConstanteEnum( String nomClasse, int idxConstante, int idxType, String type )
    {
        this.projet.setTypeConstanteEnum( nomClasse, idxConstante, idxType, type );
    }

	public static void main( String[] args )
	{
		new Controleur();
	}
}