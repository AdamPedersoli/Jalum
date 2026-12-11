package src.metier;

import java.util.ArrayList;
import java.util.List;

public class ConstanteEnum
{
    private String nom;
    private List<String> lstNomVariable;

    public ConstanteEnum()
    {
        this( null, new ArrayList<String>() );
    }

    public ConstanteEnum( String nom, ArrayList<String> lstNomVariable)
    {
        this.nom  = nom;
        this.lstNomVariable = lstNomVariable;
    }

    public void setNom( String nom )
    {
        if ( nom == null )
            return;
        this.nom = nom;
    }

    public String toString()
    {
        String lstNomVariable = "";

        for ( String v : this.lstNomVariable )
            lstNomVariable += v + ", ";

        return this.nom + " ( " + lstNomVariable.substring(0, lstNomVariable.length() - 2) + " )";
    }
}
 