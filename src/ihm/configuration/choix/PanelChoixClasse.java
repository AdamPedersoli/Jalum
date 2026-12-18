package src.ihm.configuration.choix;

import javax.swing.JLabel;

import src.ihm.StyleOutils;

public class PanelChoixClasse extends PanelChoix
{
	private String	nomClasse;
	private JLabel	lbl;

	public PanelChoixClasse(String nomClasse)
	{
		StyleOutils.setBackground( this, null );
		this.nomClasse = nomClasse != null ? nomClasse : "";
		this.lbl = new JLabel( this.nomClasse );

		this.add( this.lbl );
	}


	public String getNomClasse()
	{
		return this.nomClasse;
	}


	@Override
	public String toString()
	{
		return this.nomClasse;
	}
}
