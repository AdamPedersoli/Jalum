package src.ihm.configuration;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import src.ihm.StyleOutils;
import src.ihm.configuration.btnFleche.BtnFleche;

public class PanelChampTags extends JPanel implements ActionListener
{
	private String		type;
	private GestionTag	gestionTag;
	private JTextField	txtSaisie;
	private BtnFleche	btnFleche;
	private PanelTags	panelListeTags;

	public PanelChampTags(String type, String libelle, GestionTag gestionTag, Dimension dimChamp)
	{
		this.type = type;
		this.gestionTag = gestionTag;

		StyleOutils.setBackground( this, null );
		this.setLayout( new BoxLayout( this, BoxLayout.Y_AXIS ) );

		JPanel panelLigne = new JPanel( new BorderLayout() );
		StyleOutils.setBackground( panelLigne, null );
		panelLigne.setMaximumSize( new Dimension( Integer.MAX_VALUE, 45 ) );

		JLabel lblTitre = new JLabel( libelle );

		JPanel panelSaisie = new JPanel( new BorderLayout( 5, 0 ) );
		StyleOutils.setBackground( panelSaisie, null );

		this.txtSaisie = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( this.txtSaisie );

		this.panelListeTags = new PanelTags( type, gestionTag );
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


	@Override
	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.txtSaisie )
		{
			String txt = this.txtSaisie.getText().trim();
			if ( !txt.isEmpty() && !this.panelListeTags.contientTag( txt ) )
			{
				this.gestionTag.addTag( this.type, txt );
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
