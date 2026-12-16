package src.ihm.configuration.editeurs;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JTextField;

import src.Controleur;
import src.ihm.StyleOutils;
import src.ihm.configuration.GestionTag;
import src.ihm.configuration.PanelChampTags;
import src.ihm.configuration.choix.PanelChoix;
import src.ihm.configuration.choix.PanelChoixVisibilite;

public class EditeurAttribut extends EditeurMembre implements ActionListener
{
	private JTextField				txtNom;
	private JTextField				txtType;
	private JComboBox<PanelChoix>	cmbVisibilite;
	private PanelChampTags			panelStereotypes;
	private PanelChampTags			panelProprietes;

	public EditeurAttribut(Controleur ctrl, BtnMembreConfig btnMembre)
	{
		super( ctrl, btnMembre );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.txtNom = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( this.txtNom );

		this.txtType = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( this.txtType );

		this.cmbVisibilite		= this.creerComboVisibilite( this );

		this.panelStereotypes	= new PanelChampTags( "Stéréotype", new GestionStereotypeAttribut(), this.txtNom.getPreferredSize() );
		this.panelProprietes	= new PanelChampTags( "Propriété", new GestionProprieteAttribut(), this.txtNom.getPreferredSize() );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.creerLigneChamp( "Nom", this.txtNom ) );
		this.add( this.creerLigneChamp( "Type", this.txtType ) );
		this.add( this.creerLigneChamp( "Visibilité", this.cmbVisibilite ) );
		this.add( this.panelStereotypes );
		this.add( this.panelProprietes );

		/*---------------------------*/
		// Activation des composants //
		/*---------------------------*/
		this.txtNom.addActionListener( this );
		this.txtType.addActionListener( this );
	}


	public void chargerAttribut( char visibilite, String nom, String type, List<String> lstStereotypes, List<String> lstProprietes )
	{
		this.chargementEnCours = true;

		String nomAffiche = nom != null ? nom : "";
		this.txtNom.setText( nomAffiche );
		this.txtType.setText( type != null ? type : "" );
		this.selectionnerVisibilite( this.cmbVisibilite, visibilite );
		this.panelStereotypes.chargerTags( lstStereotypes );
		this.panelProprietes.chargerTags( lstProprietes );

		this.majTitreBtn( nomAffiche );
		this.majVisibiliteBtn( visibilite );

		this.chargementEnCours = false;
	}


	@Override
	public void actionPerformed( ActionEvent e )
	{
		if ( this.chargementEnCours )
			return;

		int idxAttribut = this.getIndexMembre();
		if ( idxAttribut == -1 )
			return;

		if ( e.getSource() == this.txtNom )
		{
			String nom = this.txtNom.getText();
			this.majTitreBtn( nom );
			this.ctrl.setNomAttribut( idxAttribut, nom );
		} else if ( e.getSource() == this.txtType )
		{
			this.ctrl.setTypeAttribut( idxAttribut, this.txtType.getText() );
		} else if ( e.getSource() == this.cmbVisibilite )
		{
			char visibilite = ((PanelChoixVisibilite) this.cmbVisibilite.getSelectedItem()).getVisibilite();
			this.majVisibiliteBtn( visibilite );
			this.ctrl.setVisibiliteAttribut( idxAttribut, visibilite );
		}
	}


	/*-------------------------------------*/
	/* Classes internes nommées de gestion */
	/*-------------------------------------*/

	private class GestionStereotypeAttribut implements GestionTag
	{
		@Override
		public void addTag( String tag )
		{
			int idx = EditeurAttribut.this.getIndexMembre();
			if ( idx != -1 )
				EditeurAttribut.this.ctrl.addStereotypeAttribut( idx, tag );
		}


		@Override
		public void setTag( int idxTag, String tag )
		{
			int idx = EditeurAttribut.this.getIndexMembre();
			if ( idx != -1 )
				EditeurAttribut.this.ctrl.setStereotypeAttribut( idx, idxTag, tag );
		}


		@Override
		public void removeTag( String tag )
		{
			int idx = EditeurAttribut.this.getIndexMembre();
			if ( idx != -1 )
				EditeurAttribut.this.ctrl.removeStereotypeAttribut( idx, tag );
		}
	}


	private class GestionProprieteAttribut implements GestionTag
	{
		@Override
		public void addTag( String tag )
		{
			int idx = EditeurAttribut.this.getIndexMembre();
			if ( idx != -1 )
				EditeurAttribut.this.ctrl.addProprieteAttribut( idx, tag );
		}


		@Override
		public void setTag( int idxTag, String tag )
		{
			int idx = EditeurAttribut.this.getIndexMembre();
			if ( idx != -1 )
				EditeurAttribut.this.ctrl.setProprieteAttribut( idx, idxTag, tag );
		}


		@Override
		public void removeTag( String tag )
		{
			int idx = EditeurAttribut.this.getIndexMembre();
			if ( idx != -1 )
				EditeurAttribut.this.ctrl.removeProprieteAttribut( idx, tag );
		}
	}
}
