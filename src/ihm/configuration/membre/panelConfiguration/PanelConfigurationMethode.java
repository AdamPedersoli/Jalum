package src.ihm.configuration.membre.panelConfiguration;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import src.ihm.StyleOutils;
import src.ihm.configuration.GestionTag;
import src.ihm.configuration.PanelChampTags;
import src.ihm.configuration.choix.PanelChoix;
import src.ihm.configuration.choix.PanelChoixVisibilite;
import src.ihm.configuration.membre.btnMembre.BtnMethode;
import src.ihm.configuration.membre.panelMembre.PanelParametreMethode;
import src.metier.Visibilite;

public class PanelConfigurationMethode extends PanelConfigurationMembre implements ActionListener, GestionTag
{
	private BtnMethode				btnMethode;

	private JTextField				txtNom;
	private JComboBox<PanelChoix>	cmbVisibilite;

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

		JLabel lblVisibilite = new JLabel( "Visibilité" );

		this.cmbVisibilite = StyleOutils.getCombo();
		this.cmbVisibilite.setRenderer( StyleOutils.getLstCellRend() );

		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PUBLIC ) );
		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PRIVATE ) );
		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PROTECTED ) );
		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PACKAGE ) );

		///////////////////////////////////

		PanelChampTags panelStereotypes = new PanelChampTags( "stereotype", "Stéréotype", this, this.txtNom.getPreferredSize() );
		PanelChampTags panelProprietes = new PanelChampTags( "propriete", "Propriété", this, this.txtNom.getPreferredSize() );

		////////////////////////////////

		PanelParametreMethode panelParametre = new PanelParametreMethode( this );

		////////////////////////////////

		panelNom.add( lblNom, BorderLayout.WEST );
		panelNom.add( this.txtNom, BorderLayout.EAST );

		panelVisibilite.add( lblVisibilite, BorderLayout.WEST );
		panelVisibilite.add( this.cmbVisibilite, BorderLayout.EAST );

		this.add( panelNom );
		this.add( panelVisibilite );
		this.add( panelStereotypes );
		this.add( panelProprietes );
		this.add( panelParametre );

		this.txtNom.addActionListener( this );
		this.cmbVisibilite.addActionListener( this );
	}


	@Override
	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.txtNom )
			this.btnMethode.setNomMethode( this.txtNom.getText() );
		if ( e.getSource() == this.cmbVisibilite )
			this.btnMethode.setVisibiliteMethode( ((PanelChoixVisibilite) cmbVisibilite.getSelectedItem()).getVisibilite().getVisibilite() );
	}


	@Override
	public void addTag( String type, String tag )
	{
		if ( type.equals( "stereotype" ) )
			this.btnMethode.addStereotypeMethode( tag );
		else
			this.btnMethode.addProprieteMethode( tag );
	}


	@Override
	public void setTag( String type, int idxTag, String tag )
	{
		if ( type.equals( "stereotype" ) )
			this.btnMethode.setStereotypeMethode( idxTag, tag );
		else
			this.btnMethode.setProprieteMethode( idxTag, tag );
	}


	@Override
	public void removeTag( String type, String tag )
	{
		if ( type.equals( "stereotype" ) )
			this.btnMethode.removeStereotypeMethode( tag );
		else
			this.btnMethode.removeProprieteMethode( tag );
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
