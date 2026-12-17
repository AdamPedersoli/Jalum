package src.ihm.configuration.editeurs;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JTextField;
import src.Controleur;
import src.ihm.StyleOutils;
import src.ihm.composants.SectionDepliable;

public class EditeurConstanteEnum extends EditeurMembre implements ActionListener
{
	private JTextField			txtNom;
	private SectionDepliable	sectionParametres;

	public EditeurConstanteEnum(Controleur ctrl, BtnMembreConfig btnMembre)
	{
		super( ctrl, btnMembre );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.txtNom = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( this.txtNom );

		this.sectionParametres = new SectionDepliable( "Parametre", "Parametres", "+ Ajouter un paramètre" );
		this.sectionParametres.setHauteurs( 70, 220, 260 );
		this.sectionParametres.setAlignmentX( Component.LEFT_ALIGNMENT );
		this.sectionParametres.setActionAjouter( new ActionAjouterParametreConstante() );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( this.creerLigneChamp( "Nom", this.txtNom ) );
		this.add( this.sectionParametres );

		/*---------------------------*/
		// Activation des composants //
		/*---------------------------*/
		this.txtNom.addActionListener( this );
	}


	public void chargerConstanteEnum( String nom, List<String> lstParametres )
	{
		this.chargementEnCours = true;

		String nomAffiche = nom != null ? nom : "";
		this.txtNom.setText( nomAffiche );

		this.sectionParametres.vider();
		if ( lstParametres != null )
		{
			for ( String param : lstParametres )
			{
				EditeurParametre editeurParam = new EditeurParametre( this, this.sectionParametres, false );
				editeurParam.chargerParametre( param, null );
				this.sectionParametres.ajouterComposant( editeurParam );
			}
		}

		this.majTitreBtn( nomAffiche );
		this.chargementEnCours = false;
	}


	public void onNomParametreChange( int idxParametre, String nomParametre )
	{
		int idxConstante = this.getIndexMembre();
		if ( idxConstante != -1 )
			this.ctrl.setNomParametreConstanteEnum( idxConstante, idxParametre, nomParametre );
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( this.chargementEnCours )
			return;

		int idxConstante = this.getIndexMembre();
		if ( idxConstante == -1 )
			return;

		if ( e.getSource() == this.txtNom )
		{
			String nom = this.txtNom.getText();
			this.majTitreBtn( nom );
			this.ctrl.setNomConstanteEnum( idxConstante, nom );
		}
	}

	public void supprimerParametre( int idxParametre )
	{
		int idxConstante = this.getIndexMembre();

		if ( idxConstante != -1 )
			this.ctrl.removeParametreConstanteEnum( idxConstante, idxParametre );
	}

	/*-----------------------------------*/
	/* Classe interne nommée de gestion */
	/*-----------------------------------*/

	private class ActionAjouterParametreConstante implements ActionListener
	{
		public void actionPerformed( ActionEvent e )
		{
			int idxConstante = EditeurConstanteEnum.this.getIndexMembre();
			if ( idxConstante != -1 )
			{
				EditeurParametre editeurParam = new EditeurParametre( EditeurConstanteEnum.this, EditeurConstanteEnum.this.sectionParametres, false );
				EditeurConstanteEnum.this.sectionParametres.ajouterComposant( editeurParam );
				EditeurConstanteEnum.this.ctrl.addParametreConstanteEnum( idxConstante );
			}
		}
	}
}
