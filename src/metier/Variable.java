package src.metier;

public class Variable
{
    private String type;
    private String nom;

    public Variable()
    {
        this( null, null );
    }


    public Variable(String type, String nom)
    {
        this.type = type;
        this.nom  = nom;
    }


    public void setType( String type )
    {
        if ( type == null )
            return;
        this.type = type;
    }


    public void setNom( String nom )
    {
        if ( nom == null )
            return;
        this.nom = nom;
    }


    public String getType()
    {
        return this.type;
    }


    public String getNom()
    {
        return this.nom;
    }


    public String toString()
    {
        String nomAffiche  = (this.nom != null) ? this.nom : "";
        String typeAffiche = (this.type != null) ? this.type : "";

        return nomAffiche + " : " + typeAffiche;
    }
}
