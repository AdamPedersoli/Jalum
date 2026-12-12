package src.metier;

import java.util.ArrayList;
import java.util.List;

public class Classe
{
	private int					posX;
	private int					posY;

	private boolean				estAbstraite;
	private boolean				estStatique;
	private boolean				estConstante;

	private Visibilite			visibilite;
	private Declaration			declaration;
	private String				nom;

	private List<Classe>		lstHeritages;
	private List<Classe>		lstImplementations;
	private List<Classe>		lstImbrications;

	private List<Constructeur>	lstConstructeur;
	private List<Attribut>		lstAttributs;
	private List<Methode>		lstMethodes;
	private List<ConstanteEnum>	lstConstantesEnum;

	public Classe()
	{
		this( 0, 0, false, false, false, Visibilite.PUBLIC, Declaration.CLASSE, null );
	}


	public Classe(int posX, int posY, boolean estAbstraite, boolean estStatique, boolean estConstante, Visibilite visibilite, Declaration declaration,
		String nom)
	{
		setClasse( posX, posY, estAbstraite, estStatique, estConstante, visibilite, declaration, nom );
	}


	public Classe setClasse( int posX, int posY, boolean estAbstraite, boolean estStatique, boolean estConstante, Visibilite visibilite,
		Declaration declaration, String nom )
	{
		this.posX				= posX;
		this.posY				= posY;

		this.estAbstraite		= estAbstraite;
		this.estStatique		= estStatique;
		this.estConstante		= estConstante;

		this.visibilite			= visibilite;
		this.declaration		= declaration;
		this.nom				= nom;

		this.lstHeritages		= new ArrayList<Classe>();
		this.lstImplementations	= new ArrayList<Classe>();
		this.lstImbrications	= new ArrayList<Classe>();

		this.lstConstructeur	= new ArrayList<Constructeur>();
		this.lstAttributs		= new ArrayList<Attribut>();
		this.lstMethodes		= new ArrayList<Methode>();
		this.lstConstantesEnum	= new ArrayList<ConstanteEnum>();

		return this;
	}

	// ------------------------------ //
	// Cration avec la class LectureXML //
	// ------------------------------ //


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
		this.lstConstructeur.add( constructeur );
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


	// -------------------------------- //
	// Modification de la classe Classe //
	// -------------------------------- //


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


	public void addParametreConstructeur( int idxConstructeur )
	{
		this.lstConstructeur.get( idxConstructeur ).addVariable();
	}


	public void setNomParametreConstructeur( int idxConstructeur, int idxVariable, String nomVariable )
	{
		this.lstConstructeur.get( idxConstructeur ).setNomParametre( idxVariable, nomVariable );
	}


	public void setTypeParametreConstructeur( int idxConstructeur, int idxVariable, String typeVariable )
	{
		this.lstConstructeur.get( idxConstructeur ).setTypeParametre( idxVariable, typeVariable );
	}


	public void setDeclaration( String declaration )
	{
		this.declaration = Declaration.getConstante( declaration );
	}


	public void setVisibilite( char visibilite )
	{
		this.visibilite = Visibilite.getConstante( visibilite );
	}


	public void setEstAbstraite( boolean estAbstraite )
	{
		this.estAbstraite = estAbstraite;
	}


	public void setEstStatique( boolean estStatique )
	{
		this.estStatique = estStatique;
	}


	public void setEstConstante( boolean estConstante )
	{
		this.estConstante = estConstante;
	}


	// ------------------------------ //
	// Accesseurs de la classe Classe //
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


	public Declaration getDeclaration()
	{
		return this.declaration;
	}


	public Visibilite getVisibilite()
	{
		return this.visibilite;
	}


	public boolean estAbstraite()
	{
		return this.estAbstraite;
	}


	public boolean estStatique()
	{
		return this.estStatique;
	}


	public boolean estConstante()
	{
		return this.estConstante;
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


	public List<Constructeur> getLstConstructeur()
	{
		return this.lstConstructeur;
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


	// -------------------------------------- //
	// Modification de la classe Constructeur //
	// -------------------------------------- //


	public void addConstructeur()
	{
		this.lstConstructeur.add( new Constructeur( nom ) );
	}


	public void setNomConstructeur( int idxConstructeur, String nomConstructeur )
	{
		this.lstConstructeur.get( idxConstructeur ).setNom( nomConstructeur );
	}


	public void setVisibiliteConstructeur( int idxConstructeur, char visibilite )
	{
		this.lstConstructeur.get( idxConstructeur ).setVisibilite( visibilite );
	}

	// ---------------------------------- //
	// Modification de la classe Parametre //


	public void addVariableConstructeur( int idxConstructeur )
	{
		this.lstConstructeur.get( idxConstructeur ).addVariable();
	}


	public void setNomVariableConstructeur( int idxConstructeur, int idxVariable, String nomVariable )
	{
		this.lstConstructeur.get( idxConstructeur ).setNomVariable( idxVariable, nomVariable );
	}


	public void setTypeVariableConstructeur( int idxConstructeur, int idxVariable, String typeVariable )
	{
		this.lstConstructeur.get( idxConstructeur ).setTypeVariable( idxVariable, typeVariable );
	}


	public void setNomParametreMethode( int idxMethode, int idxVariable, String nomVariable )
	{
		this.lstMethodes.get( idxMethode ).setNomParametre( idxVariable, nomVariable );
	}


	public void setTypeParametreMethode( int idxMethode, int idxVariable, String typeVariable )
	{
		this.lstMethodes.get( idxMethode ).setTypeParametre( idxVariable, typeVariable );
	}

	// --------------------------------- //
	// Modification de la classe Methode //
	// --------------------------------- //


	public void addMethode()
	{
		this.lstMethodes.add( new Methode() );
	}


	public void setNomMethode( int idxMethode, String nomMethode )
	{
		this.lstMethodes.get( idxMethode ).setNom( nomMethode );
	}


	public void setVisibiliteMethode( int idxMethode, char visibilite )
	{
		this.lstMethodes.get( idxMethode ).setVisibilite( visibilite );
	}


	public void setEstAbstraiteMethode( int idxMethode, boolean estAbstraite )
	{
		this.lstMethodes.get( idxMethode ).setEstAbstraite( estAbstraite );
	}


	public void setEstStatiqueMethode( int idxMethode, boolean estStatique )
	{
		this.lstMethodes.get( idxMethode ).setEstStatique( estStatique );
	}


	public void setEstConstanteMethode( int idxMethode, boolean estConstante )
	{
		this.lstMethodes.get( idxMethode ).setEstConstante( estConstante );
	}


	public void setEstSyncroMethode( int idxMethode, boolean estSynchro )
	{
		this.lstMethodes.get( idxMethode ).setEstSyncro( estSynchro );
	}


	public void setTypeRetourMethode( int idxMethode, String typeRetour )
	{
		this.lstMethodes.get( idxMethode ).setTypeRetour( typeRetour );
	}

	// ---------------------------------- //
	// Modification de la classe Variable //


	public void addVariableMethode( int idxMethode )
	{
		this.lstMethodes.get( idxMethode ).addVariable();
	}


	public void setNomVariableMethode( int idxMethode, int idxVariable, String nomVariable )
	{
		this.lstMethodes.get( idxMethode ).setNomVariable( idxVariable, nomVariable );
	}


	public void setTypeVariableMethode( int idxMethode, int idxVariable, String typeVariable )
	{
		this.lstMethodes.get( idxMethode ).setTypeVariable( idxVariable, typeVariable );
	}

	// ---------------------------------- //
	// Modification de la classe Attribut //
	// ---------------------------------- //


	public void addAttribut()
	{
		this.lstAttributs.add( new Attribut() );
	}


	public void setVisibiliteAttribut( int idxAttribut, char visibilite )
	{
		this.lstAttributs.get( idxAttribut ).setVisibilite( visibilite );
	}


	public void setEstStatiqueAttribut( int idxAttribut, boolean estStatique )
	{
		this.lstAttributs.get( idxAttribut ).setEstStatic( estStatique );
	}


	public void setNomAttribut( int idxAttribut, String nomAttribut )
	{
		this.lstAttributs.get( idxAttribut ).setNom( nomAttribut );
	}


	public void setTypeAttribut( int idxAttribut, String typeAttribut )
	{
		this.lstAttributs.get( idxAttribut ).setType( typeAttribut );
	}

	// --------------------------------------- //
	// Modification de la classe ConstanteEnum //
	// --------------------------------------- //


	public void addConstanteEnum()
	{
		this.addConstanteEnum( new ConstanteEnum() );
	}


	public void setNomConstanteEnum( int idxConstante, String nomConstante )
	{
		this.lstConstantesEnum.get( idxConstante ).setNom( nomConstante );
	}


	public void addTypeConstanteEnum( int idxConstante, String type )
	{
		this.lstConstantesEnum.get( idxConstante ).addType( type );
	}


	public void setTypeConstanteEnum( int idxConstante, int idxType, String type )
	{
		this.lstConstantesEnum.get( idxConstante ).setType( idxType, type );
	}


	public void addParametreConstanteEnum( int idxConstante )
	{
		this.lstConstantesEnum.get( idxConstante ).addParametre();
	}


	public void setNomParametreConstanteEnum( int idxConstante, int idxParametre, String nomParametre )
	{
		this.lstConstantesEnum.get( idxConstante ).setNomParametre( idxParametre, nomParametre );
	}

}
