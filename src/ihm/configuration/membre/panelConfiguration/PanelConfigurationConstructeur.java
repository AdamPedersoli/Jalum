package src.ihm.configuration.membre.panelConfiguration;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import src.ihm.StyleOutils;
import src.ihm.configuration.choix.PanelChoix;
import src.ihm.configuration.choix.PanelChoixVisibilite;
import src.ihm.configuration.membre.btnMembre.BtnConstructeur;
import src.ihm.configuration.membre.panelMembre.PanelParametreConstructeur;
import src.metier.Visibilite;

public class PanelConfigurationConstructeur extends PanelConfigurationMembre implements ActionListener
{
    private BtnConstructeur       btnConstructeur;

    private JComboBox<PanelChoix> cmbVisibilite;

    public PanelConfigurationConstructeur(BtnConstructeur btnConstructeur)
    {
        this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
        this.btnConstructeur = btnConstructeur;

        StyleOutils.setBackground( this, null );

        ////////////////////////////////

        JPanel panelVisibilite = new JPanel( new BorderLayout() );
        StyleOutils.setBackground( panelVisibilite, null );

        JLabel lblVisibilite = new JLabel( "Déclaration" );

        this.cmbVisibilite = StyleOutils.getCombo();
        this.cmbVisibilite.setRenderer( StyleOutils.getLstCellRend() );

        this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PUBLIC ) );
        this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PRIVATE ) );
        this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PROTECTED ) );
        this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PACKAGE ) );

        ////////////////////////////////

        PanelParametreConstructeur panelConstructeur = new PanelParametreConstructeur( this );

        ////////////////////////////////

        panelVisibilite.add( lblVisibilite, BorderLayout.WEST );
        panelVisibilite.add( this.cmbVisibilite, BorderLayout.EAST );

        this.add( panelVisibilite );
        this.add( panelConstructeur );

        this.cmbVisibilite.addActionListener( this );
    }


    public void actionPerformed( ActionEvent e )
    {
        if ( e.getSource() == this.cmbVisibilite )
            this.btnConstructeur.setVisibiliteConstructeur( ((PanelChoixVisibilite) cmbVisibilite.getSelectedItem()).getVisibilite().getVisibilite() );
    }

    // ----------------------------------- //
    // Modification de la classe Parametre //
    // ----------------------------------- //


    public void addParametreConstructeur()
    {
        this.btnConstructeur.addParametreConstructeur();
    }


    public void setNomParametreConstructeur( int idxParametre, String nomParametre )
    {
        this.btnConstructeur.setNomParametreConstructeur( idxParametre, nomParametre );
    }


    public void setTypeParametreConstructeur( int idxParametre, String typeParametre )
    {
        this.btnConstructeur.setTypeParametreConstructeur( idxParametre, typeParametre );
    }
}
