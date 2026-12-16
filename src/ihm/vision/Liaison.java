package src.ihm.vision;

import src.ihm.Relation;

public class Liaison
{
    private Bloc     blocSource;
    private Bloc     blocCible;
    private Relation type;
    private String   multSource;
    private String   multCible;

    public Liaison(Bloc blocSource, Bloc blocCible, Relation type, String multSource, String multCible)
    {
        this.blocSource = blocSource;
        this.blocCible  = blocCible;
        this.type       = type;
        this.multSource = multSource;
        this.multCible  = multCible;
    }

    public Bloc getBlocSource()
    {
        return this.blocSource;
    }

    public Bloc getBlocCible()
    {
        return this.blocCible;
    }

    public Relation getType()
    {
        return this.type;
    }

    public String getMultSource()
    {
        return this.multSource;
    }

    public String getMultCible()
    {
        return this.multCible;
    }
}