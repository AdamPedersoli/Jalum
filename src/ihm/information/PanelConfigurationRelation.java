package src.ihm.information;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

import src.Controleur;
import src.ihm.StyleOutils;

public class PanelConfigurationRelation extends JPanel implements ActionListener
{
	private Controleur					ctrl;
	private PanelRelations				panelRelations;
	private BtnRelation					btnRelation;
	private List<String>				nomsClasses;
	private List<PanelLigneRelation>	lstLignes;
	private boolean						enChargement;

	private JPanel						panelLignes;
	private JButton						btnAjouter;

	public PanelConfigurationRelation(Controleur ctrl, PanelRelations panelRelations, BtnRelation btnRelation)
	{
		this.ctrl = ctrl;
		this.panelRelations = panelRelations;
		this.btnRelation = btnRelation;
		this.nomsClasses = new ArrayList<String>();
		this.lstLignes = new ArrayList<PanelLigneRelation>();
		this.enChargement = false;

		this.setLayout( new BorderLayout( 0, 4 ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );
		this.setOpaque( false );
		this.setBorder( BorderFactory.createEmptyBorder( 4, 6, 4, 6 ) );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.panelLignes = new JPanel( new GridLayout( 0, 1, 0, 4 ) );
		this.panelLignes.setOpaque( false );
		this.panelLignes.setVisible( false );

		this.btnAjouter = new JButton( "+ Ajouter une relation" );
		StyleOutils.addStyleBtnAdd( this.btnAjouter );

		JPanel panelBouton = new JPanel( new FlowLayout( FlowLayout.LEFT, 0, 0 ) );
		panelBouton.setOpaque( false );
		panelBouton.add( this.btnAjouter );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.panelLignes, BorderLayout.CENTER );
		this.add( panelBouton, BorderLayout.SOUTH );

		/*---------------------------*/
		// Activation des composants //
		/*---------------------------*/
		this.btnAjouter.addActionListener( this );
	}


	@Override
	public Dimension getMaximumSize()
	{
		Dimension pref = this.getPreferredSize();
		return new Dimension( Integer.MAX_VALUE, pref != null ? pref.height : Integer.MAX_VALUE );
	}


	private boolean estAssociation()
	{
		return this.btnRelation != null && this.btnRelation.getTypeRelation() == 'A';
	}


	public void setNomsClasses( List<String> nomsClasses )
	{
		this.enChargement = true;
		this.nomsClasses = nomsClasses != null ? new ArrayList<String>( nomsClasses ) : new ArrayList<String>();

		for ( PanelLigneRelation ligne : this.lstLignes )
			ligne.majNomsClasses( this.nomsClasses );

		this.enChargement = false;
	}


	public void chargerRelations( List<String[]> pairesRelations )
	{
		this.enChargement = true;

		this.lstLignes.clear();
		this.panelLignes.removeAll();

		if ( pairesRelations != null )
		{
			boolean estAssoc = this.estAssociation();
			for ( String[] paire : pairesRelations )
			{
				if ( paire != null && paire.length >= 2 )
				{
					String multCible = (estAssoc && paire.length >= 3) ? paire[2] : null;
					String multSource = (estAssoc && paire.length >= 4) ? paire[3] : null;
					char sens = (estAssoc && paire.length >= 5 && paire[4] != null && !paire[4].isEmpty()) ? paire[4].charAt( 0 ) : '>';

					PanelLigneRelation ligne = new PanelLigneRelation( this, this.nomsClasses, paire[0], paire[1], multCible, multSource, sens, estAssoc );
					this.lstLignes.add( ligne );
					this.panelLignes.add( ligne );
				}
			}
		}

		this.panelLignes.setVisible( !this.lstLignes.isEmpty() );
		this.majCompteur();
		this.enChargement = false;

		this.revalidate();
		this.repaint();
	}


	public void ajouterLigneRelation( String sourceSelectionnee, String cibleSelectionnee )
	{
		PanelLigneRelation ligne = new PanelLigneRelation( this, this.nomsClasses, sourceSelectionnee, cibleSelectionnee, null, null, '>',
			this.estAssociation() );

		this.lstLignes.add( ligne );
		this.panelLignes.add( ligne );
		this.panelLignes.setVisible( true );
		this.majCompteur();

		this.revalidate();
		this.repaint();
	}


	public void supprimerLigneRelation( PanelLigneRelation ligne )
	{
		this.lstLignes.remove( ligne );
		this.panelLignes.remove( ligne );
		this.panelLignes.setVisible( !this.lstLignes.isEmpty() );
		this.majCompteur();

		if ( !this.enChargement )
			this.synchroniserControleur();

		this.revalidate();
		this.repaint();
	}


	public void vider()
	{
		this.enChargement = true;
		this.lstLignes.clear();
		this.panelLignes.removeAll();
		this.panelLignes.setVisible( false );
		this.majCompteur();
		this.enChargement = false;

		this.revalidate();
		this.repaint();
	}


	public int getNbRelations()
	{
		return this.lstLignes.size();
	}


	public void notifierModification( PanelLigneRelation ligne )
	{
		if ( this.enChargement )
			return;

		this.synchroniserControleur();
	}


	public void synchroniserControleur()
	{
		if ( this.enChargement || this.ctrl == null || this.btnRelation == null )
			return;

		List<String> sources = new ArrayList<String>();
		List<String> cibles = new ArrayList<String>();
		List<String> multsSource = new ArrayList<String>();
		List<String> multsCible = new ArrayList<String>();
		List<Character> sens = new ArrayList<Character>();

		for ( PanelLigneRelation ligne : this.lstLignes )
		{
			String src = ligne.getSource();
			String dst = ligne.getCible();
			if ( src == null || dst == null )
				continue;

			sources.add( src );
			cibles.add( dst );
			multsSource.add( ligne.getMultipliciteSource() );
			multsCible.add( ligne.getMultipliciteCible() );
			sens.add( ligne.getSens() );
		}

		this.ctrl.majRelations( this.btnRelation.getTypeRelation(), sources, cibles, multsSource, multsCible, sens );
	}


	private void majCompteur()
	{
		if ( this.btnRelation != null )
			this.btnRelation.setNbOccurences( this.lstLignes.size() );

		if ( this.panelRelations != null )
			this.panelRelations.majTotalRelations();
	}


	@Override
	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.btnAjouter )
		{
			String source = this.nomsClasses.isEmpty() ? null : this.nomsClasses.get( 0 );
			String cible = this.nomsClasses.size() > 1 ? this.nomsClasses.get( 1 ) : source;

			this.ajouterLigneRelation( source, cible );
		}
	}
}
