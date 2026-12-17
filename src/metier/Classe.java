package src.metier;

import java.util.ArrayList;
import java.util.List;

public class Classe
{
	private int					posX;
	private int					posY;

	private Visibilite			visibilite;
	private String				nom;

	private List<String>		proprietes;
	private List<String>		stereotypes;

	private List<Classe>		lstHeritages;
	private List<Classe>		lstImplementations;
	private List<Classe>		lstImbrications;

	private List<Constructeur>	lstConstructeurs;
	private List<Attribut>		lstAttributs;
	private List<Methode>		lstMethodes;
	private List<ConstanteEnum>	lstConstantesEnum;

	public Classe()
	{
		this( 0, 0, new ArrayList<String>(), Visibilite.PUBLIC, new ArrayList<String>(), null );
	}


	public Classe(int posX, int posY, List<String> proprietes, Visibilite visibilite, List<String> stereotypes, String nom)
	{
		this.setClasse( posX, posY, proprietes, visibilite, stereotypes, nom );
	}


	public Classe setClasse( int posX, int posY, List<String> proprietes, Visibilite visibilite, List<String> stereotypes, String nom )
	{
		this.posX				= posX;
		this.posY				= posY;

		this.proprietes			= proprietes;
		this.visibilite			= visibilite;
		this.stereotypes		= stereotypes;
		this.nom				= nom;

		this.lstHeritages		= new ArrayList<Classe>();
		this.lstImplementations	= new ArrayList<Classe>();
		this.lstImbrications	= new ArrayList<Classe>();

		this.lstConstructeurs	= new ArrayList<Constructeur>();
		this.lstAttributs		= new ArrayList<Attribut>();
		this.lstMethodes		= new ArrayList<Methode>();
		this.lstConstantesEnum	= new ArrayList<ConstanteEnum>();

		return this;
	}


	/*------------------*/
	/* Ajouts d'éléments */
	/*------------------*/
	public void addPropriete( String propriete )
	{
		if ( propriete == null || propriete.isBlank() || this.proprietes.contains( propriete ) )
			return;
		this.proprietes.add( propriete );
	}


	public void addStereotype( String stereotype )
	{
		if ( stereotype == null || stereotype.isBlank() || this.stereotypes.contains( stereotype ) )
			return;
		this.stereotypes.add( stereotype );
	}


	public void addHeritage( Classe classe )
	{
		if ( classe == null || this.lstHeritages.contains( classe ) )
			return;
		this.lstHeritages.add( classe );
	}


	public void addImplementation( Classe classe )
	{
		if ( classe == null || this.lstImplementations.contains( classe ) )
			return;
		this.lstImplementations.add( classe );
	}


	public void addImbrication( Classe classe )
	{
		if ( classe == null || this.lstImbrications.contains( classe ) )
			return;
		this.lstImbrications.add( classe );
	}


	public void addAttribut( Attribut attribut )
	{
		if ( attribut == null || this.lstAttributs.contains( attribut ) )
			return;
		this.lstAttributs.add( attribut );
	}


	public void addConstructeur( Constructeur constructeur )
	{
		if ( constructeur == null )
			return;
		this.lstConstructeurs.add( constructeur );
	}


	public void addMethode( Methode methode )
	{
		if ( methode == null || this.lstMethodes.contains( methode ) )
			return;
		this.lstMethodes.add( methode );
	}


	public void addConstanteEnum( ConstanteEnum constanteEnum )
	{
		if ( constanteEnum == null || this.lstConstantesEnum.contains( constanteEnum ) )
			return;
		this.lstConstantesEnum.add( constanteEnum );
	}


	/*----------------------------*/
	/* Modification de la Classe */
	/*----------------------------*/
	public void setPosX( int posX )
	{
		this.posX = posX;
	}


	public void setPosY( int posY )
	{
		this.posY = posY;
	}


	public void setNom( String nom )
	{
		this.nom = nom;
	}


	public void setVisibilite( char visibilite )
	{
		this.visibilite = Visibilite.getConstante( visibilite );
	}


	public void setPropriete( int idxPropriete, String propriete )
	{
		if ( idxPropriete >= 0 && idxPropriete < this.proprietes.size() )
			this.proprietes.set( idxPropriete, propriete );
	}


	public void removePropriete( String propriete )
	{
		this.proprietes.remove( propriete );
	}


	public void setStereotype( int idxStereotype, String stereotype )
	{
		if ( idxStereotype >= 0 && idxStereotype < this.stereotypes.size() )
			this.stereotypes.set( idxStereotype, stereotype );
	}


	public void removeStereotype( String stereotype )
	{
		this.stereotypes.remove( stereotype );
	}


	/*------------*/
	/* Accesseurs */
	/*------------*/
	public int getPosX()
	{
		return this.posX;
	}


	public int getPosY()
	{
		return this.posY;
	}


	public String getNom()
	{
		return this.nom;
	}


	public Visibilite getVisibilite()
	{
		return this.visibilite;
	}


	public List<String> getProprietes()
	{
		return this.proprietes;
	}


	public List<String> getStereotypes()
	{
		return this.stereotypes;
	}


	public boolean estAbstraite()
	{
		return this.proprietes != null && this.proprietes.contains( "abstract" );
	}


	public String getStereotypePrincipal()
	{
		if ( this.stereotypes != null && !this.stereotypes.isEmpty() )
			return this.stereotypes.get( 0 );

		return null;
	}


	public List<Classe> getLstHeritages()
	{
		return this.lstHeritages;
	}


	public List<Classe> getLstImplementations()
	{
		return this.lstImplementations;
	}


	public List<Classe> getLstImbrications()
	{
		return this.lstImbrications;
	}


	public List<Constructeur> getLstConstructeurs()
	{
		return this.lstConstructeurs;
	}


	public List<Attribut> getLstAttributs()
	{
		return this.lstAttributs;
	}


	public List<Methode> getLstMethodes()
	{
		return this.lstMethodes;
	}


	public List<ConstanteEnum> getLstConstantesEnum()
	{
		return this.lstConstantesEnum;
	}


	/*-------------------------------*/
	/* Modification des Constructeurs */
	/*-------------------------------*/
	public void addConstructeur()
	{
		this.lstConstructeurs.add( new Constructeur( this.nom ) );
	}

	public void removeConstructeur( int idx )
	{
		this.lstConstructeurs.remove(idx);
	}

	public void setNomConstructeur( int idxConstructeur, String nomConstructeur )
	{
		this.lstConstructeurs.get( idxConstructeur ).setNom( nomConstructeur );
	}


	public void setVisibiliteConstructeur( int idxConstructeur, char visibilite )
	{
		this.lstConstructeurs.get( idxConstructeur ).setVisibilite( visibilite );
	}


	public void addParametreConstructeur( int idxConstructeur )
	{
		this.lstConstructeurs.get( idxConstructeur ).addParametre();
	}

	public void removeParametreConstructeur( int idxConstructeur, int idxParametre )
	{
		this.lstConstructeurs.get(idxConstructeur).removeParametre(idxParametre);
	}

	public void setNomParametreConstructeur( int idxConstructeur, int idxParametre, String nomParametre )
	{
		this.lstConstructeurs.get( idxConstructeur ).setNomParametre( idxParametre, nomParametre );
	}


	public void setTypeParametreConstructeur( int idxConstructeur, int idxParametre, String typeParametre )
	{
		this.lstConstructeurs.get( idxConstructeur ).setTypeParametre( idxParametre, typeParametre );
	}


	/*---------------------------*/
	/* Modification des Méthodes */
	/*---------------------------*/
	public void addMethode()
	{
		this.lstMethodes.add( new Methode() );
	}

	public void removeMethode( int idx )
	{
		this.lstMethodes.remove(idx);
	}


	public void setNomMethode( int idxMethode, String nomMethode )
	{
		this.lstMethodes.get( idxMethode ).setNom( nomMethode );
	}


	public void setVisibiliteMethode( int idxMethode, char visibilite )
	{
		this.lstMethodes.get( idxMethode ).setVisibilite( visibilite );
	}


	public void setPorteeMethode( int idxMethode, Portee portee )
	{
		this.lstMethodes.get( idxMethode ).setPortee( portee );
	}


	public void setTypeRetourMethode( int idxMethode, String typeRetour )
	{
		this.lstMethodes.get( idxMethode ).setTypeRetour( typeRetour );
	}


	public void addParametreMethode( int idxMethode )
	{
		this.lstMethodes.get( idxMethode ).addParametre();
	}

	public void removeParametreMethode( int idxMethode, int idxParametre )
	{
		this.lstMethodes.get(idxMethode).removeParametre(idxParametre);
	}


	public void setNomParametreMethode( int idxMethode, int idxParametre, String nomParametre )
	{
		this.lstMethodes.get( idxMethode ).setNomParametre( idxParametre, nomParametre );
	}


	public void setTypeParametreMethode( int idxMethode, int idxParametre, String typeParametre )
	{
		this.lstMethodes.get( idxMethode ).setTypeParametre( idxParametre, typeParametre );
	}


	public void addProprieteMethode( int idxMethode, String propriete )
	{
		this.lstMethodes.get( idxMethode ).addPropriete( propriete );
	}


	public void setProprieteMethode( int idxMethode, int idxPropriete, String propriete )
	{
		this.lstMethodes.get( idxMethode ).setPropriete( idxPropriete, propriete );
	}


	public void removeProprieteMethode( int idxMethode, String propriete )
	{
		this.lstMethodes.get( idxMethode ).removePropriete( propriete );
	}


	public void addStereotypeMethode( int idxMethode, String stereotype )
	{
		this.lstMethodes.get( idxMethode ).addStereotype( stereotype );
	}


	public void setStereotypeMethode( int idxMethode, int idxStereotype, String stereotype )
	{
		this.lstMethodes.get( idxMethode ).setStereotype( idxStereotype, stereotype );
	}


	public void removeStereotypeMethode( int idxMethode, String stereotype )
	{
		this.lstMethodes.get( idxMethode ).removeStereotype( stereotype );
	}


	/*----------------------------*/
	/* Modification des Attributs */
	/*----------------------------*/
	public void addAttribut()
	{
		this.lstAttributs.add( new Attribut() );
	}

	public void removeAttribut( int idxAttribut )
	{
		this.lstAttributs.remove( idxAttribut );
	}

	public void setVisibiliteAttribut( int idxAttribut, char visibilite )
	{
		this.lstAttributs.get( idxAttribut ).setVisibilite( visibilite );
	}


	public void setPorteeAttribut( int idxAttribut, Portee portee )
	{
		this.lstAttributs.get( idxAttribut ).setPortee( portee );
	}


	public void setMultipliciteAttribut( int idxAttribut, String multiplicite )
	{
		this.lstAttributs.get( idxAttribut ).setMultiplicite( multiplicite );
	}


	public void setNomAttribut( int idxAttribut, String nomAttribut )
	{
		this.lstAttributs.get( idxAttribut ).setNom( nomAttribut );
	}


	public void setTypeAttribut( int idxAttribut, String typeAttribut )
	{
		this.lstAttributs.get( idxAttribut ).setType( typeAttribut );
	}


	public void setValeurAttribut( int idxAttribut, String valeur )
	{
		this.lstAttributs.get( idxAttribut ).setValeur( valeur );
	}


	public void addProprieteAttribut( int idxAttribut, String propriete )
	{
		this.lstAttributs.get( idxAttribut ).addPropriete( propriete );
	}


	public void setProprieteAttribut( int idxAttribut, int idxPropriete, String propriete )
	{
		this.lstAttributs.get( idxAttribut ).setPropriete( idxPropriete, propriete );
	}


	public void removeProprieteAttribut( int idxAttribut, String propriete )
	{
		this.lstAttributs.get( idxAttribut ).removePropriete( propriete );
	}


	public void addStereotypeAttribut( int idxAttribut, String stereotype )
	{
		this.lstAttributs.get( idxAttribut ).addStereotype( stereotype );
	}


	public void setStereotypeAttribut( int idxAttribut, int idxStereotype, String stereotype )
	{
		this.lstAttributs.get( idxAttribut ).setStereotype( idxStereotype, stereotype );
	}


	public void removeStereotypeAttribut( int idxAttribut, String stereotype )
	{
		this.lstAttributs.get( idxAttribut ).removeStereotype( stereotype );
	}


	/*----------------------------------*/
	/* Modification des ConstantesEnum */
	/*----------------------------------*/
	public void addConstanteEnum()
	{
		this.addConstanteEnum( new ConstanteEnum() );
	}

	public void removeConstanteEnum( int idx )
	{
		this.lstConstantesEnum.remove( idx );
	}

	public void setNomConstanteEnum( int idxConstante, String nomConstante )
	{
		this.lstConstantesEnum.get( idxConstante ).setNom( nomConstante );
	}


	public void addParametreConstanteEnum( int idxConstante )
	{
		this.lstConstantesEnum.get( idxConstante ).addParametre();
	}

	public void removeParametreConstanteEnum( int idxConstante, int idxParametre )
	{
		this.lstConstantesEnum.get(idxConstante).removeParametre( idxParametre );
	}

	public void setNomParametreConstanteEnum( int idxConstante, int idxParametre, String nomParametre )
	{
		this.lstConstantesEnum.get( idxConstante ).setNomParametre( idxParametre, nomParametre );
	}
}