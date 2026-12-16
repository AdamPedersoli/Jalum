package src.ihm.vision;

import static src.ihm.vision.ConstantesVision.TXT_COCHE;
import static src.ihm.vision.ConstantesVision.TXT_NON_COCHE;
import static src.ihm.vision.ConstantesVision.TXT_REAFFICHER;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class Compartiment extends JPanel
{
	private List<JLabel>	lstLbl;
	private List<JLabel>	lstLignesMasquees;
	private boolean			masque;

	public Compartiment(List<JLabel> lstLbl)
	{
		this.lstLbl = new ArrayList<JLabel>();
		this.lstLignesMasquees = new ArrayList<JLabel>();

		if ( lstLbl != null )
			this.lstLbl.addAll( lstLbl );
	}


	/** Transforme deux listes de textes en libellés (utilisé par PanelAttribut et PanelMethode). */
	protected static List<JLabel> creerLibelles( List<String> lstPremiere, List<String> lstSeconde )
	{
		List<JLabel> lstLbl = new ArrayList<JLabel>();

		if ( lstPremiere != null )
			for ( String s : lstPremiere )
				lstLbl.add( FabriqueBloc.creerLibelle( s ) );

		if ( lstSeconde != null )
			for ( String s : lstSeconde )
				lstLbl.add( FabriqueBloc.creerLibelle( s ) );

		return lstLbl;
	}


	public void ajouterLigne( JLabel lbl )
	{
		this.lstLbl.add( lbl );
	}


	public JPanel construire( List<Zone> lstZones )
	{
		JPanel panelCompartiment = FabriqueBloc.creerCompartiment();

		Runnable basculerCompartiment = new ActionBasculerCompartiment();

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

		for ( JLabel lbl : this.lstLbl )
		{
			if ( this.lstLignesMasquees.contains( lbl ) )
				continue;

			Runnable cacherLigne = new ActionCacherLigne( lbl );

			JLabel lblPoints = FabriqueBloc.creerPoints( false, TXT_NON_COCHE );
			lstZones.add( new Zone( lblPoints, cacherLigne ) );
			panelCompartiment.add( FabriqueBloc.creerLigne( lbl, lblPoints ) );
		}

		if ( !this.lstLignesMasquees.isEmpty() )
		{
			Runnable reafficherLignes = new ActionReafficherLignes();

			JLabel lblReaff = FabriqueBloc.creerPoints( false, TXT_REAFFICHER );
			lstZones.add( new Zone( lblReaff, reafficherLignes ) );
			panelCompartiment.add( FabriqueBloc.creerLigne( null, lblReaff ) );
		}

		return panelCompartiment;
	}


	/*-----------------------------------*/
	/* Classes internes nommées d'action */
	/*-----------------------------------*/

	private class ActionBasculerCompartiment implements Runnable
	{
		@Override
		public void run()
		{
			Compartiment.this.masque = !Compartiment.this.masque;
		}
	}


	private class ActionCacherLigne implements Runnable
	{
		private final JLabel lbl;

		public ActionCacherLigne(JLabel lbl)
		{
			this.lbl = lbl;
		}


		@Override
		public void run()
		{
			Compartiment.this.lstLignesMasquees.add( this.lbl );
		}
	}


	private class ActionReafficherLignes implements Runnable
	{
		@Override
		public void run()
		{
			Compartiment.this.lstLignesMasquees.clear();
		}
	}
}
