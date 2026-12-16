package src.ihm.configuration.membre.panelConfiguration;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import src.ihm.StyleOutils;
import src.ihm.configuration.choix.PanelChoix;
import src.ihm.configuration.choix.PanelChoixVisibilite;
import src.ihm.configuration.membre.btnMembre.BtnMethode;
import src.ihm.configuration.membre.panelMembre.PanelParametreMethode;
import src.metier.Visibilite;

public class PanelConfigurationMethode extends PanelConfigurationMembre implements ActionListener
{
	private BtnMethode				btnMethode;

	private JTextField				txtNom;
	private JComboBox<PanelChoix>	cmbVisibilite;
	private PanelCheckbox			panelCbAbstraite;
	private PanelCheckbox			panelCbStatique;
	private PanelCheckbox			panelCbConstante;
	private PanelCheckbox			panelCbSyncro;

	public PanelConfigurationMethode(BtnMethode btnMethode)
	{
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.btnMethode = btnMethode;

		StyleOutils.setBackground( this, null );

		JPanel panelNom = new JPanel( new BorderLayout() );

		StyleOutils.setBackground( panelNom, null );

		JLabel lblNom = new JLabel( "Nom" );

		this.txtNom = StyleOutils.getTxt();

		StyleOutils.addSyleTxt( this.txtNom );

		////////////////////////////////

		JPanel panelVisibilite = new JPanel( new BorderLayout() );
		StyleOutils.setBackground( panelVisibilite, null );

		JLabel lblVisibilite = new JLabel( "Déclaration" );

		this.cmbVisibilite = StyleOutils.getCombo();
		this.cmbVisibilite.setRenderer( StyleOutils.getLstCellRend() );

		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PUBLIC ) );
		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PRIVATE ) );
		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PROTECTED ) );
		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PACKAGE ) );

		////////////////////////////////

		JPanel panelCheckBox = new JPanel( new GridLayout( 2, 2 ) );
		StyleOutils.setBackground( panelCheckBox, null );

		this.panelCbAbstraite	= new PanelCheckbox( "Abstraite" );
		this.panelCbStatique	= new PanelCheckbox( "Statique" );
		this.panelCbConstante	= new PanelCheckbox( "Constante" );
		this.panelCbSyncro		= new PanelCheckbox( "Syncronisé" );

		////////////////////////////////

		PanelParametreMethode panelParametre = new PanelParametreMethode( this );

		////////////////////////////////

		panelNom.add( lblNom, BorderLayout.WEST );
		panelNom.add( this.txtNom, BorderLayout.EAST );

		panelVisibilite.add( lblVisibilite, BorderLayout.WEST );
		panelVisibilite.add( this.cmbVisibilite, BorderLayout.EAST );

		panelCheckBox.add( this.panelCbAbstraite );
		panelCheckBox.add( this.panelCbStatique );
		panelCheckBox.add( this.panelCbConstante );
		panelCheckBox.add( this.panelCbSyncro );

		this.add( panelNom );
		this.add( panelVisibilite );
		this.add( panelCheckBox );
		this.add( panelParametre );

		this.txtNom.addActionListener( this );
		this.cmbVisibilite.addActionListener( this );
		this.panelCbAbstraite.getCb().addActionListener( this );
		this.panelCbStatique.getCb().addActionListener( this );
		this.panelCbConstante.getCb().addActionListener( this );
		this.panelCbSyncro.getCb().addActionListener( this );
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.txtNom )
			this.btnMethode.setNomMethode( this.txtNom.getText() );
		if ( e.getSource() == this.cmbVisibilite )
			this.btnMethode.setVisibiliteMethode( ((PanelChoixVisibilite) cmbVisibilite.getSelectedItem()).getVisibilite().getVisibilite() );
		if ( e.getSource() == this.panelCbAbstraite.getCb() )
			this.btnMethode.setEstAbstraiteMethode( this.panelCbAbstraite.getCb().isSelected() );
		if ( e.getSource() == this.panelCbStatique.getCb() )
			this.btnMethode.setEstStatiqueMethode( this.panelCbStatique.getCb().isSelected() );
		if ( e.getSource() == this.panelCbConstante.getCb() )
			this.btnMethode.setEstConstanteMethode( this.panelCbConstante.getCb().isSelected() );
		if ( e.getSource() == this.panelCbSyncro.getCb() )
			this.btnMethode.setEstSyncroMethode( this.panelCbSyncro.getCb().isSelected() );
	}

	// ----------------------------------- //
	// Modification de la classe Parametre //
	// ----------------------------------- //


	public void addParametreMethode()
	{
		this.btnMethode.addParametreMethode();
	}


	public void setNomParametreMethode( int idxParametre, String nomParametre )
	{
		this.btnMethode.setNomParametreMethode( idxParametre, nomParametre );
	}


	public void setTypeParametreMethode( int idxParametre, String nomParametre )
	{
		this.btnMethode.setTypeParametreMethode( idxParametre, nomParametre );
	}
}
