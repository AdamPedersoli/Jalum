package src.ihm.configuration;

import java.awt.BorderLayout;
import java.awt.Dimension;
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
import src.metier.Visibilite;

public class PanelInfo extends JPanel implements ActionListener, GestionTag
{
	private PanelConfiguration		panelConfiguration;

	private JTextField				txtNom;
	private JComboBox<PanelChoix>	cmbVisibilite;

	public PanelInfo(PanelConfiguration panelConfiguration)
	{
		this.panelConfiguration = panelConfiguration;

		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );

		JPanel panelNom = new JPanel( new BorderLayout() );
		StyleOutils.setBackground( panelNom, null );
		panelNom.setMaximumSize( new Dimension( Integer.MAX_VALUE, 45 ) );

		JLabel lblNom = new JLabel( "Nom" );
		this.txtNom = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( this.txtNom );

		///////////////////////////////////

		JPanel panelVisibilite = new JPanel( new BorderLayout() );
		StyleOutils.setBackground( panelVisibilite, null );
		panelVisibilite.setMaximumSize( new Dimension( Integer.MAX_VALUE, 45 ) );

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

		///////////////////////////////////

		panelNom.add( lblNom, BorderLayout.WEST );
		panelNom.add( this.txtNom, BorderLayout.EAST );

		panelVisibilite.add( lblVisibilite, BorderLayout.WEST );
		panelVisibilite.add( this.cmbVisibilite, BorderLayout.EAST );

		this.add( panelNom );
		this.add( panelVisibilite );
		this.add( panelStereotypes );
		this.add( panelProprietes );

		this.txtNom.addActionListener( this );
		this.cmbVisibilite.addActionListener( this );
	}


	@Override
	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.txtNom )
			this.panelConfiguration.setNomClasse( this.txtNom.getText() );
		if ( e.getSource() == this.cmbVisibilite )
			this.panelConfiguration.setVisibiliteDeclaration( ((PanelChoixVisibilite) cmbVisibilite.getSelectedItem()).getVisibilite().getVisibilite() );
	}


	@Override
	public void addTag( String type, String tag )
	{
		if ( type.equals( "stereotype" ) )
			this.panelConfiguration.addStereotypeClasse( tag );
		else
			this.panelConfiguration.addProprieteClasse( tag );
	}


	@Override
	public void setTag( String type, int idxTag, String tag )
	{
		if ( type.equals( "stereotype" ) )
			this.panelConfiguration.setStereotypeClasse( idxTag, tag );
		else
			this.panelConfiguration.setProprieteClasse( idxTag, tag );
	}


	@Override
	public void removeTag( String type, String tag )
	{
		if ( type.equals( "stereotype" ) )
			this.panelConfiguration.removeStereotypeClasse( tag );
		else
			this.panelConfiguration.removeProprieteClasse( tag );
	}
}
