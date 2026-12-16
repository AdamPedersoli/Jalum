package src.ihm.configuration.editeurs;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import src.ihm.StyleOutils;
import src.ihm.composants.SectionDepliable;

public class EditeurParametre extends JPanel implements ActionListener
{
	private EditeurMembre		editeurParent;
	private SectionDepliable	sectionParametres;
	private boolean				avecType;

	private JTextField			txtNom;
	private JTextField			txtType;

	public EditeurParametre(EditeurMembre editeurParent, SectionDepliable sectionParametres, boolean avecType)
	{
		this.editeurParent		= editeurParent;
		this.sectionParametres	= sectionParametres;
		this.avecType			= avecType;

		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		StyleOutils.setBackground( this, new Color( 245, 245, 245 ) );

		JPanel panelNom = new JPanel( new BorderLayout() );
		StyleOutils.setBackground( panelNom, new Color( 245, 245, 245 ) );
		JLabel lblNom = new JLabel( "Nom" );
		this.txtNom = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( this.txtNom );

		panelNom.add( lblNom, BorderLayout.WEST );
		panelNom.add( this.txtNom, BorderLayout.EAST );

		this.add( new JLabel( "Parametre" ) );
		this.add( panelNom );

		this.txtNom.addActionListener( this );

		if ( this.avecType )
		{
			JPanel panelType = new JPanel( new BorderLayout() );
			StyleOutils.setBackground( panelType, new Color( 245, 245, 245 ) );
			JLabel lblType = new JLabel( "Type" );
			this.txtType = StyleOutils.getTxt();
			StyleOutils.addSyleTxt( this.txtType );

			panelType.add( lblType, BorderLayout.WEST );
			panelType.add( this.txtType, BorderLayout.EAST );

			this.add( panelType );
			this.txtType.addActionListener( this );
		}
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
	}
}
