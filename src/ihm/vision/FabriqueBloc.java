package src.ihm.vision;

import static src.ihm.vision.ConstantesVision.COULEUR_POINTS;
import static src.ihm.vision.ConstantesVision.COULEUR_TRAIT;
import static src.ihm.vision.ConstantesVision.PADDING;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridLayout;
import java.awt.font.TextAttribute;
import java.util.HashMap;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public final class FabriqueBloc
{
	private FabriqueBloc()
	{
	}


	public static JPanel creerCompartiment()
	{
		JPanel panelCompartiment = new JPanel();
		panelCompartiment.setLayout( new GridLayout( 0, 1 ) );
		panelCompartiment.setOpaque( false );
		panelCompartiment.setAlignmentX( Component.LEFT_ALIGNMENT );
		panelCompartiment.setBorder( BorderFactory.createCompoundBorder( BorderFactory.createMatteBorder( 1, 0, 0, 0, COULEUR_TRAIT ),
			BorderFactory.createEmptyBorder( 4, PADDING, 4, PADDING ) ) );

		return panelCompartiment;
	}


	public static JLabel creerAttribut( char visibilite, String nom, String type, boolean estStatique )
	{
		return FabriqueBloc.creerMembre( visibilite, nom, type, estStatique );
	}


	public static JLabel creerMethode( char visibilite, String nom, String type, boolean estStatique )
	{
		return FabriqueBloc.creerMembre( visibilite, nom, type, estStatique );
	}


	private static JLabel creerMembre( char visibilite, String nom, String type, boolean estStatique )
	{
		String txt = visibilite + " " + nom + " : " + type;
		JLabel lbl = new JLabel( txt );

		if ( estStatique )
		{
			HashMap<TextAttribute, Object> attributs = new HashMap<TextAttribute, Object>();
			attributs.put( TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON );
			lbl.setFont( lbl.getFont().deriveFont( attributs ) );
		}

		return lbl;
	}


	public static JLabel creerLibelle( String txt )
	{
		return new JLabel( txt );
	}


	public static JLabel creerPoints( boolean estStructure, String txt )
	{
		JLabel lblPoints = new JLabel( txt );

		lblPoints.setForeground( estStructure ? COULEUR_TRAIT : COULEUR_POINTS );
		lblPoints.setVerticalAlignment( JLabel.TOP );
		lblPoints.setBorder( BorderFactory.createEmptyBorder( 0, 6, 0, 0 ) );

		return lblPoints;
	}


	public static JPanel creerLigne( JLabel lblContenu, JLabel lblPoints )
	{
		JPanel panelLigne = new JPanel( new BorderLayout() );

		panelLigne.setOpaque( false );
		panelLigne.setAlignmentX( Component.LEFT_ALIGNMENT );

		if ( lblContenu != null )
			panelLigne.add( lblContenu, BorderLayout.CENTER );
		panelLigne.add( lblPoints, BorderLayout.EAST );

		return panelLigne;
	}
}
