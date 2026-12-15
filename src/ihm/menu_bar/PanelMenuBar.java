package src.ihm.menu_bar;

import java.awt.FlowLayout;
import java.awt.event.*;
import javax.swing.JFileChooser;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.filechooser.FileNameExtensionFilter;
import src.ihm.Frame;
import src.ihm.StyleOutils;

public class PanelMenuBar extends JPanel implements ActionListener
{
	private Frame		frame;

	private BtnMenuBar	btnImporter;
	private BtnMenuBar	btnEnregistrer;
	private BtnMenuBar	btnEnregistrerSous;
	private BtnMenuBar  btnLiaison;


	public PanelMenuBar(Frame frame)
	{
		this.frame = frame;


		StyleOutils.setBackground( this, null );

		StyleOutils.addStyleBorder( this, 1, 1, 0, 1 );
		this.setLayout( new FlowLayout( FlowLayout.LEFT, 15, 15 ) );


		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.btnImporter 		= new BtnMenuBar("Importer" );
		this.btnEnregistrer 	= new BtnMenuBar("Enregistrer" );
		this.btnEnregistrerSous = new BtnMenuBar("Enregistrer Sous");
		this.btnLiaison			= new BtnMenuBar("Choix Liaison");

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add(btnImporter);
		this.add(btnEnregistrer);
		this.add(btnEnregistrerSous);
		this.add(btnLiaison);


		/*---------------------------*/
		// Activation des composants //
		/*---------------------------*/
		this.btnImporter.addActionListener(this);
		this.btnEnregistrer.addActionListener(this);
		this.btnEnregistrerSous.addActionListener(this);
		this.btnLiaison.addActionListener(this);
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.btnImporter )
		{

			JFileChooser selecteur = createJFileChooser( "Importer un fichier XML" );


			int resultat = selecteur.showOpenDialog( this );


			if ( resultat == JFileChooser.APPROVE_OPTION )
				this.frame.scannerFichier( selecteur.getSelectedFile() );

		}
		if ( e.getSource() == this.btnEnregistrer )
		{
			this.frame.enregistrer();
		}
		if ( e.getSource() == this.btnEnregistrerSous )
		{
			JFileChooser selecteur = createJFileChooser( "Enregistrer sous" );
			int resultat = selecteur.showSaveDialog( this );

			if ( resultat == JFileChooser.APPROVE_OPTION )
				this.frame.enregistrerSous( selecteur.getSelectedFile() );
		}
		if ( e.getSource() == this.btnLiaison )
		{
			this.frame.changerChoixLiaisons();
		}
	}


	public JFileChooser createJFileChooser( String dialogTitle )
	{
		StyleOutils.setTextFR();

		JFileChooser selecteur = new JFileChooser();

		FileNameExtensionFilter filtre = new FileNameExtensionFilter( "Fichiers XML (*.xml)", "xml" );


		selecteur.setFileFilter( filtre );
		selecteur.setAcceptAllFileFilterUsed( false );
		selecteur.setDialogTitle( dialogTitle );

		return selecteur;
	}
}
