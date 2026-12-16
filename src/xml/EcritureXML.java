package src.xml;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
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

			if ( !classe.getLstHeritages().isEmpty() )
			{
				Element elemHeritages = new Element( "heritages" );
				for ( Classe classeHerite : classe.getLstHeritages() )
					elemHeritages.addContent( this.ecrireSoustypage( classeHerite, "heritage" ) );

				elemClasse.addContent( elemHeritages );
			}

			if ( !classe.getLstImplementations().isEmpty() )
			{
				Element elemImplements = new Element( "implementations" );
				for ( Classe classeImplemente : classe.getLstImplementations() )
					elemImplements.addContent( this.ecrireSoustypage( classeImplemente, "implementation" ) );

				elemClasse.addContent( elemImplements );
			}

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

			if ( !classe.getLstConstructeur().isEmpty() )
			{
				Element elemConstructeur = new Element( "constructeurs" );

				for ( Constructeur constructeur : classe.getLstConstructeur() )
					elemConstructeur.addContent( this.ecrireConstructeur( constructeur ) );
				elemClasse.addContent( elemConstructeur );
			}

			if ( !classe.getLstMethodes().isEmpty() )
			{
				Element elemMethodes = new Element( "methodes" );
				for ( Methode methode : classe.getLstMethodes() )
					elemMethodes.addContent( this.ecrireMethode( methode ) );

				elemClasse.addContent( elemMethodes );
			}

			if ( classe.getProprietes() != null && !classe.getProprietes().isEmpty() )
			{
				Element elemProprietes = new Element( "proprietes" );
				for ( String propriete : classe.getProprietes() )
					elemProprietes.addContent( new Element( "propriete" ).setText( propriete ) );

				elemClasse.addContent( elemProprietes );
			}

			if ( classe.getStereotypes() != null && !classe.getStereotypes().isEmpty() )
			{
				Element elemStereotypes = new Element( "stereotypes" );
				for ( String stereotype : classe.getStereotypes() )
					elemStereotypes.addContent( new Element( "stereotype" ).setText( stereotype ) );

				elemClasse.addContent( elemStereotypes );
			}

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


	private Element ecrireSoustypage( Classe classe, String type )
	{
		Element elemSoustypage = new Element( type );

		elemSoustypage.setText( classe.getNom() );

		return elemSoustypage;
	}


	private Element ecrireConstanteEnum( ConstanteEnum constante )
	{
		Element elemConstante = new Element( "constanteEnum" );

		elemConstante.addContent( new Element( "nomConstanteEnum" ).setText( constante.getNom() ) );
		if ( !constante.getLstNomVariable().isEmpty() )
		{
			Element elemValeursConstante = new Element( "valeursConstanteEnum" );
			for ( String valeurConstante : constante.getLstNomVariable() )
				elemValeursConstante.addContent( new Element( "valeurConstanteEnum" ).setText( valeurConstante ) );

			elemConstante.addContent( elemValeursConstante );
		}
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

		if ( attribut.getProprietes() != null && !attribut.getProprietes().isEmpty() )
		{
			Element elemProprietes = new Element( "proprietes" );
			for ( String propriete : attribut.getProprietes() )
				elemProprietes.addContent( new Element( "propriete" ).setText( propriete ) );

			elemAttribut.addContent( elemProprietes );
		}

		if ( attribut.getStereotypes() != null && !attribut.getStereotypes().isEmpty() )
		{
			Element elemStereotypes = new Element( "stereotypes" );
			for ( String stereotype : attribut.getStereotypes() )
				elemStereotypes.addContent( new Element( "stereotype" ).setText( stereotype ) );

			elemAttribut.addContent( elemStereotypes );
		}

		return elemAttribut;
	}


	private Element ecrireConstructeur( Constructeur constructeur )
	{
		Element elemConstructeur = new Element( "constructeur" );

		if ( constructeur.getVisibilite() != null )
			elemConstructeur.setAttribute( "visibilite", String.valueOf( constructeur.getVisibilite().getVisibilite() ) );

		if ( !constructeur.getLstVariables().isEmpty() )
		{
			Element elemParametres = this.ecrireParametres( constructeur.getLstVariables() );
			elemConstructeur.addContent( elemParametres );
		}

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

		if ( methode.getLstVariables() != null && !methode.getLstVariables().isEmpty() )
		{
			Element elemParametres = this.ecrireParametres( methode.getLstVariables() );
			elemMethode.addContent( elemParametres );
		}

		if ( methode.getProprietes() != null && !methode.getProprietes().isEmpty() )
		{
			Element elemProprietes = new Element( "proprietes" );
			for ( String propriete : methode.getProprietes() )
				elemProprietes.addContent( new Element( "propriete" ).setText( propriete ) );

			elemMethode.addContent( elemProprietes );
		}

		if ( methode.getStereotypes() != null && !methode.getStereotypes().isEmpty() )
		{
			Element elemStereotypes = new Element( "stereotypes" );
			for ( String stereotype : methode.getStereotypes() )
				elemStereotypes.addContent( new Element( "stereotype" ).setText( stereotype ) );

			elemMethode.addContent( elemStereotypes );
		}

		return elemMethode;
	}


	private Element ecrireParametres( List<Variable> lstVariable )
	{
		Element elemParamatres = new Element( "parametres" );

		for ( Variable variable : lstVariable )
		{
			Element elemParamatre = new Element( "parametre" );

			elemParamatre.addContent( new Element( "type" ).setText( variable.getType() ) );
			elemParamatre.addContent( new Element( "nomParametre" ).setText( variable.getNom() ) );

			elemParamatres.addContent( elemParamatre );
		}

		return elemParamatres;
	}
}
