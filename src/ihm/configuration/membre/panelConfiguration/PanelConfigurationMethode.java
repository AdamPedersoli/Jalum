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

public class PanelConfigurationMethode extends PanelConfigurationMembre implements ActionListener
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

		PanelChampTags panelStereotypes = new PanelChampTags( "Stéréotype", new GestionTag()
		{
			@Override
			public void addTag( String tag )
			{
				btnMethode.addStereotypeMethode( tag );
			}


			@Override
			public void setTag( int idxTag, String tag )
			{
				btnMethode.setStereotypeMethode( idxTag, tag );
			}


			@Override
			public void removeTag( String tag )
			{
				btnMethode.removeStereotypeMethode( tag );
			}
		}, this.txtNom.getPreferredSize() );

		PanelChampTags panelProprietes = new PanelChampTags( "Propriété", new GestionTag()
		{
			@Override
			public void addTag( String tag )
			{
				btnMethode.addProprieteMethode( tag );
			}


			@Override
			public void setTag( int idxTag, String tag )
			{
				btnMethode.setProprieteMethode( idxTag, tag );
			}


			@Override
			public void removeTag( String tag )
			{
				btnMethode.removeProprieteMethode( tag );
			}
		}, this.txtNom.getPreferredSize() );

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


	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.txtNom )
			this.btnMethode.setNomMethode( this.txtNom.getText() );
		if ( e.getSource() == this.cmbVisibilite )
			this.btnMethode.setVisibiliteMethode( ((PanelChoixVisibilite) cmbVisibilite.getSelectedItem()).getVisibilite().getVisibilite() );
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
