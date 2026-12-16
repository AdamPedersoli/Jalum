package src.ihm.configuration;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JTextField;

import src.ihm.StyleOutils;
import src.ihm.composants.BtnSupprimer;


public class PanelTag extends JPanel implements ActionListener
{
	private PanelTags		panelTags;
	private JTextField		txtTag;
	private BtnSupprimer	btnSupprimer;
	private String			tag;

	public PanelTag(PanelTags panelTags, String tag)
	{
		this.panelTags	= panelTags;
		this.tag		= tag;

		this.setLayout( new BorderLayout() );
		this.setBorder( BorderFactory.createEmptyBorder( 5, 0, 0, 0 ) );
		this.setMaximumSize( new Dimension( Integer.MAX_VALUE, 45 ) );
		StyleOutils.setBackground( this, null );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		JPanel panelLigne = new JPanel( new BorderLayout( 5, 0 ) );
		StyleOutils.setBackground( panelLigne, null );

		this.txtTag = StyleOutils.getTxt();
		StyleOutils.addSyleTxt( this.txtTag );
		this.txtTag.setText( tag );

		this.btnSupprimer = new BtnSupprimer();

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		panelLigne.setPreferredSize( this.txtTag.getPreferredSize() );

		panelLigne.add( this.txtTag, BorderLayout.CENTER );
		panelLigne.add( this.btnSupprimer, BorderLayout.EAST );

		this.add( panelLigne, BorderLayout.EAST );

		/*---------------------------*/
		// Activation des composants //
		/*---------------------------*/
		this.txtTag.addActionListener( this );
		this.btnSupprimer.addActionListener( this );
	}


	public String getTag()
	{
		return this.tag;
	}


	public void focuser()
	{
		this.txtTag.requestFocusInWindow();
	}


	@Override
	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.txtTag )
		{
			String nouveau = this.txtTag.getText().trim();
			if ( !nouveau.isEmpty() && !nouveau.equals( this.tag ) )
			{
				this.tag = nouveau;
				this.panelTags.setTag( this, this.tag );
			}
		}

		if ( e.getSource() == this.btnSupprimer )
			this.panelTags.supprimerTag( this );
	}
}
