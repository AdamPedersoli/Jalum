package src.xml;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.jdom2.DocType;
import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.output.Format;
import org.jdom2.output.XMLOutputter;

import src.metier.Attribut;
import src.metier.Classe;
import src.metier.ConstanteEnum;
import src.metier.Constructeur;
import src.metier.Methode;
import src.metier.Projet;
import src.metier.Variable;

public class EcritureXML
{
	private XMLOutputter xlo;

	public EcritureXML()
	{
		Format format = Format.getPrettyFormat();
		format.setIndent( "\t" );
		format.setEncoding( "UTF-8" );
		format.setExpandEmptyElements( true );
		this.xlo = new XMLOutputter( format );
	}


	public boolean ecrireFichier( Projet projet, File path )
	{
		Element		racine	= new Element( "projet" );
		Document	doc		= new Document( racine );
		doc.setDocType( new DocType( "projet", "Code.dtd" ) );

		this.ecrireClasses( racine, projet );

		try (FileOutputStream fos = new FileOutputStream( path ))
		{
			this.xlo.output( doc, fos );
			return true;
		} catch (IOException e)
		{
			e.printStackTrace();
			return false;
		}
	}


	private void ecrireClasses( Element racine, Projet projet )
	{
		racine.addContent( new Element( "nomProjet" ).setText( projet.getNom() ) );

		for ( Classe classe : projet.getClasses() )
		{
			Element elemClasse = this.ecrireClasse( classe );

			this.ajouterNomsClasses( elemClasse, "heritages", "heritage", classe.getLstHeritages() );
			this.ajouterNomsClasses( elemClasse, "implementations", "implementation", classe.getLstImplementations() );

			if ( !classe.getLstConstantesEnum().isEmpty() )
			{
				Element elemConstantesEnum = new Element( "constantesEnum" );
				for ( ConstanteEnum constante : classe.getLstConstantesEnum() )
					elemConstantesEnum.addContent( this.ecrireConstanteEnum( constante ) );

				elemClasse.addContent( elemConstantesEnum );
			}

			if ( !classe.getLstAttributs().isEmpty() )
			{
				Element elemAttributs = new Element( "attributs" );
				for ( Attribut attribut : classe.getLstAttributs() )
					elemAttributs.addContent( this.ecrireAttribut( attribut ) );

				elemClasse.addContent( elemAttributs );
			}

			if ( !classe.getLstConstructeurs().isEmpty() )
			{
				Element elemConstructeurs = new Element( "constructeurs" );
				for ( Constructeur constructeur : classe.getLstConstructeurs() )
					elemConstructeurs.addContent( this.ecrireConstructeur( constructeur ) );

				elemClasse.addContent( elemConstructeurs );
			}

			if ( !classe.getLstMethodes().isEmpty() )
			{
				Element elemMethodes = new Element( "methodes" );
				for ( Methode methode : classe.getLstMethodes() )
					elemMethodes.addContent( this.ecrireMethode( methode ) );

				elemClasse.addContent( elemMethodes );
			}

			this.ajouterListeTexte( elemClasse, "proprietes", "propriete", classe.getProprietes() );
			this.ajouterListeTexte( elemClasse, "stereotypes", "stereotype", classe.getStereotypes() );

			racine.addContent( elemClasse );
		}
	}


	private Element ecrireClasse( Classe classe )
	{
		Element elemClasse = new Element( "classe" );

		if ( classe.getVisibilite() != null )
			elemClasse.setAttribute( "visibilite", String.valueOf( classe.getVisibilite().getVisibilite() ) );

		Element elemPosition = new Element( "position" );
		elemPosition.addContent( new Element( "x" ).setText( String.valueOf( classe.getPosX() ) ) );
		elemPosition.addContent( new Element( "y" ).setText( String.valueOf( classe.getPosY() ) ) );
		elemClasse.addContent( elemPosition );

		elemClasse.addContent( new Element( "nomClasse" ).setText( classe.getNom() ) );

		return elemClasse;
	}


	private Element ecrireConstanteEnum( ConstanteEnum constante )
	{
		Element elemConstante = new Element( "constanteEnum" );

		elemConstante.addContent( new Element( "nomConstanteEnum" ).setText( constante.getNom() ) );
		this.ajouterListeTexte( elemConstante, "valeursConstanteEnum", "valeurConstanteEnum", constante.getLstParametres() );

		return elemConstante;
	}


	private Element ecrireAttribut( Attribut attribut )
	{
		Element elemAttribut = new Element( "attribut" );

		if ( attribut.getVisibilite() != null )
			elemAttribut.setAttribute( "visibilite", String.valueOf( attribut.getVisibilite().getVisibilite() ) );

		if ( attribut.getPortee() != null )
			elemAttribut.setAttribute( "portee", attribut.getPortee().getPortee() );

		if ( attribut.getMultiplicite() != null && !attribut.getMultiplicite().isBlank() )
			elemAttribut.setAttribute( "multiplicite", attribut.getMultiplicite() );

		elemAttribut.addContent( new Element( "type" ).setText( attribut.getType() ) );
		elemAttribut.addContent( new Element( "nomAttribut" ).setText( attribut.getNom() ) );

		if ( attribut.getValeur() != null && !attribut.getValeur().isBlank() )
			elemAttribut.addContent( new Element( "valeurConstanteEnum" ).setText( attribut.getValeur() ) );

		this.ajouterListeTexte( elemAttribut, "proprietes", "propriete", attribut.getProprietes() );
		this.ajouterListeTexte( elemAttribut, "stereotypes", "stereotype", attribut.getStereotypes() );

		return elemAttribut;
	}


	private Element ecrireConstructeur( Constructeur constructeur )
	{
		Element elemConstructeur = new Element( "constructeur" );

		if ( constructeur.getVisibilite() != null )
			elemConstructeur.setAttribute( "visibilite", String.valueOf( constructeur.getVisibilite().getVisibilite() ) );

		this.ajouterParametres( elemConstructeur, constructeur.getLstParametres() );

		return elemConstructeur;
	}


	private Element ecrireMethode( Methode methode )
	{
		Element elemMethode = new Element( "methode" );

		if ( methode.getVisibilite() != null )
			elemMethode.setAttribute( "visibilite", String.valueOf( methode.getVisibilite().getVisibilite() ) );

		if ( methode.getPortee() != null )
			elemMethode.setAttribute( "portee", methode.getPortee().getPortee() );

		elemMethode.addContent( new Element( "typeRetour" ).setText( methode.getTypeRetour() ) );
		elemMethode.addContent( new Element( "nomMethode" ).setText( methode.getNom() ) );

		this.ajouterParametres( elemMethode, methode.getLstParametres() );
		this.ajouterListeTexte( elemMethode, "proprietes", "propriete", methode.getProprietes() );
		this.ajouterListeTexte( elemMethode, "stereotypes", "stereotype", methode.getStereotypes() );

		return elemMethode;
	}


	private void ajouterParametres( Element parent, List<Variable> lstVariables )
	{
		if ( lstVariables == null || lstVariables.isEmpty() )
			return;

		Element elemParametres = new Element( "parametres" );

		for ( Variable variable : lstVariables )
		{
			Element elemParametre = new Element( "parametre" );

			elemParametre.addContent( new Element( "type" ).setText( variable.getType() ) );
			elemParametre.addContent( new Element( "nomParametre" ).setText( variable.getNom() ) );

			elemParametres.addContent( elemParametre );
		}

		parent.addContent( elemParametres );
	}


	private void ajouterListeTexte( Element parent, String nomConteneur, String nomElement, List<String> valeurs )
	{
		if ( valeurs == null || valeurs.isEmpty() )
			return;

		Element elemConteneur = new Element( nomConteneur );

		for ( String valeur : valeurs )
			elemConteneur.addContent( new Element( nomElement ).setText( valeur ) );

		parent.addContent( elemConteneur );
	}


	private void ajouterNomsClasses( Element parent, String nomConteneur, String nomElement, List<Classe> lstClasses )
	{
		if ( lstClasses == null || lstClasses.isEmpty() )
			return;

		List<String> noms = new ArrayList<String>();
		for ( Classe c : lstClasses )
			noms.add( c.getNom() );

		this.ajouterListeTexte( parent, nomConteneur, nomElement, noms );
	}
}
