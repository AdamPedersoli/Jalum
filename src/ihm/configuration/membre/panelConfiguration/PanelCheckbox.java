package src.ihm.configuration.membre.panelConfiguration;

import java.awt.FlowLayout;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import src.ihm.StyleOutils;

public class PanelCheckbox extends JPanel
{
	private JCheckBox cb;

	public PanelCheckbox( String nom )
	{
		this.setLayout( new FlowLayout( FlowLayout.LEFT ) );
		StyleOutils.setBackground(this, null);

		this.cb = new JCheckBox();
        JLabel lbl = new JLabel(nom);

		this.add( this.cb );
		this.add( lbl );
	}

	public JCheckBox getCb()
	{
		return this.cb;
	}
}
