package src.ihm.configuration.editeurs;

import src.ihm.composants.BtnSupprimer;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import src.ihm.StyleOutils;
import src.ihm.composants.SectionDepliable;

public class EditeurParametre extends JPanel implements ActionListener
{
	private static final Color	COULEUR_FOND	= new Color( 245, 245, 245 );

	private EditeurMembre		editeurParent;
	private SectionDepliable	sectionParametres;
	private boolean				avecType;

	private BtnSupprimer btnSupprimer;

	private JTextField			txtNom;
	private JTextField			txtType;

	public EditeurParametre(EditeurMembre editeurParent, SectionDepliable sectionParametres, boolean avecType)
	{
		this.editeurParent = editeurParent;
		this.sectionParametres = sectionParametres;
		this.avecType = avecType;

		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );
		this.setBackground( COULEUR_FOND );
		this.setOpaque( false );
		this.setBorder( BorderFactory.createEmptyBorder( 6, 8, 6, 8 ) );
		this.setMaximumSize( new Dimension( Integer.MAX_VALUE, this.avecType ? 120 : 80 ) );

		JLabel lblTitre = new JLabel( "Parametre" );
		StyleOutils.addStyleTxtBold( lblTitre );

		this.btnSupprimer = new BtnSupprimer();
		this.btnSupprimer.addActionListener( this );

		JPanel panelTitre = new JPanel( new BorderLayout() );
		panelTitre.setOpaque( false );

		panelTitre.add( lblTitre, BorderLayout.WEST );
		panelTitre.add( this.btnSupprimer, BorderLayout.EAST );

		this.add( panelTitre );

		this.txtNom = this.creerChampCompact();
		JPanel panelNom = this.creerLigne( "Nom", this.txtNom );

		this.add( panelNom );

		this.txtNom.addActionListener( this );

		if ( this.avecType )
		{
			this.txtType = this.creerChampCompact();
			JPanel panelType = this.creerLigne( "Type", this.txtType );

			this.add( panelType );
			this.txtType.addActionListener( this );
		}
	}


	private JTextField creerChampCompact()
	{
		JTextField txt = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( txt );
		txt.setPreferredSize( new Dimension( 135, 32 ) );
		return txt;
	}


	private JPanel creerLigne( String libelle, JTextField champ )
	{
		JPanel panelLigne = new JPanel( new BorderLayout( 8, 0 ) );
		panelLigne.setOpaque( false );
		panelLigne.setAlignmentX( Component.LEFT_ALIGNMENT );
		panelLigne.setBorder( BorderFactory.createEmptyBorder( 4, 0, 0, 0 ) );
		panelLigne.setMaximumSize( new Dimension( Integer.MAX_VALUE, 38 ) );

		panelLigne.add( new JLabel( libelle ), BorderLayout.WEST );
		panelLigne.add( champ, BorderLayout.EAST );

		return panelLigne;
	}


	public void chargerParametre( String nom, String type )
	{
		this.txtNom.setText( nom != null ? nom : "" );

		if ( this.avecType && this.txtType != null )
			this.txtType.setText( type != null ? type : "" );
	}


	@Override
	protected void paintComponent( Graphics g )
	{
		StyleOutils.dessinerArrondi( g, this );
		super.paintComponent( g );
	}

	private int getIndexParametre()
	{
		return this.sectionParametres.getIndexComposant( this );
	}

	@Override
	public void actionPerformed( ActionEvent e )
	{
		int idxParametre = this.sectionParametres.getIndexComposant( this );
		if ( idxParametre == -1 )
			return;

		if ( e.getSource() == this.txtNom )
			this.editeurParent.onNomParametreChange( idxParametre, this.txtNom.getText() );

		if ( this.avecType && e.getSource() == this.txtType )
			this.editeurParent.onTypeParametreChange( idxParametre, this.txtType.getText() );

		if ( e.getSource() == this.btnSupprimer )
		{
			this.editeurParent.supprimerParametre( idxParametre );
			this.sectionParametres.supprimerComposant( this );
		}
	}
}
