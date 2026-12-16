package src.ihm.configuration;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import src.ihm.StyleOutils;
import src.ihm.composants.BtnFleche;

public class PanelChampTags extends JPanel implements ActionListener
{
	private GestionTag	gestionTag;
	private JTextField	txtSaisie;
	private BtnFleche	btnFleche;
	private PanelTags	panelListeTags;

	public PanelChampTags(String libelle, GestionTag gestionTag, Dimension dimChamp)
	{
		this.gestionTag = gestionTag;

		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );
		this.setAlignmentX( Component.LEFT_ALIGNMENT );

		JPanel panelLigne = new JPanel( new BorderLayout() );
		StyleOutils.setBackground( panelLigne, null );
		panelLigne.setAlignmentX( Component.LEFT_ALIGNMENT );
		panelLigne.setBorder( BorderFactory.createEmptyBorder( 2, 0, 2, 0 ) );
		panelLigne.setMaximumSize( new Dimension( Integer.MAX_VALUE, 44 ) );

		JLabel lblTitre = new JLabel( libelle );

		JPanel panelSaisie = new JPanel( new BorderLayout( 5, 0 ) );
		StyleOutils.setBackground( panelSaisie, null );

		this.txtSaisie = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( this.txtSaisie );

		this.panelListeTags = new PanelTags( gestionTag, dimChamp );
		this.btnFleche = new BtnFleche( this.panelListeTags );

		panelSaisie.setPreferredSize( dimChamp );
		panelSaisie.add( this.txtSaisie, BorderLayout.CENTER );
		panelSaisie.add( this.btnFleche, BorderLayout.EAST );

		panelLigne.add( lblTitre, BorderLayout.WEST );
		panelLigne.add( panelSaisie, BorderLayout.EAST );

		this.add( panelLigne );
		this.add( this.panelListeTags );

		this.txtSaisie.addActionListener( this );
	}


	public void chargerTags( List<String> lstTags )
	{
		this.panelListeTags.vider();

		if ( lstTags != null )
		{
			for ( String tag : lstTags )
				if ( tag != null && !tag.isBlank() )
					this.panelListeTags.ajouterTag( tag );
		}

		this.btnFleche.setActif( lstTags != null && !lstTags.isEmpty() );
		this.revalidate();
		this.repaint();
	}


	@Override
	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.txtSaisie )
		{
			String txt = this.txtSaisie.getText().trim();
			if ( !txt.isEmpty() && !this.panelListeTags.contientTag( txt ) )
			{
				this.gestionTag.addTag( txt );
				this.panelListeTags.ajouterTag( txt );
				this.btnFleche.setActif( true );
			}

			this.txtSaisie.setText( "" );
			this.txtSaisie.requestFocusInWindow();

			this.revalidate();
			this.repaint();
		}
	}
}
