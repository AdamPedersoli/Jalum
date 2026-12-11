package src.ihm.configuration.membre.panelMembres;

import src.ihm.configuration.membre.panelMembre.PanelMembre;
import src.ihm.configuration.membre.panelMembre.PanelMethode;

public class PanelMethodes extends PanelMembres
{
    public PanelMethodes(PanelMembre panelMembre)
    {
        super(panelMembre);
    }

    public void setNomMethode( String nomMethode )
    {
        ( ( PanelMethode ) super.panelMembre ).setNomMethode( super.getIdxMembre( this ), nomMethode );
    }

    public void setVisibiliteMethode( char visibilite )
    {
        ( ( PanelMethode ) super.panelMembre ).setVisibiliteMethode( super.getIdxMembre( this ), visibilite );
	}

    public void setEstAbstraiteMethode( boolean estAbstraite )
    {
        ( ( PanelMethode ) super.panelMembre ).setEstAbstraiteMethode( super.getIdxMembre( this ), estAbstraite );
    }

    public void setEstStatiqueMethode( boolean estStatique )
    {
        ( ( PanelMethode ) super.panelMembre ).setEstStatiqueMethode( super.getIdxMembre( this ), estStatique );
    }

    public void setEstConstanteMethode( boolean estConstante )
    {
        ( ( PanelMethode ) super.panelMembre ).setEstConstanteMethode( super.getIdxMembre( this ), estConstante );
    }

    public void setEstSyncroMethode( boolean estSyncro )
    {
        ( ( PanelMethode ) super.panelMembre ).setEstSyncroMethode( super.getIdxMembre( this ), estSyncro );
    }

    public void setTypeRetourMethode( String typeRetour )
    {
        ( ( PanelMethode ) super.panelMembre ).setTypeRetourMethode( super.getIdxMembre( this ), typeRetour );
    }

    // ----------------------------------- //
    // Modification de la classe Parametre //
    // ----------------------------------- //

    public void setNomParametreMethode( int idxParametre, String nomParametre )
    {
        ( ( PanelMethode ) super.panelMembre ).setNomParametreMethode( super.getIdxMembre( this ), idxParametre, nomParametre );
    }

    public void setTypeParametreMethode( int idxParametre, String typeParametre )
    {
        ( ( PanelMethode ) super.panelMembre ).setTypeParametreMethode( super.getIdxMembre( this ), idxParametre, typeParametre );
    }
}
