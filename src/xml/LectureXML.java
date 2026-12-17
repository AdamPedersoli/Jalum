package src.xml;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.jdom2.Element;
import org.jdom2.JDOMException;
import org.jdom2.input.SAXBuilder;
import org.jdom2.input.sax.XMLReaders;
import org.jdom2.output.XMLOutputter;

import src.metier.Attribut;
import src.metier.Classe;
import src.metier.ConstanteEnum;
import src.metier.Constructeur;
import src.metier.Methode;
import src.metier.Portee;
import src.metier.Projet;
import src.metier.Variable;
import src.metier.Visibilite;

public class LectureXML
{
	private SAXBuilder sxb;

	public LectureXML()
	{
		this.sxb = new SAXBuilder( XMLReaders.DTDVALIDATING );
	}


	public Projet scannerFichier( File path )
	{
		try
		{
			Projet projet = new Projet( path );
			this.scannerClasses( this.sxb.build( path ).getRootElement(), projet );
			return projet;
		} catch (IOException | JDOMException e)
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
	}


	private Classe scannerClasse( Element elem, Projet projet )
	{
		if ( elem == null )
			return null;

		int				posX			= Integer.parseInt( elem.getChild( "position" ).getChildText( "x" ) );
		int				posY			= Integer.parseInt( elem.getChild( "position" ).getChildText( "y" ) );

		Visibilite		visibilite		= this.scannerVisibilite( elem );
		String			nomClasse		= elem.getChildText( "nomClasse" );
		List<String>	lstProprietes	= this.scannerListeTexte( elem, "proprietes", "propriete" );
		List<String>	lstStereotypes	= this.scannerListeTexte( elem, "stereotypes", "stereotype" );

		Classe			c				= this.existeClasse( nomClasse, projet );
		if ( c != null )
		{
			c.setClasse( posX, posY, lstProprietes, visibilite, lstStereotypes, nomClasse );
			return c;
		}

		c = new Classe( posX, posY, lstProprietes, visibilite, lstStereotypes, nomClasse );
		projet.addClasse( c );

		return c;
	}


	private void scannerHeritage( Element elem, Classe classe, Projet projet )
	{
		Classe cible = this.obtenirOuCreerClasse( elem.getText(), projet );
		classe.addHeritage( cible );
	}


	private void scannerImplementation( Element elem, Classe classe, Projet projet )
	{
		Classe cible = this.obtenirOuCreerClasse( elem.getText(), projet );
		classe.addImplementation( cible );
	}


	private Classe obtenirOuCreerClasse( String nomClasse, Projet projet )
	{
		Classe c = this.existeClasse( nomClasse, projet );
		if ( c == null )
		{
			c = new Classe();
			c.setNom( nomClasse );
			projet.addClasse( c );
		}

		return c;
	}


	private ConstanteEnum scannerConstanteEnum( Element elem )
	{
		String			nomConstanteEnum		= elem.getChildText( "nomConstanteEnum" );
		List<String>	lstValeursConstanteEnum	= this.scannerListeTexte( elem, "valeursConstanteEnum", "valeurConstanteEnum" );

		return new ConstanteEnum( nomConstanteEnum, lstValeursConstanteEnum );
	}


	private Attribut scannerAttribut( Element elem )
	{
		Portee			portee			= this.scannerPortee( elem );
		Visibilite		visibilite		= this.scannerVisibilite( elem );
		Variable		variable		= this.scannerVariable( elem, "Attribut" );

		String			multiplicite	= elem.getAttributeValue( "multiplicite" );
		String			valeur			= elem.getChildText( "valeurConstanteEnum" );

		List<String>	lstProprietes	= this.scannerListeTexte( elem, "proprietes", "propriete" );
		List<String>	lstStereotypes	= this.scannerListeTexte( elem, "stereotypes", "stereotype" );

		return new Attribut( portee, visibilite, variable, multiplicite, valeur, lstProprietes, lstStereotypes );
	}


	private Constructeur scannerConstructeur( Element elem, Classe classe )
	{
		List<Variable>	lstVariables	= this.scannerParametres( elem );
		Visibilite		visibilite		= this.scannerVisibilite( elem );

		return new Constructeur( classe.getNom(), lstVariables, visibilite );
	}


	private Methode scannerMethode( Element elem )
	{
		String			nomMethode		= elem.getChildText( "nomMethode" );
		List<Variable>	lstVariables	= this.scannerParametres( elem );
		Visibilite		visibilite		= this.scannerVisibilite( elem );
		Portee			portee			= this.scannerPortee( elem );
		List<String>	lstProprietes	= this.scannerListeTexte( elem, "proprietes", "propriete" );
		List<String>	lstStereotypes	= this.scannerListeTexte( elem, "stereotypes", "stereotype" );
		String			typeRetour		= elem.getChildText( "typeRetour" );

		return new Methode( nomMethode, lstVariables, visibilite, portee, lstProprietes, lstStereotypes, typeRetour );
	}


	private Variable scannerVariable( Element elem, String nom )
	{
		String	type		= elem.getChildText( "type" );
		String	nomVariable	= elem.getChildText( "nom" + nom );

		return new Variable( type, nomVariable );
	}


	private List<Variable> scannerParametres( Element elem )
	{
		List<Variable> lstVariables = new ArrayList<Variable>();

		if ( elem.getChild( "parametres" ) != null )
			for ( Element elemParametre : elem.getChild( "parametres" ).getChildren( "parametre" ) )
				lstVariables.add( this.scannerVariable( elemParametre, "Parametre" ) );

		return lstVariables;
	}


	private List<String> scannerListeTexte( Element parent, String nomConteneur, String nomElement )
	{
		List<String> lstResultat = new ArrayList<String>();

		if ( parent.getChild( nomConteneur ) != null )
			for ( Element elem : parent.getChild( nomConteneur ).getChildren( nomElement ) )
				lstResultat.add( elem.getText() );

		return lstResultat;
	}


	private Visibilite scannerVisibilite( Element elem )
	{
		String txtVisibilite = elem.getAttributeValue( "visibilite" );

		if ( txtVisibilite == null || txtVisibilite.isBlank() )
			return null;

		return Visibilite.getConstante( txtVisibilite.charAt( 0 ) );
	}


	private Portee scannerPortee( Element elem )
	{
		String txtPortee = elem.getAttributeValue( "portee" );

		if ( txtPortee == null || txtPortee.isBlank() )
			return null;

		return Portee.getConstante( txtPortee );
	}


	private Classe existeClasse( String nomClasse, Projet projet )
	{
		for ( Classe c : projet.getClasses() )
			if ( c.getNom() != null && c.getNom().equals( nomClasse ) )
				return c;

		return null;
	}
}