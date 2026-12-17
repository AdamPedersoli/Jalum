package src.ihm.configuration.editeurs;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

import src.Controleur;
import src.ihm.StyleOutils;
import src.ihm.configuration.choix.PanelChoix;
import src.ihm.configuration.choix.PanelChoixVisibilite;

public abstract class EditeurMembre extends JPanel
{
	protected Controleur		ctrl;
	protected BtnMembreConfig	btnMembre;
	protected boolean			chargementEnCours;

	protected EditeurMembre(Controleur ctrl, BtnMembreConfig btnMembre)
	{
		this.ctrl = ctrl;
		this.btnMembre = btnMembre;
		this.chargementEnCours = false;

		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );
		this.setBorder( BorderFactory.createEmptyBorder( 4, 4, 4, 4 ) );
		StyleOutils.setBackground( this, null );
	}


	protected JPanel creerLigneChamp( String libelle, JComponent champ )
	{
		JPanel panelLigne = new JPanel( new BorderLayout() );
		StyleOutils.setBackground( panelLigne, null );
		panelLigne.setAlignmentX( Component.LEFT_ALIGNMENT );
		panelLigne.setBorder( BorderFactory.createEmptyBorder( 2, 0, 2, 0 ) );
		panelLigne.setMaximumSize( new Dimension( Integer.MAX_VALUE, 44 ) );

		champ.setPreferredSize( new Dimension( 150, 36 ) );

		JLabel lbl = new JLabel( libelle );
		panelLigne.add( lbl, BorderLayout.WEST );
		panelLigne.add( champ, BorderLayout.EAST );

		return panelLigne;
	}


	protected JComboBox<PanelChoix> creerComboVisibilite( ActionListener listener )
	{
		JComboBox<PanelChoix> cmb = StyleOutils.getCombo();
		cmb.setRenderer( StyleOutils.getLstCellRend() );

		cmb.addItem( new PanelChoixVisibilite( this, '+', "public" ) );
		cmb.addItem( new PanelChoixVisibilite( this, '-', "private" ) );
		cmb.addItem( new PanelChoixVisibilite( this, '#', "protected" ) );
		cmb.addItem( new PanelChoixVisibilite( this, '~', "package" ) );

		if ( listener != null )
			cmb.addActionListener( listener );

		return cmb;
	}


	protected void selectionnerVisibilite( JComboBox<PanelChoix> cmb, char visibilite )
	{
		for ( int i = 0; i < cmb.getItemCount(); i++ )
		{
			PanelChoix item = cmb.getItemAt( i );
			if ( item instanceof PanelChoixVisibilite && ((PanelChoixVisibilite) item).getVisibilite() == visibilite )
			{
				cmb.setSelectedIndex( i );
				return;
			}
		}

		cmb.setSelectedIndex( 0 );
	}


	protected int getIndexMembre()
	{
		if ( this.btnMembre == null )
			return -1;

		return this.btnMembre.getIndexDansSection();
	}


	protected void majTitreBtn( String nom )
	{
		if ( this.btnMembre != null )
			this.btnMembre.setTexte( nom );
	}


	protected void majVisibiliteBtn( char visibilite )
	{
		if ( this.btnMembre != null )
			this.btnMembre.setPrefixe( String.valueOf( visibilite ) );
	}


	public void onNomParametreChange( int idxParametre, String nomParametre )
	{
	}


	public void onTypeParametreChange( int idxParametre, String typeParametre )
	{
	}

	public void supprimerParametre( int idxParametre )
	{
	}

	public Dimension getMaximumSize()
	{
		return new Dimension( Integer.MAX_VALUE, this.getPreferredSize().height );
	}
}