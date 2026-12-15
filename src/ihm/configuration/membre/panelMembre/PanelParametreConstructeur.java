package src.ihm.configuration.membre.panelMembre;

import java.awt.event.ActionEvent;

import src.ihm.StyleOutils;
import src.ihm.configuration.membre.btnTitre.BtnTitreParametre;
import src.ihm.configuration.membre.panelConfiguration.PanelConfigurationConstructeur;
import src.ihm.configuration.membre.panelMembres.PanelParametresConstructeur;

public class PanelParametreConstructeur extends PanelMembre
{
    private PanelConfigurationConstructeur panelConfigurationConstructeur;

    public PanelParametreConstructeur(PanelConfigurationConstructeur panelConfigurationConstructeur)
    {
        super( null );
        this.setPanelMembres( new PanelParametresConstructeur( this ) );

        this.panelConfigurationConstructeur = panelConfigurationConstructeur;

        this.btnTitreMembre                 = new BtnTitreParametre();

        StyleOutils.removeStyleBtn( this.btnTitreMembre );
        this.btnAddMembre.setText( "+ Ajouter un paramètre" );

        this.add( this.btnTitreMembre, 0 );

        this.btnTitreMembre.addActionListener( this );

        this.setAttributsVisible( false );
    }


    @Override
    public void actionPerformed( ActionEvent e )
    {
        if ( e.getSource() == this.btnAddMembre )
        {
            ((PanelParametresConstructeur) super.panelMembres).addPanelConfigurationParametre();
            this.panelConfigurationConstructeur.addParametreConstructeur();

            this.setAttributsVisible( true );
        } else if ( e.getSource() == this.btnTitreMembre )
        {
            this.setAttributsVisible( !this.estActif );
        }
    }


    @Override
    public void setAttributsVisible( boolean estVisible )
    {
        this.estActif = estVisible;

        if ( estVisible )
        {
            if ( this.spMembres.getParent() != this )
                this.add( this.spMembres, 1 );

            super.setHauteur( 150 );

            this.btnTitreMembre.setIconFlecheBas();
        } else
        {
            this.remove( this.spMembres );

            super.setHauteur( 70 );

            this.btnTitreMembre.setIconFlecheGauche();
        }

        this.setAlignmentX( CENTER_ALIGNMENT );

        this.revalidate();
        this.repaint();
    }


    public void setNomParametreConstructeur( int idxParametre, String nomParametre )
    {
        this.panelConfigurationConstructeur.setNomParametreConstructeur( idxParametre, nomParametre );
    }


    public void setTypeParametreConstructeur( int idxParametre, String nomParametre )
    {
        this.panelConfigurationConstructeur.setTypeParametreConstructeur( idxParametre, nomParametre );
    }
}
