package src.ihm.configuration.membre;

import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

import src.ihm.StyleOutils;
import src.ihm.configuration.PanelConfigurationAttribut;
import src.ihm.configuration.membre.btnMembre.BtnMembre;
import src.ihm.configuration.membre.panelMembre.PanelMembre;

public class PanelMembres extends JPanel
{
    private PanelMembre panelMembre;
    
    private List<BtnMembre> lstBtnMembre;


    public PanelMembres( PanelMembre panelMembre )
    {
        this.panelMembre = panelMembre;
        this.lstBtnMembre = new ArrayList<BtnMembre>();
        
        StyleOutils.setBackground(this, null);

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    }

    public int  getTaille()
    {
        return this.lstBtnMembre.size();
    }

    public BtnMembre getBtnMembre( int indice )
    {
        return this.lstBtnMembre.get( indice );
    }

    public void addMembre( BtnMembre btnMembre )
    {  
        this.lstBtnMembre.add( btnMembre );

        btnMembre.setPanelMembres( this );        
        
        btnMembre.setBorder( BorderFactory.createEmptyBorder( 2, 0, 2, 0 ) );
        
        this.add( btnMembre );
    
        this.revalidate();
        this.repaint();
    }

    public void setActivBtn( JButton btn )
    {
        for ( BtnMembre btnMembre : this.lstBtnMembre )
            if ( btnMembre.getBtn() == btn )
                btnMembre.btnActif( btnMembre.getActif() );

            else
                btnMembre.btnActif( false );
    }

    public void setPanelConfigurationAttributVisible( BtnMembre btnMembre, PanelConfigurationAttribut panelConfigurationAttribut, boolean estVisible )
    {
        for ( int cpt = 0 ; cpt < this.lstBtnMembre.size() ; cpt++ )
            if ( btnMembre == this.lstBtnMembre.get(cpt) )
            {
                if ( estVisible )
                {
                    this.add( panelConfigurationAttribut, cpt + 1 );
                }
                else
                    this.remove(panelConfigurationAttribut);

                this.revalidate();
                this.repaint();
                return;
            }
    }
}
