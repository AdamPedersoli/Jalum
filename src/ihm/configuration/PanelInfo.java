package src.ihm.configuration;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import src.ihm.StyleOutils;
import src.ihm.configuration.choix.PanelChoix;
import src.ihm.configuration.choix.PanelChoixVisibilite;
import src.metier.Visibilite;

public class PanelInfo extends JPanel implements ActionListener
{
	private PanelConfiguration		panelConfiguration;

	private JTextField				txtNom;
	private JComboBox<PanelChoix>	cmbVisibilite;

	public PanelInfo(PanelConfiguration panelConfiguration)
	{
		this.panelConfiguration = panelConfiguration;

		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		JPanel panelNom = new JPanel( new BorderLayout() );
		StyleOutils.setBackground( panelNom, null );
		JLabel lblNom = new JLabel( "Nom" );
		this.txtNom = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( txtNom );
		txtNom.setText( "Commande" );
		panelNom.setMaximumSize( new Dimension( Integer.MAX_VALUE, 45 ) );

		JPanel panelVisibilite = new JPanel( new BorderLayout() );
		StyleOutils.setBackground( panelVisibilite, null );
		JLabel lblVisibilite = new JLabel( "Visibilité" );

		this.cmbVisibilite = StyleOutils.getCombo();
		this.cmbVisibilite.setRenderer( StyleOutils.getLstCellRend() );

		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PUBLIC ) );
		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PRIVATE ) );
		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PROTECTED ) );
		this.cmbVisibilite.addItem( new PanelChoixVisibilite( this, Visibilite.PACKAGE ) );
		panelVisibilite.setMaximumSize( new Dimension( Integer.MAX_VALUE, 45 ) );

		PanelChampTags panelStereotypes = new PanelChampTags( "Stéréotype", new GestionTag()
		{
			@Override
			public void addTag( String tag )
			{
				panelConfiguration.addStereotypeClasse( tag );
			}


			@Override
			public void setTag( int idxTag, String tag )
			{
				panelConfiguration.setStereotypeClasse( idxTag, tag );
			}


			@Override
			public void removeTag( String tag )
			{
				panelConfiguration.removeStereotypeClasse( tag );
			}
		}, this.txtNom.getPreferredSize() );

		PanelChampTags panelProprietes = new PanelChampTags( "Propriété", new GestionTag()
		{
			@Override
			public void addTag( String tag )
			{
				panelConfiguration.addProprieteClasse( tag );
			}


			@Override
			public void setTag( int idxTag, String tag )
			{
				panelConfiguration.setProprieteClasse( idxTag, tag );
			}


			@Override
			public void removeTag( String tag )
			{
				panelConfiguration.removeProprieteClasse( tag );
			}
		}, this.txtNom.getPreferredSize() );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		panelNom.add( lblNom, BorderLayout.WEST );
		panelNom.add( this.txtNom, BorderLayout.EAST );

		panelVisibilite.add( lblVisibilite, BorderLayout.WEST );
		panelVisibilite.add( this.cmbVisibilite, BorderLayout.EAST );

		this.add( panelNom );
		this.add( panelVisibilite );
		this.add( panelStereotypes );
		this.add( panelProprietes );

		/*---------------------------*/
		// Activation des composants //
		/*---------------------------*/
		this.txtNom.addActionListener( this );
		this.cmbVisibilite.addActionListener( this );
	}


<<<<<<< HEAD
        JLabel lblVisibilite = new JLabel("Visibilite");
=======
	@Override
	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.txtNom )
			this.panelConfiguration.setNomClasse( this.txtNom.getText() );
>>>>>>> main

		if ( e.getSource() == this.cmbVisibilite )
			this.panelConfiguration.setVisibiliteDeclaration( ((PanelChoixVisibilite) this.cmbVisibilite.getSelectedItem()).getVisibilite().getVisibilite() );
	}
}
