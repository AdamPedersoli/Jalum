package src.ihm.configuration.editeurs;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JComboBox;

import src.Controleur;
import src.ihm.composants.SectionDepliable;
import src.ihm.configuration.choix.PanelChoix;
import src.ihm.configuration.choix.PanelChoixVisibilite;

public class EditeurConstructeur extends EditeurMembre implements ActionListener
{
	private JComboBox<PanelChoix>	cmbVisibilite;
	private SectionDepliable		sectionParametres;

	public EditeurConstructeur(Controleur ctrl, BtnMembreConfig btnMembre)
	{
		super( ctrl, btnMembre );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.cmbVisibilite = this.creerComboVisibilite( this );

		this.sectionParametres = new SectionDepliable( "Parametre", "Parametres", "+ Ajouter un paramètre" );
		this.sectionParametres.setHauteurs( 70, 220, 260 );
		this.sectionParametres.setAlignmentX( Component.LEFT_ALIGNMENT );
		this.sectionParametres.setActionAjouter( new ActionAjouterParametreConstructeur() );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.creerLigneChamp( "Visibilité", this.cmbVisibilite ) );
		this.add( this.sectionParametres );
	}


	public void chargerConstructeur( char visibilite, String nom, List<String> lstNomsParams, List<String> lstTypesParams )
	{
		this.chargementEnCours = true;

		this.selectionnerVisibilite( this.cmbVisibilite, visibilite );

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

		if ( nom != null )
			this.majTitreBtn( nom );
		this.majVisibiliteBtn( visibilite );

		this.chargementEnCours = false;
	}


	public void onNomParametreChange( int idxParametre, String nomParametre )
	{
		int idxConstructeur = this.getIndexMembre();
		if ( idxConstructeur != -1 )
			this.ctrl.setNomParametreConstructeur( idxConstructeur, idxParametre, nomParametre );
	}


	public void onTypeParametreChange( int idxParametre, String typeParametre )
	{
		int idxConstructeur = this.getIndexMembre();
		if ( idxConstructeur != -1 )
			this.ctrl.setTypeParametreConstructeur( idxConstructeur, idxParametre, typeParametre );
	}

	public void supprimerParametre( int idxParametre )
	{
		int idxConstructeur = this.getIndexMembre();

		if ( idxConstructeur != -1 )
			this.ctrl.removeParametreConstructeur( idxConstructeur, idxParametre );
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( this.chargementEnCours )
			return;

		int idxConstructeur = this.getIndexMembre();
		if ( idxConstructeur == -1 )
			return;

		if ( e.getSource() == this.cmbVisibilite )
		{
			char visibilite = ((PanelChoixVisibilite) this.cmbVisibilite.getSelectedItem()).getVisibilite();
			this.majVisibiliteBtn( visibilite );
			this.ctrl.setVisibiliteConstructeur( idxConstructeur, visibilite );
		}
	}


	/*-----------------------------------*/
	/* Classe interne nommée de gestion */
	/*-----------------------------------*/

	private class ActionAjouterParametreConstructeur implements ActionListener
	{

		public void actionPerformed( ActionEvent e )
		{
			int idxConstructeur = EditeurConstructeur.this.getIndexMembre();
			if ( idxConstructeur != -1 )
			{
				EditeurParametre editeurParam = new EditeurParametre( EditeurConstructeur.this, EditeurConstructeur.this.sectionParametres, true );
				EditeurConstructeur.this.sectionParametres.ajouterComposant( editeurParam );
				EditeurConstructeur.this.ctrl.addParametreConstructeur( idxConstructeur );
			}
		}
	}
}
