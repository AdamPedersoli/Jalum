package src.ihm.configuration.editeurs;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JTextField;

import src.Controleur;
import src.ihm.StyleOutils;
import src.ihm.composants.SectionDepliable;
import src.ihm.configuration.GestionTag;
import src.ihm.configuration.PanelChampTags;
import src.ihm.configuration.choix.PanelChoix;
import src.ihm.configuration.choix.PanelChoixVisibilite;

public class EditeurMethode extends EditeurMembre implements ActionListener
{
	private JTextField				txtNom;
	private JComboBox<PanelChoix>	cmbVisibilite;
	private PanelChampTags			panelStereotypes;
	private PanelChampTags			panelProprietes;
	private SectionDepliable		sectionParametres;

	public EditeurMethode(Controleur ctrl, BtnMembreConfig btnMembre)
	{
		super( ctrl, btnMembre );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.txtNom = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( this.txtNom );

		this.cmbVisibilite = this.creerComboVisibilite( this );

		this.panelStereotypes = new PanelChampTags( "Stéréotype", new GestionStereotypeMethode(), new Dimension( 150, 36 ) );
		this.panelProprietes = new PanelChampTags( "Propriété", new GestionProprieteMethode(), new Dimension( 150, 36 ) );

		this.sectionParametres = new SectionDepliable( "Parametre", "Parametres", "+ Ajouter un paramètre" );
		this.sectionParametres.setHauteurs( 70, 220, 260 );
		this.sectionParametres.setAlignmentX( Component.LEFT_ALIGNMENT );
		this.sectionParametres.setActionAjouter( new ActionAjouterParametreMethode() );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.creerLigneChamp( "Nom", this.txtNom ) );
		this.add( this.creerLigneChamp( "Visibilité", this.cmbVisibilite ) );
		this.add( this.panelStereotypes );
		this.add( this.panelProprietes );
		this.add( this.sectionParametres );

		/*---------------------------*/
		// Activation des composants //
		/*---------------------------*/
		this.txtNom.addActionListener( this );
	}


	public void chargerMethode( char visibilite, String nom, List<String> lstStereotypes, List<String> lstProprietes, List<String> lstNomsParams,
		List<String> lstTypesParams )
	{
		this.chargementEnCours = true;

		String nomAffiche = nom != null ? nom : "";
		this.txtNom.setText( nomAffiche );
		this.selectionnerVisibilite( this.cmbVisibilite, visibilite );
		this.panelStereotypes.chargerTags( lstStereotypes );
		this.panelProprietes.chargerTags( lstProprietes );

		this.sectionParametres.vider();
		if ( lstNomsParams != null )
		{
			for ( int i = 0; i < lstNomsParams.size(); i++ )
			{
				String nomParam = lstNomsParams.get( i );
				String typeParam = (lstTypesParams != null && i < lstTypesParams.size()) ? lstTypesParams.get( i ) : null;
				EditeurParametre editeurParam = new EditeurParametre( this, this.sectionParametres, true );
				editeurParam.chargerParametre( nomParam, typeParam );
				this.sectionParametres.ajouterComposant( editeurParam );
			}
		}

		this.majTitreBtn( nomAffiche );
		this.majVisibiliteBtn( visibilite );

		this.chargementEnCours = false;
	}


	public void onNomParametreChange( int idxParametre, String nomParametre )
	{
		int idxMethode = this.getIndexMembre();
		if ( idxMethode != -1 )
			this.ctrl.setNomParametreMethode( idxMethode, idxParametre, nomParametre );
	}


	public void onTypeParametreChange( int idxParametre, String typeParametre )
	{
		int idxMethode = this.getIndexMembre();
		if ( idxMethode != -1 )
			this.ctrl.setTypeParametreMethode( idxMethode, idxParametre, typeParametre );
	}

	public void actionPerformed( ActionEvent e )
	{
		if ( this.chargementEnCours )
			return;

		int idxMethode = this.getIndexMembre();

		if ( idxMethode == -1 )
			return;

		if ( e.getSource() == this.txtNom )
		{
			String nom = this.txtNom.getText();

			this.majTitreBtn( nom );
			this.ctrl.setNomMethode( idxMethode, nom );
		}
		else if ( e.getSource() == this.cmbVisibilite )
		{
			char visibilite = ((PanelChoixVisibilite) this.cmbVisibilite.getSelectedItem()).getVisibilite();

			this.majVisibiliteBtn( visibilite );
			this.ctrl.setVisibiliteMethode( idxMethode, visibilite );
		}
	}


	public void supprimerParametre( int idxParametre )
	{
		int idxMethode = this.getIndexMembre();

		if ( idxMethode != -1 )
			this.ctrl.removeParametreMethode( idxMethode, idxParametre );
	}

	/*-------------------------------------*/
	/* Classes internes nommées de gestion */
	/*-------------------------------------*/

	private class ActionAjouterParametreMethode implements ActionListener
	{

		public void actionPerformed( ActionEvent e )
		{
			int idxMethode = EditeurMethode.this.getIndexMembre();
			if ( idxMethode != -1 )
			{
				EditeurParametre editeurParam = new EditeurParametre( EditeurMethode.this, EditeurMethode.this.sectionParametres, true );
				EditeurMethode.this.sectionParametres.ajouterComposant( editeurParam );
				EditeurMethode.this.ctrl.addParametreMethode( idxMethode );
			}
		}
	}


	private class GestionStereotypeMethode implements GestionTag
	{

		public void addTag( String tag )
		{
			int idx = EditeurMethode.this.getIndexMembre();
			if ( idx != -1 )
				EditeurMethode.this.ctrl.addStereotypeMethode( idx, tag );
		}


		public void setTag( int idxTag, String tag )
		{
			int idx = EditeurMethode.this.getIndexMembre();
			if ( idx != -1 )
				EditeurMethode.this.ctrl.setStereotypeMethode( idx, idxTag, tag );
		}


		public void removeTag( String tag )
		{
			int idx = EditeurMethode.this.getIndexMembre();
			if ( idx != -1 )
				EditeurMethode.this.ctrl.removeStereotypeMethode( idx, tag );
		}
	}


	private class GestionProprieteMethode implements GestionTag
	{

		public void addTag( String tag )
		{
			int idx = EditeurMethode.this.getIndexMembre();
			if ( idx != -1 )
				EditeurMethode.this.ctrl.addProprieteMethode( idx, tag );
		}


		public void setTag( int idxTag, String tag )
		{
			int idx = EditeurMethode.this.getIndexMembre();
			if ( idx != -1 )
				EditeurMethode.this.ctrl.setProprieteMethode( idx, idxTag, tag );
		}


		public void removeTag( String tag )
		{
			int idx = EditeurMethode.this.getIndexMembre();
			if ( idx != -1 )
				EditeurMethode.this.ctrl.removeProprieteMethode( idx, tag );
		}
	}
}
