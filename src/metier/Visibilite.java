package src.metier;

public enum Visibilite
{
        PRIVATE('-'),
        PUBLIC('+'),
        PROTECTED('#'),
        PACKAGE('~');

    private final char visibilite;

    private Visibilite(char visibilite)
    {
        this.visibilite = visibilite;
    }


    public char getVisibilite()
    {
        return this.visibilite;
    }


    public static Visibilite getConstante( char nom )
    {
        for ( Visibilite visibilite : values() )
        {
            if ( visibilite.getVisibilite() == nom )
                return visibilite;
        }

        return null;
    }
}
