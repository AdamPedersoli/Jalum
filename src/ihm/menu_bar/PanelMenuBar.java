package src.ihm.menu_bar;

import java.awt.FlowLayout;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;
import src.ihm.Frame;
import src.ihm.StyleOutils;

public class PanelMenuBar extends JPanel implements ActionListener
{
	private Frame		frame;

	private BtnMenuBar	btnImporter;
	private BtnMenuBar	btnEnregistrer;
	private BtnMenuBar	btnEnregistrerSous;
	private BtnMenuBar	btnExporter;


	public PanelMenuBar(Frame frame)
	{
		this.frame = frame;


		StyleOutils.setBackground( this, null );

		StyleOutils.addStyleBorder( this, 1, 1, 0, 1 );
		this.setLayout( new FlowLayout( FlowLayout.LEFT, 15, 15 ) );

		StyleOutils.setTxtChooserFr();
		
		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.btnImporter = new BtnMenuBar( "Importer" );
		this.btnEnregistrer = new BtnMenuBar( "Enregistrer" );
		this.btnEnregistrerSous = new BtnMenuBar( "Enregistrer Sous" );
		this.btnExporter = new BtnMenuBar( "Enregistrer Sous" );

		this.add( this.btnImporter );
		this.add( this.btnEnregistrer );
		this.add( this.btnEnregistrerSous );
		this.add( this.btnExporter );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		this.add( btnImporter );
		this.add( btnEnregistrer );
		this.add( btnEnregistrerSous );
		this.add( btnExporter );


		/*---------------------------*/
		// Activation des composants //
		/*---------------------------*/
		this.btnImporter.addActionListener( this );
		this.btnEnregistrer.addActionListener( this );
		this.btnEnregistrerSous.addActionListener( this );
		this.btnExporter.addActionListener( this );
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.btnImporter )
		{
			JFileChooser selecteur = new JFileChooser();
			FileNameExtensionFilter filtre = new FileNameExtensionFilter( "Fichiers XML (*.xml)", "xml" );

			selecteur.setFileFilter( filtre );
			selecteur.setAcceptAllFileFilterUsed( false );
			selecteur.setDialogTitle( "Importer un fichier XML" );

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
			JFileChooser selecteur = new JFileChooser();

			selecteur.setFileSelectionMode( JFileChooser.DIRECTORIES_ONLY );
			selecteur.setMultiSelectionEnabled(false);

			int resultat = selecteur.showOpenDialog( this );

			if ( resultat == JFileChooser.APPROVE_OPTION )
			{
				File dossier = selecteur.getSelectedFile();
				this.frame.enregistrerSous( dossier );
			}
		}

		if ( e.getSource() == this.btnExporter )
		{
			JFileChooser selecteur = new JFileChooser();

			selecteur.setFileSelectionMode( JFileChooser.DIRECTORIES_ONLY );
			selecteur.setMultiSelectionEnabled(false);

			int resultat = selecteur.showOpenDialog( this );

			if ( resultat == JFileChooser.APPROVE_OPTION )
			{
				File dossier = selecteur.getSelectedFile();
				try
				{
					this.frame.exporter( dossier );
				}
				catch ( IOException err ){}
			}
		}
	}
}