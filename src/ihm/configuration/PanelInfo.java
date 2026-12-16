package src.ihm.configuration;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import src.Controleur;
import src.ihm.StyleOutils;
import src.ihm.configuration.choix.PanelChoix;
import src.ihm.configuration.choix.PanelChoixVisibilite;

public class PanelInfo extends JPanel implements ActionListener
{
	private Controleur				ctrl;

	private JTextField				txtNom;
	private JComboBox<PanelChoix>	cmbVisibilite;
	private PanelChampTags			panelStereotypes;
	private PanelChampTags			panelProprietes;

	private boolean					chargementEnCours;

	public PanelInfo(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.chargementEnCours = false;

		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		JPanel panelNom = new JPanel( new BorderLayout() );
		StyleOutils.setBackground( panelNom, null );
		panelNom.setAlignmentX( Component.LEFT_ALIGNMENT );
		JLabel lblNom = new JLabel( "Nom" );
		this.txtNom = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( this.txtNom );
		this.txtNom.setText( "Commande" );
		panelNom.setMaximumSize( new Dimension( Integer.MAX_VALUE, 45 ) );

		JPanel panelVisibilite = new JPanel( new BorderLayout() );
		StyleOutils.setBackground( panelVisibilite, null );
		panelVisibilite.setAlignmentX( Component.LEFT_ALIGNMENT );
		JLabel lblVisibilite = new JLabel( "Visibilité" );

		this.cmbVisibilite = StyleOutils.getCombo();
		this.cmbVisibilite.setRenderer( StyleOutils.getLstCellRend() );

		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, '+', "public" ) );
		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, '-', "private" ) );
		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, '#', "protected" ) );
		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, '~', "package" ) );
		panelVisibilite.setMaximumSize( new Dimension( Integer.MAX_VALUE, 45 ) );

		this.panelStereotypes = new PanelChampTags( "Stéréotype", new GestionStereotypeClasse(), this.txtNom.getPreferredSize() );
		this.panelProprietes = new PanelChampTags( "Propriété", new GestionProprieteClasse(), this.txtNom.getPreferredSize() );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		panelNom.add( lblNom, BorderLayout.WEST );
		panelNom.add( this.txtNom, BorderLayout.EAST );

		panelVisibilite.add( lblVisibilite, BorderLayout.WEST );
		panelVisibilite.add( this.cmbVisibilite, BorderLayout.EAST );

		this.add( panelNom );
		this.add( panelVisibilite );
		this.add( this.panelStereotypes );
		this.add( this.panelProprietes );

		/*---------------------------*/
		// Activation des composants //
		/*---------------------------*/
		this.txtNom.addActionListener( this );
		this.cmbVisibilite.addActionListener( this );
	}


	public void vider()
	{
		this.chargementEnCours = true;

		this.txtNom.setText( "" );
		this.cmbVisibilite.setSelectedIndex( 0 );
		this.panelStereotypes.chargerTags( null );
		this.panelProprietes.chargerTags( null );

		this.chargementEnCours = false;
	}


	public void chargerClasse( String nom, char visibilite, List<String> lstStereotypes, List<String> lstProprietes )
	{
		this.chargementEnCours = true;

		this.txtNom.setText( nom != null ? nom : "" );
		this.selectionnerVisibilite( visibilite );
		this.panelStereotypes.chargerTags( lstStereotypes );
		this.panelProprietes.chargerTags( lstProprietes );

		this.chargementEnCours = false;
	}


	private void selectionnerVisibilite( char visibilite )
	{
		for ( int i = 0; i < this.cmbVisibilite.getItemCount(); i++ )
		{
			PanelChoix item = this.cmbVisibilite.getItemAt( i );
			if ( item instanceof PanelChoixVisibilite && ((PanelChoixVisibilite) item).getVisibilite() == visibilite )
			{
				this.cmbVisibilite.setSelectedIndex( i );
				return;
			}
		}

		this.cmbVisibilite.setSelectedIndex( 0 );
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( this.chargementEnCours )
			return;

		if ( e.getSource() == this.txtNom )
			this.ctrl.setNomClasse( this.txtNom.getText() );

		if ( e.getSource() == this.cmbVisibilite )
			this.ctrl.setVisibiliteClasse( ((PanelChoixVisibilite) this.cmbVisibilite.getSelectedItem()).getVisibilite() );
	}

	/*-------------------------------------*/
	/* Classes internes nommées de gestion */
	/*-------------------------------------*/

	private class GestionStereotypeClasse implements GestionTag
	{

		public void addTag( String tag )
		{
			PanelInfo.this.ctrl.addStereotypeClasse( tag );
		}


		public void setTag( int idxTag, String tag )
		{
			PanelInfo.this.ctrl.setStereotypeClasse( idxTag, tag );
		}


		public void removeTag( String tag )
		{
			PanelInfo.this.ctrl.removeStereotypeClasse( tag );
		}
	}

	private class GestionProprieteClasse implements GestionTag
	{

		public void addTag( String tag )
		{
			PanelInfo.this.ctrl.addProprieteClasse( tag );
		}


		public void setTag( int idxTag, String tag )
		{
			PanelInfo.this.ctrl.setProprieteClasse( idxTag, tag );
		}


		public void removeTag( String tag )
		{
			PanelInfo.this.ctrl.removeProprieteClasse( tag );
		}
	}
}
