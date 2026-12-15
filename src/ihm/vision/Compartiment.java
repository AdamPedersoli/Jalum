package src.ihm.vision;

import javax.swing.JLabel;
import javax.swing.JPanel;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static src.ihm.vision.ConstantesVision.*;


public class Compartiment
{
    private final List<JLabel> lstLbl;
    private final Set<JLabel>  setLignesMasquees;
    private boolean            masque;

    public Compartiment( List<JLabel> lstLbl )
    {
        this.lstLbl            = new ArrayList<JLabel>();
        this.setLignesMasquees = new HashSet<JLabel>();

        if ( lstLbl != null )
            this.lstLbl.addAll( lstLbl );
    }

    public void ajouterLigne( JLabel lbl )
    {
        this.lstLbl.add( lbl );
    }
    
    public JPanel construire( List<Zone> lstZones )
    {
        JPanel panelCompartiment = FabriqueBloc.creerCompartiment();

        Runnable basculerCompartiment = new Runnable()
        {
            public void run() { Compartiment.this.masque = !Compartiment.this.masque; }
        };

        JLabel lblCompartiment = FabriqueBloc.creerPoints( true, this.masque ? TXT_COCHE : TXT_NON_COCHE );
        lstZones.add( new Zone( lblCompartiment, basculerCompartiment ) );
        panelCompartiment.add( FabriqueBloc.creerLigne( null, lblCompartiment ) );

        if ( this.masque )
        {
            JLabel lblReaffComp = FabriqueBloc.creerPoints( false, TXT_REAFFICHER );
            lstZones.add( new Zone( lblReaffComp, basculerCompartiment ) );
            panelCompartiment.add( FabriqueBloc.creerLigne( null, lblReaffComp ) );

            return panelCompartiment;
        }

        for ( final JLabel lbl : this.lstLbl )
        {
            if ( this.setLignesMasquees.contains( lbl ) )
                continue;

            Runnable cacherLigne = new Runnable()
            {
                public void run() { Compartiment.this.setLignesMasquees.add( lbl ); }
            };

            JLabel lblPoints = FabriqueBloc.creerPoints( false, TXT_NON_COCHE );
            lstZones.add( new Zone( lblPoints, cacherLigne ) );
            panelCompartiment.add( FabriqueBloc.creerLigne( lbl, lblPoints ) );
        }

        if ( !this.setLignesMasquees.isEmpty() )
        {
            Runnable reafficherLignes = new Runnable()
            {
                public void run() { Compartiment.this.setLignesMasquees.clear(); }
            };

            JLabel lblReaff = FabriqueBloc.creerPoints( false, TXT_REAFFICHER );
            lstZones.add( new Zone( lblReaff, reafficherLignes ) );
            panelCompartiment.add( FabriqueBloc.creerLigne( null, lblReaff ) );
        }

        return panelCompartiment;
    }
}