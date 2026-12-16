package src.ihm.vision;

import java.util.List;

/** Compartiment des constructeurs puis des méthodes. */
public class PanelMethode extends Compartiment
{
    private boolean      estAbstraite;
    private List<String> lstConstructeurs;
    private List<String> lstMethodes;

    public PanelMethode( List<String> lstConstructeurs, List<String> lstMethodes )
    {
        super( Compartiment.creerLibelles( lstConstructeurs, lstMethodes ) );

        this.lstConstructeurs = lstConstructeurs;
        this.lstMethodes      = lstMethodes;
    }

    public List<String> getConstructeurs() { return this.lstConstructeurs; }
    public List<String> getMethodes()      { return this.lstMethodes;      }
}