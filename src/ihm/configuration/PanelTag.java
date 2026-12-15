package src.ihm.configuration;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JTextField;

import src.ihm.StyleOutils;

public class PanelTag extends JPanel implements ActionListener
{
	private PanelTags		panelTags;
	private JTextField		txtValeur;
	private BtnSupprimer	btnSupprimer;
	private String			texteActuel;

	public PanelTag(PanelTags panelTags, String texte)
	{
		this.panelTags = panelTags;
		this.texteActuel = texte;

		this.setLayout( new FlowLayout( FlowLayout.LEFT, 4, 2 ) );
		StyleOutils.setBackground( this, new Color( 235, 238, 245 ) );
		this.setBorder( BorderFactory.createLineBorder( new Color( 180, 190, 210 ), 1, true ) );

		this.txtValeur = new JTextField( texte );
		this.txtValeur.setBorder( null );
		this.txtValeur.setOpaque( false );
		this.txtValeur.setPreferredSize( new Dimension( Math.max( 40, texte.length() * 8 ), 20 ) );

		this.btnSupprimer = new BtnSupprimer();

		this.add( this.txtValeur );
		this.add( this.btnSupprimer );

		this.txtValeur.addActionListener( this );
		this.btnSupprimer.addActionListener( this );
	}


	public String getTexte()
	{
		return this.texteActuel;
	}


	@Override
	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.btnSupprimer )
		{
			this.panelTags.supprimerTag( this );
		}
		else if ( e.getSource() == this.txtValeur )
		{
			String nouveauTexte = this.txtValeur.getText().trim();
			if ( !nouveauTexte.isEmpty() && !nouveauTexte.equals( this.texteActuel ) )
			{
				this.texteActuel = nouveauTexte;
				this.txtValeur.setPreferredSize( new Dimension( Math.max( 40, nouveauTexte.length() * 8 ), 20 ) );
				this.panelTags.modifierTag( this, nouveauTexte );
				this.revalidate();
				this.repaint();
			}
		}
	}
}
