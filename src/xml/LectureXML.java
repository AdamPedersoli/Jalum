package src.xml;

import java.util.ArrayList;
import java.util.List;

import java.io.IOException;
import java.io.File;

import org.jdom2.input.SAXBuilder;
import org.jdom2.JDOMException;
import org.jdom2.Element;
import org.jdom2.input.sax.XMLReaders;

import src.metier.ConstanteEnum;
import src.metier.Constructeur;
import src.metier.Declaration;
import src.metier.Visibilite;
import src.metier.Constante;
import src.metier.Attribut;
import src.metier.Variable;
import src.metier.Methode;
import src.metier.Classe;
import src.metier.Projet;

public class LectureXML
{
	private SAXBuilder		sxb;
	private List<Projet>	lstProjets;

	public LectureXML()
	{
		this.lstProjets = new ArrayList<Projet>();
		this.sxb = new SAXBuilder( XMLReaders.DTDVALIDATING );
	}


	public Projet scannerFichier( File path )
	{
		try
		{
			Projet projet = new Projet( path );
			this.scannerClasses( sxb.build( path ).getRootElement(), projet );
			return projet;
		}
		catch (IOException | JDOMException e)
		{
			e.printStackTrace();
		}
		return null;
	}


	private void scannerClasses( Element racine, Projet projet )
	{
		projet.setNom( racine.getChildText( "nomProjet" ) );

		for ( Element elemClasse : racine.getChildren( "classe" ) )
		{
			Classe classe = this.scannerClasse( elemClasse, projet );

			if ( elemClasse.getChild( "heritages" ) != null )
				for ( Element elemHeritage : elemClasse.getChild( "heritages" ).getChildren( "heritage" ) )
					this.scannerHeritage( elemHeritage, classe, projet );

			if ( elemClasse.getChild( "implementations" ) != null )
				for ( Element elemImplementation : elemClasse.getChild( "implementations" ).getChildren( "implementation" ) )
					this.scannerImplementation( elemImplementation, classe, projet );

			if ( elemClasse.getChild( "constantesEnum" ) != null )
				for ( Element elemConstanteEnum : elemClasse.getChild( "constantesEnum" ).getChildren( "constanteEnum" ) )
					classe.addConstanteEnum( this.scannerConstanteEnum( elemConstanteEnum ) );

			if ( elemClasse.getChild( "attributs" ) != null )
				for ( Element elemAttribut : elemClasse.getChild( "attributs" ).getChildren( "attribut" ) )
					classe.addAttribut( this.scannerAttribut( elemAttribut ) );

			if ( elemClasse.getChild( "constructeurs" ) != null )
				for ( Element elemConstructeur : elemClasse.getChild( "constructeurs" ).getChildren( "constructeur" ) )
					classe.addConstructeur( this.scannerConstructeur( elemConstructeur, classe ) );

			if ( elemClasse.getChild( "methodes" ) != null )
				for ( Element elemMethode : elemClasse.getChild( "methodes" ).getChildren( "methode" ) )
					classe.addMethode( this.scannerMethode( elemMethode ) );

			if ( this.existeClasse( classe.getNom(), projet ) == null )
				projet.addClasse( classe );
		}

		this.lstProjets.add( projet );
	}


	private Visibilite scannerVisibilite( Element elem )
	{
		char txtVisibilite = elem.getAttributeValue( "visibilite" ).charAt( 0 );
		for ( Visibilite v : Visibilite.values() )
			if ( v.getVisibilite() == txtVisibilite )
				return v;
		return null;
	}


	private Declaration scannerDeclaration( Element elem )
	{
		String txtDeclaration = "classe";

		if ( elem.getChild( "stereotypes" ) != null )
			for ( Element elemStereotype : elem.getChild( "stereotypes" ).getChildren( "stereotype" ) )
			{
				if ( elemStereotype.getText().equals( "interface" ) )
					txtDeclaration = "interface";
				if ( elemStereotype.getText().equals( "enumeration" ) )
					txtDeclaration = "enum";
			}

		for ( Declaration d : Declaration.values() )
			if ( d.getDeclaration().equals( txtDeclaration ) )
				return d;
		return null;
	}


	private Classe scannerClasse( Element elem, Projet projet )
	{
		if ( elem == null )
			return null;

		int posX = Integer.parseInt( elem.getChild( "position" ).getChildText( "x" ) );
		int posY = Integer.parseInt( elem.getChild( "position" ).getChildText( "y" ) );

		boolean estAbstraite = this.aPropriete( elem, "abstract" );
		boolean estStatique = false;
		boolean estConstante = this.aPropriete( elem, "leaf" );

		Visibilite visibilite = this.scannerVisibilite( elem );
		Declaration declaration = this.scannerDeclaration( elem );

		String nomClasse = elem.getChildText( "nomClasse" );

		Classe c = this.existeClasse( nomClasse, projet );
		if ( c != null )
		{
			c.setClasse( posX, posY, estAbstraite, estStatique, estConstante, visibilite, declaration, nomClasse );
			return c;
		}
		c = new Classe( posX, posY, estAbstraite, estStatique, estConstante, visibilite, declaration, nomClasse );
		projet.addClasse( c );

		return c;
	}


	private void scannerHeritage( Element elem, Classe classe, Projet projet )
	{
		String nomHeritage = elem.getText();
		Classe c = this.existeClasse( nomHeritage, projet );
		if ( c == null )
		{
			c = new Classe();
			c.setNom( nomHeritage );
			projet.addClasse( c );
		}

		classe.addHeritage( c );
	}


	private void scannerImplementation( Element elem, Classe classe, Projet projet )
	{
		String nomImpl = elem.getText();
		Classe c = this.existeClasse( nomImpl, projet );
		if ( c == null )
		{
			c = new Classe();
			c.setNom( nomImpl );
			projet.addClasse( c );
		}

		classe.addImplementation( c );
	}


	private ConstanteEnum scannerConstanteEnum( Element elem )
	{
		String nomConstanteEnum = elem.getChildText( "nomConstanteEnum" );

		ArrayList<String> lstValeursConstanteEnum = new ArrayList<String>();
		if ( elem.getChild( "valeursConstanteEnum" ) != null )
			for ( Element elemValeurConstanteEnum : elem.getChild( "valeursConstanteEnum" ).getChildren( "valeurConstanteEnum" ) )
				lstValeursConstanteEnum.add( elemValeurConstanteEnum.getText() );

		return new ConstanteEnum( nomConstanteEnum, lstValeursConstanteEnum );
	}


	private Attribut scannerAttribut( Element elem )
	{
		boolean estStatique = this.estStatique( elem );

		Visibilite visibilite = this.scannerVisibilite( elem );
		Variable variable = this.scannerVariable( elem, "Attribut" );

		return new Attribut( estStatique, visibilite, variable );
	}


	private Variable scannerVariable( Element elem, String nom )
	{
		String type = elem.getChildText( "type" );
		String nomAttribut = elem.getChildText( "nom" + nom );

		if ( this.aPropriete( elem, "gelé" ) )
		{
			String valeur = elem.getChildText( "valeurConstanteEnum" );
			return new Constante( type, nomAttribut, valeur );
		}

		return new Variable( type, nomAttribut );
	}


	private Constructeur scannerConstructeur( Element elem, Classe classe )
	{
		ArrayList<Variable> lstVariables = new ArrayList<Variable>();
		if ( elem.getChild( "parametres" ) != null )
			lstVariables = this.scannerParametre( elem );

		Visibilite visibilite = this.scannerVisibilite( elem );

		return new Constructeur( classe.getNom(), lstVariables, visibilite );
	}


	private Methode scannerMethode( Element elem )
	{
		boolean estAbstraite = this.aPropriete( elem, "abstract" );
		boolean estStatique = this.estStatique( elem );
		boolean estConstante = this.aPropriete( elem, "leaf" );
		boolean estSynchronise = this.aPropriete( elem, "synchronise" );

		String typeRetour = elem.getChildText( "typeRetour" );
		String nomMethode = elem.getChildText( "nomMethode" );

		ArrayList<Variable> lstVariable = new ArrayList<Variable>();
		if ( elem.getChild( "parametres" ) != null )
			lstVariable = this.scannerParametre( elem );

		Visibilite visibilite = this.scannerVisibilite( elem );

		return new Methode( estStatique, estAbstraite, estConstante, estSynchronise, typeRetour, nomMethode, lstVariable, visibilite );
	}


	private ArrayList<Variable> scannerParametre( Element elem )
	{
		ArrayList<Variable> lstVariables = new ArrayList<Variable>();
		for ( Element elemParametre : elem.getChild( "parametres" ).getChildren( "parametre" ) )
			lstVariables.add( this.scannerVariable( elemParametre, "Parametre" ) );
		return lstVariables;
	}


	private Classe existeClasse( String nomClasse, Projet projet )
	{
		for ( Classe c : projet.getClasses() )
			if ( c.getNom() != null && c.getNom().equals( nomClasse ) )
				return c;
		return null;
	}


	private boolean estStatique( Element elem )
	{
		return "classe".equals( elem.getAttributeValue( "portee" ) );
	}


	private boolean aPropriete( Element elem, String propriete )
	{
		if ( elem.getChild( "proprietes" ) != null )
			for ( Element elemPropriete : elem.getChild( "proprietes" ).getChildren( "propriete" ) )
				if ( elemPropriete.getText().equals( propriete ) )
					return true;
		return false;
	}
}