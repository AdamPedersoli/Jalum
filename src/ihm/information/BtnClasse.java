package src.ihm.information;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;

import src.Controleur;
import src.ihm.composants.ItemListeBtn;

public class BtnClasse extends ItemListeBtn implements ActionListener
{
	private static final ImageIcon	ICON_CLASSE	= new ImageIcon( BtnClasse.class.getResource( "/src/ihm/image/icon_classe.png" ) );

	private Controleur				ctrl;
	private int						idxClasse;

	public BtnClasse(Controleur ctrl, int idxClasse, String nomClasse)
	{
		super( nomClasse );
		this.ctrl		= ctrl;
		this.idxClasse	= idxClasse;

		this.fixerHauteurLigne( 50 );
		this.setIcone( new ImageIcon( ICON_CLASSE.getImage().getScaledInstance( 20, 20, Image.SCALE_SMOOTH ) ) );
		this.addActionListener( this );
	}


	public int getIdxClasse()
	{
		return this.idxClasse;
	}


	@Override
	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this )
		{
			if ( this.ctrl != null && this.estActif() )
				this.ctrl.selectionnerClasse( this.idxClasse );
		} else
		{
			super.actionPerformed( e );
		}
	}
}
