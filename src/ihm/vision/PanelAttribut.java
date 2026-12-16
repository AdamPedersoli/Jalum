package src.ihm.vision;

import java.util.List;

/** Compartiment des constantes d'énumération puis des attributs. */
public class PanelAttribut extends Compartiment
{
    private List<String> lstConstantes;
    private List<String> lstAttributs;

    public PanelAttribut( List<String> lstConstantes, List<String> lstAttributs )
    {
        super( Compartiment.creerLibelles( lstConstantes, lstAttributs ) );

        this.lstConstantes = lstConstantes;
        this.lstAttributs  = lstAttributs;
    }

    public List<String> getConstantes() { return this.lstConstantes; }
    public List<String> getAttributs()  { return this.lstAttributs;  }
}