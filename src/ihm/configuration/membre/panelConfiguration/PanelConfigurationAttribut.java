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
import src.ihm.configuration.membre.btnMembre.BtnAttribut;
import src.metier.Visibilite;

public class PanelConfigurationAttribut extends PanelConfigurationMembre implements ActionListener
{
	private BtnAttribut				btnAttribut;

	private JTextField				txtNom;
	private JTextField				txtType;
	private JComboBox<PanelChoix>	cmbVisibilite;

	public PanelConfigurationAttribut(BtnAttribut btnAttribut)
	{
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.btnAttribut = btnAttribut;

		StyleOutils.setBackground( this, null );

		JPanel panelNom = new JPanel( new BorderLayout() );
		StyleOutils.setBackground( panelNom, null );
		JLabel lblNom = new JLabel( "Nom" );
		this.txtNom = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( this.txtNom );

		///////////////////////////////////

		JPanel panelType = new JPanel( new BorderLayout() );
		StyleOutils.setBackground( panelType, null );
		JLabel lblType = new JLabel( "Type" );
		this.txtType = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( this.txtType );

		///////////////////////////////////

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
				btnAttribut.addStereotypeAttribut( tag );
			}


			@Override
			public void setTag( int idxTag, String tag )
			{
				btnAttribut.setStereotypeAttribut( idxTag, tag );
			}


			@Override
			public void removeTag( String tag )
			{
				btnAttribut.removeStereotypeAttribut( tag );
			}
		}, this.txtNom.getPreferredSize() );

		PanelChampTags panelProprietes = new PanelChampTags( "Propriété", new GestionTag()
		{
			@Override
			public void addTag( String tag )
			{
				btnAttribut.addProprieteAttribut( tag );
			}


			@Override
			public void setTag( int idxTag, String tag )
			{
				btnAttribut.setProprieteAttribut( idxTag, tag );
			}


			@Override
			public void removeTag( String tag )
			{
				btnAttribut.removeProprieteAttribut( tag );
			}
		}, this.txtNom.getPreferredSize() );

		///////////////////////////////////

		panelNom.add( lblNom, BorderLayout.WEST );
		panelNom.add( this.txtNom, BorderLayout.EAST );

		panelType.add( lblType, BorderLayout.WEST );
		panelType.add( this.txtType, BorderLayout.EAST );

		panelVisibilite.add( lblVisibilite, BorderLayout.WEST );
		panelVisibilite.add( this.cmbVisibilite, BorderLayout.EAST );

		this.add( panelNom );
		this.add( panelType );
		this.add( panelVisibilite );
		this.add( panelStereotypes );
		this.add( panelProprietes );

		this.txtNom.addActionListener( this );
		this.txtType.addActionListener( this );
		this.cmbVisibilite.addActionListener( this );
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.txtNom )
			this.btnAttribut.setNomAttribut( this.txtNom.getText() );
		if ( e.getSource() == this.txtType )
			this.btnAttribut.setTypeAttribut( this.txtType.getText() );
		if ( e.getSource() == this.cmbVisibilite )
			this.btnAttribut.setVisibiliteAttribut( ((PanelChoixVisibilite) this.cmbVisibilite.getSelectedItem()).getVisibilite().getVisibilite() );
	}
}
