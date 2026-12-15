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
import src.metier.Constante;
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

			racine.addContent( elemClasse );
		}

	}


	private Element ecrireClasse( Classe classe )
	{
		if ( classe == null )
		{
			return null;
		}

		Element elemClasse = new Element( "classe" );

		if ( classe.estStatique() )
			elemClasse.setAttribute( "statique", "true" );

		if ( classe.estAbstraite() )
			elemClasse.setAttribute( "abstraite", "true" );
		else if ( classe.estConstante() )
			elemClasse.setAttribute( "constante", "true" );

		Element elemPosition = new Element( "position" );
		elemPosition.addContent( new Element( "x" ).setText( String.valueOf( classe.getPosX() ) ) );
		elemPosition.addContent( new Element( "y" ).setText( String.valueOf( classe.getPosY() ) ) );

		elemClasse.addContent( elemPosition );
		elemClasse.addContent( new Element( "visibilite" ).setText( String.valueOf( classe.getVisibilite().getVisibilite() ) ) );
		elemClasse.addContent( new Element( "declaration" ).setText( classe.getDeclaration().getDeclaration() ) );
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

		if ( attribut.estStatic() )
			elemAttribut.setAttribute( "statique", "true" );

		elemAttribut.addContent( new Element( "visibilite" ).setText( String.valueOf( attribut.getVisibilite().getVisibilite() ) ) );
		elemAttribut.addContent( new Element( "type" ).setText( attribut.getVariable().getType() ) );
		elemAttribut.addContent( new Element( "nomAttribut" ).setText( attribut.getVariable().getNom() ) );

		if ( attribut.getVariable() instanceof Constante constante )
		{
			elemAttribut.setAttribute( "constante", "true" );
			elemAttribut.addContent( new Element( "valeurConstanteEnum" ).setText( constante.getValeur() ) );
		}

		return elemAttribut;

	}


	private Element ecrireConstructeur( Constructeur constructeur )
	{
		Element elemConstructeur = new Element( "constructeur" );

		elemConstructeur.addContent( new Element( "visibilite" ).setText( String.valueOf( constructeur.getVisibilite().getVisibilite() ) ) );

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

		if ( methode.estAbstraite() )
		{
			elemMethode.setAttribute( "abstraite", "true" );
		} else
		{
			if ( methode.estStatique() )
			{
				elemMethode.setAttribute( "statique", "true" );
			}
			if ( methode.estSynchro() )
			{
				elemMethode.setAttribute( "synchronise", "true" );
			}
			if ( methode.estConstante() )
			{
				elemMethode.setAttribute( "constante", "true" );
			}
		}

		elemMethode.addContent( new Element( "visibilite" ).setText( String.valueOf( methode.getVisibilite().getVisibilite() ) ) );
		elemMethode.addContent( new Element( "typeRetour" ).setText( methode.getTypeRetour() ) );
		elemMethode.addContent( new Element( "nomMethode" ).setText( methode.getNom() ) );

		if ( !methode.getLstVariables().isEmpty() )
		{
			Element elemParametres = this.ecrireParametres( methode.getLstVariables() );
			elemMethode.addContent( elemParametres );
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
