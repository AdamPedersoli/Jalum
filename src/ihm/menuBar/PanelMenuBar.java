package src.ihm.menuBar;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;
import src.Controleur;
import src.ihm.StyleOutils;

public class PanelMenuBar extends JPanel implements ActionListener
{
	private Controleur	ctrl;

	private BtnMenuBar	btnImporter;
	private BtnMenuBar	btnEnregistrer;
	private BtnMenuBar	btnEnregistrerSous;
	private BtnMenuBar	btnExporter;
	private BtnMenuBar	btnLiaison;
	private BtnMenuBar  btnPlacerAuto;

	public PanelMenuBar(Controleur ctrl)
	{
		this.ctrl = ctrl;

		StyleOutils.setBackground ( this, null );
		StyleOutils.addStyleBorder( this, 1, 1, 0, 1 );

		this.setLayout( new BorderLayout() );

		JPanel panelDroit  = new JPanel( new FlowLayout( FlowLayout.RIGHT, 15, 15 ) );
		StyleOutils.setBackground( panelDroit, null );

		JPanel panelGauche = new JPanel( new FlowLayout( FlowLayout.LEFT , 15, 15 ) );
		StyleOutils.setBackground( panelGauche, null );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		this.btnImporter = new BtnMenuBar( "Importer" );
		this.btnEnregistrer = new BtnMenuBar( "Enregistrer" );
		this.btnEnregistrerSous = new BtnMenuBar( "Enregistrer Sous" );
		this.btnExporter = new BtnMenuBar( "Exporter PDF" );

		this.btnPlacerAuto = new BtnMenuBar( "Placement automatique" );
		this.btnLiaison = new BtnMenuBar( "Choix Liaison" );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		panelDroit.add( this.btnImporter );
		panelDroit.add( this.btnEnregistrer );
		panelDroit.add( this.btnEnregistrerSous );
		panelDroit.add( this.btnExporter );

		panelGauche.add( this.btnPlacerAuto );		
		panelGauche.add( this.btnLiaison );

		this.add( panelDroit , BorderLayout.WEST );
		this.add( panelGauche, BorderLayout.EAST );


		/*---------------------------*/
		// Activation des composants //
		/*---------------------------*/
		this.btnImporter.addActionListener( this );
		this.btnEnregistrer.addActionListener( this );
		this.btnEnregistrerSous.addActionListener( this );
		this.btnExporter.addActionListener( this );
		this.btnLiaison.addActionListener( this );
		this.btnPlacerAuto.addActionListener( this );
	}


	public void actionPerformed( ActionEvent e )
	{
		if ( e.getSource() == this.btnImporter )
		{
			JFileChooser selecteur = this.createJFileChooser( "Importer un fichier XML" );
			int resultat = selecteur.showOpenDialog( this );

			if ( resultat == JFileChooser.APPROVE_OPTION )
				this.ctrl.scannerFichier( selecteur.getSelectedFile() );
		}
		else if ( e.getSource() == this.btnEnregistrer )
		{
			this.ctrl.enregistrer();
		}
		else if ( e.getSource() == this.btnEnregistrerSous )
		{
			JFileChooser selecteur = this.createJFileChooser( "Enregistrer sous" );
			int resultat = selecteur.showSaveDialog( this );

			if ( resultat == JFileChooser.APPROVE_OPTION )
				this.ctrl.enregistrerSous( selecteur.getSelectedFile() );
		}
		else if ( e.getSource() == this.btnExporter )
		{
			this.exporterPdf();
		}
		else if ( e.getSource() == this.btnLiaison )
		{
			this.ctrl.changerChoixLiaisons();
		}
		else if ( e.getSource() == this.btnPlacerAuto )
		{
			this.ctrl.disposerAutomatiquement();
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


	private void exporterPdf()
	{
		StyleOutils.setTextFR();

		JFileChooser selecteur = new JFileChooser();
		selecteur.setFileFilter( new FileNameExtensionFilter( "Fichiers PDF (*.pdf)", "pdf" ) );
		selecteur.setAcceptAllFileFilterUsed( false );
		selecteur.setDialogTitle( "Exporter en PDF" );

		if ( selecteur.showSaveDialog( this ) != JFileChooser.APPROVE_OPTION )
			return;

		File fichier = selecteur.getSelectedFile();
		if ( !fichier.getName().toLowerCase().endsWith( ".pdf" ) )
			fichier = new File( fichier.getAbsolutePath() + ".pdf" );

		try
		{
			this.ctrl.exporter( fichier );
		}
		catch (IOException err)
		{
			JOptionPane.showMessageDialog( this, "Export impossible : " + err.getMessage() );
		}
	}
}
