package src.metier;

import java.util.List;
import java.io.File;
import java.util.ArrayList;

public class Projet
{
    private String nom;
    private List<Classe> lstClasse;
    private ArrayList<File> lstPath;

    public Projet( File path )
    {  
        this.lstClasse = new ArrayList<Classe>();
        this.lstPath   = new ArrayList<File>();

        this.lstPath.add( path );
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

    public List<Classe> getClasses()
    {
        return this.lstClasse;
    }
    
    private Classe getClasse( String nomClasse )
    {
        for ( Classe c : this.lstClasse )
            if ( c.getNom().equals(nomClasse) )
                return c;
        return null;
    }

    // -------------------------------- //
    // Modification de la classe Classe //
    // -------------------------------- //

    public void setPosXClasse( String nomClasse, int posX )
    {
         this.getClasse( nomClasse ).setPosX(posX);
    }

    public void setPosYClasse( String nomClasse, int posY )
    {
         this.getClasse( nomClasse ).setPosX(posY);
    }

    public void setNomClasse( String nomClasse, String nom )
    {
        this.getClasse( nomClasse ).setNom( nom );
    }

    public void setDeclarationClasse( String nomClasse, String declaration )
	{
		this.getClasse( nomClasse ).setDeclaration( declaration );
	}

    public void setVisibiliteClasse( String nomClasse, char visibilite )
    {
        this.getClasse( nomClasse ).setVisibilite(visibilite);
    }

    public void setEstAbstraiteClasse( String nomClasse, boolean estAbstraite )
    {
        this.getClasse( nomClasse ).setEstAbstraite(estAbstraite);
    }

    public void setEstStatiqueClasse( String nomClasse, boolean estStatique )
    {
        this.getClasse( nomClasse ).setEstStatique(estStatique);
    }

    public void setEstConstanteClasse( String nomClasse, boolean estConstante )
    {
        this.getClasse( nomClasse ).setEstConstante(estConstante);
    }

    // -------------------------------------- //
    // Modification de la classe Constructeur //
    // -------------------------------------- //

    public void addConstructeur( String nomClasse )
    {
        this.getClasse( nomClasse ).addConstructeur();
    }

    public void setNomConstructeur( String nomClasse, int idxConstructeur, String nomConstructeur )
    {
        this.getClasse( nomClasse ).setNomConstructeur( idxConstructeur, nomConstructeur );
    }

    public void setVisibiliteConstructeur( String nomClasse, int idxConstructeur, char visibilite )
    {
        this.getClasse( nomClasse ).setVisibiliteConstructeur( idxConstructeur, visibilite );
    }

    // ---------------------------------- //
    // Modification de la classe Varaible //

    public void addVariableConstructeur( String nomClasse, int idxConstructeur )
    {
       this.getClasse( nomClasse ).addVariableConstructeur( idxConstructeur );
    }

    public void setNomVariableConstructeur( String nomClasse, int idxConstructeur, int idxVariable, String nomVariable )
    {
        this.getClasse( nomClasse ).setNomVariableConstructeur(idxConstructeur, idxVariable, nomVariable);
    }

    public void setTypeVariableConstructeur( String nomClasse, int idxConstructeur, int idxVariable, String typeVariable )
    {
        this.getClasse( nomClasse ).setTypeVariableConstructeur( idxConstructeur, idxVariable, typeVariable );
    }

    // --------------------------------- //
    // Modification de la classe Methode //
    // --------------------------------- //

    public void addMethode( String nomClasse )
    {
        this.getClasse( nomClasse ).addMethode();
    }

    public void setNomMethode( String nomClasse, int idxMethode, String nomMethode )
    {
        this.getClasse( nomClasse ).setNomMethode( idxMethode, nomMethode );
    }

    public void setVisibiliteMethode( String nomClasse, int idxMethode, char visibilite )
    {
        this.getClasse( nomClasse ).setVisibiliteMethode( idxMethode, visibilite );
    }

    public void setEstAbstraiteMethode( String nomClasse, int idxMethode, boolean estAbstraite )
    {
        this.getClasse( nomClasse ).setEstAbstraiteMethode( idxMethode, estAbstraite );
    }

    public void setEstStatiqueMethode( String nomClasse, int idxMethode, boolean estStatique )
    {
        this.getClasse( nomClasse ).setEstStatiqueMethode( idxMethode, estStatique );
    }

    public void setEstConstanteMethode( String nomClasse, int idxMethode, boolean estConstante )
    {
        this.getClasse( nomClasse ).setEstConstanteMethode( idxMethode, estConstante );
    }

    public void setEstSyncroMethode( String nomClasse, int idxMethode, boolean estSyncro )
    {
        this.getClasse( nomClasse ).setEstSyncroMethode( idxMethode, estSyncro );
    }

    public void setTypeRetourMethode( String nomClasse, int idxMethode, String typeRetour )
    {
        this.getClasse( nomClasse ).setTypeRetourMethode( idxMethode, typeRetour );
    }

    // ---------------------------------- //
    // Modification de la classe Variable //

    public void addVariableMethode( String nomClasse, int idxMethode )
    {
        this.getClasse( nomClasse ).addVariableMethode( idxMethode );
    }

    public void setNomVariableMethode( String nomClasse, int idxMethode, int idxVariable, String nomVariable )
    {
        this.getClasse( nomClasse ).setNomVariableMethode( idxMethode, idxVariable, nomVariable );
    }

    public void setTypeVariableMethode( String nomClasse, int idxMethode, int idxVariable, String typeVariable )
    {
        this.getClasse( nomClasse ).setTypeVariableMethode( idxMethode, idxVariable, typeVariable );
    }

    // ---------------------------------- //
    // Modification de la classe Attribut //
    // ---------------------------------- //

    public void addAttribut( String nomClasse )
    {
        this.getClasse( nomClasse ).addAttribut();
    }

    public void setVisibiliteAttribut( String nomClasse, int idxAttribut, char visibilite )
    {
        this.getClasse( nomClasse ).setVisibiliteAttribut( idxAttribut, visibilite );
    }

    public void setEstStatiqueAttribut( String nomClasse, int idxAttribut, boolean estStatique )
    {
        this.getClasse( nomClasse ).setEstStatiqueAttribut( idxAttribut, estStatique );
    }

    public void setNomAttribut( String nomClasse, int idxAttribut, String nomAttribut )
    {
        this.getClasse( nomClasse ).setNomAttribut( idxAttribut, nomAttribut );
    }

    public void setTypeAttribut( String nomClasse, int idxAttribut, String typeAttribut )
    {
        this.getClasse( nomClasse ).setTypeAttribut( idxAttribut, typeAttribut );
    }

    // --------------------------------------- //
    // Modification de la classe ConstanteEnum //
    // --------------------------------------- //

    public void addConstanteEnum( String nomClasse )
    {
        this.getClasse( nomClasse ).addConstanteEnum();
    }

    public void setNomConstanteEnum( String nomClasse, int idxConstante, String nomConstante )
    {
        this.getClasse( nomClasse ).setNomConstanteEnum( idxConstante, nomConstante );
    }

    public void addTypeConstanteEnum( String nomClasse, int idxConstante, String type )
    {
        this.getClasse( nomClasse ).addTypeConstanteEnum( idxConstante, type );
    }

    public void setTypeConstanteEnum( String nomClasse, int idxConstante, int idxType, String type )
    {
        this.getClasse( nomClasse ).setTypeConstanteEnum( idxConstante, idxType, type );
    }
}