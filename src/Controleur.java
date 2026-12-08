package src;

import src.ihm.Frame;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import src.xml.GestionC;
import src.metier.Attribut;
import src.metier.Classe;
import src.metier.Constante;
import src.metier.ConstanteEnum;
import src.metier.Constructeur;
import src.metier.Declaration;
import src.metier.MembreClasse;
import src.metier.Methode;
import src.metier.Projet;
import src.metier.Variable;
import src.metier.Visibilite;

public class Controleur
{
    private Frame    frame;
    private GestionC gestC;
    private Projet   projet;

    public Controleur()
    {
        this.gestC = new GestionC();
        this.frame = new Frame( this );
    }

    public void scannerFichier(File path)
    {
        Projet nouveau = this.gestC.scannerFichier(path);

        if ( nouveau != null )
        {
            this.projet = nouveau;
            this.frame.viderVision();
            for(int i=0; i < this.getNbClasses(); i++)
            {
                this.frame.addClasse(this.getNomClasse(i),
                                     this.getStereotype(i),
                                     this.estAbstraite(i),
                                     this.getConstantesEnum(i),
                                     this.getConstructeurs(i),
                                     this.getAttributs(i),
                                     this.getMethodes(i));
            }
        }
    }

    public boolean aProjet()
    {
        return this.projet != null;
    }

    public int getNbClasses()
    {
        return this.getClasses().size();
    }

    public String getNomClasse( int i )
    {
        return this.getClasses().get( i ).getNom();
    }

    public String getStereotype( int i )
    {
        Declaration decl = this.getClasses().get( i ).getDeclaration();

        if ( decl == Declaration.INTERFACE   ) return "interface";
        if ( decl == Declaration.ENUMERATION ) return "enumeration";
        return "";
    }

    public boolean estAbstraite( int i )
    {
        return this.getClasses().get( i ).estAbstraite();
    }

    public List<String> getConstantesEnum( int i )
    {
        List<String> lst = new ArrayList<String>();

        for ( ConstanteEnum ce : this.getClasses().get( i ).getConstantesEnum() )
        {
            String txt = String.valueOf( ce.getNom() );
            if ( ce.getValeurs() != null && ! ce.getValeurs().isEmpty() )
                txt += "( " + String.join( ", ", ce.getValeurs() ) + " )";
            lst.add( txt );
        }
        return lst;
    }

    public List<String> getAttributs( int i )
    {
        List<String> lst = new ArrayList<String>();

        for ( Attribut a : this.getClasses().get( i ).getAttributs() )
        {
            Variable v = a.getVariable();
            if ( v == null )
            {
                lst.add( Controleur.symbole( a.getVisibilite() ) + "?" );
                continue;
            }

            String txt = Controleur.symbole( a.getVisibilite() ) + v.getNom();
            if ( v.getType() != null )
                txt += " : " + v.getType();
            if ( v instanceof Constante && ( (Constante) v ).getValeur() != null )
                txt += " = " + ( (Constante) v ).getValeur();
            lst.add( txt );
        }
        return lst;
    }

    public boolean estAttributStatique( int i, int j )
    {
        return this.getClasses().get( i ).getAttributs().get( j ).estStatic();
    }

    public List<String> getConstructeurs( int i )
    {
        List<String> lst = new ArrayList<String>();

        for ( Constructeur k : this.getClasses().get( i ).getConstructeurs() )
            lst.add( Controleur.symbole( k.getVisibilite() ) + k.getNom() + "(" + Controleur.params( k ) + ")" );
        return lst;
    }

    public List<String> getMethodes( int i )
    {
        List<String> lst = new ArrayList<String>();

        for ( Methode m : this.getClasses().get( i ).getMethodes() )
        {
            String txt = Controleur.symbole( m.getVisibilite() ) + m.getNom() + "(" + Controleur.params( m ) + ")";
            if ( m.getTypeRetour() != null && ! m.getTypeRetour().isEmpty() )
                txt += " : " + m.getTypeRetour();
            lst.add( txt );
        }
        return lst;
    }

    public boolean estMethodeStatique( int i, int j )
    {
        return this.getClasses().get( i ).getMethodes().get( j ).estStatique();
    }

    public boolean estMethodeAbstraite( int i, int j )
    {
        return this.getClasses().get( i ).getMethodes().get( j ).estAbstraite();
    }

    private List<Classe> getClasses()
    {
        List<Classe> lst = new ArrayList<Classe>();

        if ( this.projet != null )
            for ( Classe c : this.projet.getClasses() )
                if ( c != null && c.getNom() != null )
                    lst.add( c );
        return lst;
    }

    private static String symbole( Visibilite v )
    {
        return v == null ? "~ " : v.getVisibilite() + " ";
    }

    private static String params( MembreClasse m )
    {
        List<String> lst = new ArrayList<String>();

        if ( m.getParametres() != null )
            for ( Variable p : m.getParametres() )
                lst.add( p.getNom() + " : " + p.getType() );
        return String.join( ", ", lst );
    }

    public static void main( String[] args )
    {
        new Controleur();
    }
}