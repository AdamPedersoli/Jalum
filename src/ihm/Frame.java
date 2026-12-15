package src.ihm;

import java.awt.BorderLayout;
import java.awt.Color;
<<<<<<< HEAD
import java.awt.Point;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.print.PrinterJob;
import java.io.ByteArrayOutputStream;
=======
import java.awt.Dimension;
import java.awt.Toolkit;
>>>>>>> main
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JScrollPane;

import src.Controleur;
import src.ihm.configuration.PanelConfiguration;
import src.ihm.information.PanelInformation;
import src.ihm.menu_bar.PanelMenuBar;
import src.ihm.vision.PanelVision;

public class Frame extends JFrame
{
	private Controleur					ctrl;
	private PanelVision					panelVision;

	private List<PanelConfiguration>	lstPanelConfiguration;

	public Frame(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.lstPanelConfiguration = new ArrayList<PanelConfiguration>();

		this.setExtendedState( JFrame.MAXIMIZED_BOTH );
		this.setLayout( new BorderLayout() );
		this.setBackground( Color.WHITE );
<<<<<<< HEAD
		this.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
=======
		this.setMinimumSize( Toolkit.getDefaultToolkit().getScreenSize() );
>>>>>>> main

		PanelMenuBar panelMenuBar;
		PanelConfiguration panelConfiguration;
		PanelInformation panelInformation;
		JScrollPane scrollPane;

		for ( int cpt = 0 ; cpt < this.getSizeClasse() ; cpt++ )
			this.lstPanelConfiguration.add( new PanelConfiguration( this ) );

		/*-------------------------*/
		// Creation des composants //
		/*-------------------------*/
		panelMenuBar = new PanelMenuBar( this );
		panelConfiguration = new PanelConfiguration( this );
		this.lstPanelConfiguration.add( panelConfiguration );

		panelInformation = new PanelInformation( this );
		this.panelVision = new PanelVision( this );

		scrollPane = new JScrollPane( this.panelVision );
		scrollPane.setBorder( null );

		/*-------------------------------*/
		// Positionnement des composants //
		/*-------------------------------*/
		panelConfiguration.setPreferredSize( new Dimension( 350, 0 ) );

		this.add( panelMenuBar, BorderLayout.NORTH );
		this.add( panelConfiguration, BorderLayout.EAST );
		this.add( scrollPane, BorderLayout.CENTER );
		this.add( panelInformation, BorderLayout.WEST );

		this.setVisible( true );
	}


	public void scannerFichier( File path )
	{
		this.ctrl.scannerFichier( path );
	}

	public void enregistrer()
	{
		this.ctrl.enregistrer();
	}

	public void enregistrerSous( File path )
	{
		this.ctrl.enregistrerSous( path );
	}
	
	public void exporter( File path ) throws IOException
	{
		int padding = 20;
		
		Point coordDeb = new Point( panelVision.getWidth(), panelVision.getHeight() );
		Point coordFin = new Point( 0, 0 );

		for ( int cpt = 0 ; cpt <  this.panelVision.getSizeBloc() ; cpt++ )
		{
			int x = panelVision.getXBloc(cpt);
			int y = panelVision.getYBloc(cpt);
			int xFin = x + panelVision.getWidth(cpt);
			int yFin = y + panelVision.getHeight(cpt);

			if (coordDeb.getX() > x)
				coordDeb.setLocation(x, coordDeb.getY());

			if (coordDeb.getY() > y)
				coordDeb.setLocation(coordDeb.getX(), y);

			if (coordFin.getX() < xFin)
				coordFin.setLocation(xFin, coordFin.getY());

			if (coordFin.getY() < yFin)
				coordFin.setLocation(coordFin.getX(), yFin);
		}

		coordDeb.setLocation( coordDeb.getX() - padding, coordDeb.getY() - padding );
		coordFin.setLocation( coordFin.getX() + padding, coordFin.getY() + padding );

		int largeur = (int)( coordFin.getX() - coordDeb.getX() ); 
		int hauteur = (int)( coordFin.getY() - coordDeb.getY() ); 

		BufferedImage image = new BufferedImage( largeur, 
		                                         hauteur,
												 BufferedImage.TYPE_INT_RGB );
			
		Graphics2D g2d = image.createGraphics();
		g2d.translate(-coordDeb.getX(), -coordDeb.getY());
        this.panelVision.printAll(g2d);
        g2d.dispose();

	    ByteArrayOutputStream donneesImage = new ByteArrayOutputStream();

		for (int y = 0; y < hauteur; y++)
        	for ( int x = 0 ; x < largeur ; x++ )
			{
				int pixel = image.getRGB(x, y);

				donneesImage.write( ( pixel >> 16 ) & 0xFF );
				donneesImage.write( ( pixel >> 8  ) & 0xFF );
				donneesImage.write(   pixel         & 0xFF );
			}

        byte[] pixels = donneesImage.toByteArray();

		String contenu = "q\n"
			+ largeur + " 0 0 " + hauteur + " 0 0 cm\n"
			+ "/Image1 Do\n"
			+ "Q\n";

		byte[] contenuBytes = contenu.getBytes(StandardCharsets.US_ASCII);
        ByteArrayOutputStream pdf = new ByteArrayOutputStream();
		int[] positions = new int[6];

        ecrire(pdf, "%PDF-1.4\n");

        // Objet 1 : Catalog
        positions[1] = pdf.size();
        ecrire(pdf, "1 0 obj\n");
        ecrire(pdf, "<< /Type /Catalog /Pages 2 0 R >>\n");
        ecrire(pdf, "endobj\n");

        // Objet 2 : Pages
        positions[2] = pdf.size();
        ecrire(pdf, "2 0 obj\n");
        ecrire(pdf, "<< /Type /Pages /Kids [3 0 R] /Count 1 >>\n");
        ecrire(pdf, "endobj\n");

        // Objet 3 : Page
        positions[3] = pdf.size();
        ecrire(pdf, "3 0 obj\n");
        ecrire(pdf, "<< /Type /Page /Parent 2 0 R\n");
        ecrire(pdf, "/MediaBox [0 0 " + largeur + " " + hauteur + "]\n");
        ecrire(pdf, "/Resources << /XObject << /Image1 5 0 R >> >>\n");
        ecrire(pdf, "/Contents 4 0 R >>\n");
        ecrire(pdf, "endobj\n");

        // Objet 4 : Content
        positions[4] = pdf.size();
        ecrire(pdf, "4 0 obj\n");
        ecrire(pdf, "<< /Length " + contenuBytes.length + " >>\n");
        ecrire(pdf, "stream\n");
        pdf.write(contenuBytes);
        ecrire(pdf, "endstream\n");
        ecrire(pdf, "endobj\n");

        // Objet 5 : Image
        positions[5] = pdf.size();
        ecrire(pdf, "5 0 obj\n");
        ecrire(pdf, "<< /Type /XObject\n");
        ecrire(pdf, "/Subtype /Image\n");
        ecrire(pdf, "/Width " + largeur + "\n");
        ecrire(pdf, "/Height " + hauteur + "\n");
        ecrire(pdf, "/ColorSpace /DeviceRGB\n");
        ecrire(pdf, "/BitsPerComponent 8\n");
        ecrire(pdf, "/Length " + pixels.length + " >>\n");
        ecrire(pdf, "stream\n");

        pdf.write(pixels);

        ecrire(pdf, "\nendstream\n");
        ecrire(pdf, "endobj\n");

        // 7. Table xref
        int positionXref = pdf.size();

        ecrire(pdf, "xref\n");
        ecrire(pdf, "0 6\n");
        ecrire(pdf, "0000000000 65535 f \n");

        for (int i = 1; i <= 5; i++)
        {
            ecrire(pdf, String.format("%010d 00000 n \n", positions[i]));
        }

        // 8. Trailer
        ecrire(pdf, "trailer\n");
        ecrire(pdf, "<< /Size 6 /Root 1 0 R >>\n");
        ecrire(pdf, "startxref\n");
        ecrire(pdf, positionXref + "\n");
        ecrire(pdf, "%%EOF");

        // 9. Enregistrement du PDF
        try ( FileOutputStream fichier = new FileOutputStream( path ) )
        {
            pdf.writeTo(fichier);
        }
    }

	private static void ecrire(ByteArrayOutputStream flux, String texte) throws IOException
    {
        flux.write(texte.getBytes(StandardCharsets.US_ASCII));
    }

	public void enregistrer()
	{
		this.ctrl.enregistrer();
	}


	public void enregistrerSous( File path )
	{
		this.ctrl.enregistrerSous( path );
	}


	private int getIdxClasse( PanelConfiguration panelConfig )
	{
		return lstPanelConfiguration.indexOf( panelConfig );
	}


	public void viderVision()
	{
		this.panelVision.vider();
	}


	public void addClasse( String nom, String stereotype, boolean estAbstraite, List<String> lstConstantes, List<String> lstAttributs,
		List<String> lstConstructeurs, List<String> lstMethodes )
	{
		this.panelVision.addClasse( nom, stereotype, estAbstraite, lstConstantes, lstAttributs, lstConstructeurs, lstMethodes );
	}

	// -------------------------------- //
	// Modification de la classe Projet //
	// -------------------------------- //

	public String getNomProjet()
	{
		return this.ctrl.getNomProjet();
	}

	// -------------------------------- //
	// Modification de la classe Classe //
	// -------------------------------- //

	public int getSizeClasse()
	{
		return this.ctrl.getSizeClasse();
	}

	public void setNomClasse( PanelConfiguration panelConfig, String nomClasse )
	{
		this.ctrl.setNomClasse( this.getIdxClasse( panelConfig ), nomClasse );
	}

<<<<<<< HEAD
	public String getNomClasse( int idxClasse )
	{
		return this.ctrl.getNomClasse( idxClasse );
	}

=======
>>>>>>> main

	public void setVisibiliteClasse( PanelConfiguration panelConfig, char visibilite )
	{
		this.ctrl.setVisibiliteClasse( this.getIdxClasse( panelConfig ), visibilite );
	}


	public void addProprieteClasse( PanelConfiguration panelConfig, String propriete )
	{
		this.ctrl.addProprieteClasse( this.getIdxClasse( panelConfig ), propriete );
	}


	public void setProprieteClasse( PanelConfiguration panelConfig, int idxPropriete, String propriete )
	{
		this.ctrl.setProprieteClasse( this.getIdxClasse( panelConfig ), idxPropriete, propriete );
	}


	public void removeProprieteClasse( PanelConfiguration panelConfig, String propriete )
	{
		this.ctrl.removeProprieteClasse( this.getIdxClasse( panelConfig ), propriete );
	}


	public void addStereotypeClasse( PanelConfiguration panelConfig, String stereotype )
	{
		this.ctrl.addStereotypeClasse( this.getIdxClasse( panelConfig ), stereotype );
	}


	public void setStereotypeClasse( PanelConfiguration panelConfig, int idxStereotype, String stereotype )
	{
		this.ctrl.setStereotypeClasse( this.getIdxClasse( panelConfig ), idxStereotype, stereotype );
	}


	public void removeStereotypeClasse( PanelConfiguration panelConfig, String stereotype )
	{
		this.ctrl.removeStereotypeClasse( this.getIdxClasse( panelConfig ), stereotype );
	}

	// -------------------------------------- //
	// Modification de la classe Constructeur //
	// -------------------------------------- //


	public void addConstructeur( PanelConfiguration panelConfig )
	{
		this.ctrl.addConstructeur( this.getIdxClasse( panelConfig ) );
	}


	public void setVisibiliteConstructeur( PanelConfiguration panelConfig, int idxConstructeur, char visibilite )
	{
		this.ctrl.setVisibiliteConstructeur( this.getIdxClasse( panelConfig ), idxConstructeur, visibilite );
	}

	// ----------------------------------- //
	// Modification de la classe Parametre //


	public void addParametreConstructeur( PanelConfiguration panelConfig, int idxConstructeur )
	{
		this.ctrl.addParametreConstructeur( this.getIdxClasse( panelConfig ), idxConstructeur );
	}


	public void setNomParametreConstructeur( PanelConfiguration panelConfig, int idxConstructeur, int idxParametre, String nomParametre )
	{
		this.ctrl.setNomParametreConstructeur( this.getIdxClasse( panelConfig ), idxConstructeur, idxParametre, nomParametre );
	}


	public void setTypeParametreConstructeur( PanelConfiguration panelConfig, int idxConstructeur, int idxParametre, String typeParametre )
	{
		this.ctrl.setTypeParametreConstructeur( this.getIdxClasse( panelConfig ), idxConstructeur, idxParametre, typeParametre );
	}

	// --------------------------------- //
	// Modification de la classe Methode //
	// --------------------------------- //


	public void addMethode( PanelConfiguration panelConfig )
	{
		this.ctrl.addMethode( this.getIdxClasse( panelConfig ) );
	}


	public void setNomMethode( PanelConfiguration panelConfig, int idxMethode, String nomMethode )
	{
		this.ctrl.setNomMethode( this.getIdxClasse( panelConfig ), idxMethode, nomMethode );
	}


	public void setVisibiliteMethode( PanelConfiguration panelConfig, int idxMethode, char visibilite )
	{
		this.ctrl.setVisibiliteMethode( this.getIdxClasse( panelConfig ), idxMethode, visibilite );
	}


	public void setTypeRetourMethode( PanelConfiguration panelConfig, int idxMethode, String typeRetour )
	{
		this.ctrl.setTypeRetourMethode( this.getIdxClasse( panelConfig ), idxMethode, typeRetour );
	}

	// ----------------------------------- //
	// Modification de la classe Parametre //


	public void addParametreMethode( PanelConfiguration panelConfig, int idxMethode )
	{
		this.ctrl.addParametreMethode( this.getIdxClasse( panelConfig ), idxMethode );
	}


	public void setNomParametreMethode( PanelConfiguration panelConfig, int idxMethode, int idxParametre, String nomParametre )
	{
		this.ctrl.setNomParametreMethode( this.getIdxClasse( panelConfig ), idxMethode, idxParametre, nomParametre );
	}


	public void setTypeParametreMethode( PanelConfiguration panelConfig, int idxMethode, int idxParametre, String typeParametre )
	{
		this.ctrl.setTypeParametreMethode( this.getIdxClasse( panelConfig ), idxMethode, idxParametre, typeParametre );
	}


	public void addProprieteMethode( PanelConfiguration panelConfig, int idxMethode, String propriete )
	{
		this.ctrl.addProprieteMethode( this.getIdxClasse( panelConfig ), idxMethode, propriete );
	}


	public void setProprieteMethode( PanelConfiguration panelConfig, int idxMethode, int idxPropriete, String propriete )
	{
		this.ctrl.setProprieteMethode( this.getIdxClasse( panelConfig ), idxMethode, idxPropriete, propriete );
	}


	public void removeProprieteMethode( PanelConfiguration panelConfig, int idxMethode, String propriete )
	{
		this.ctrl.removeProprieteMethode( this.getIdxClasse( panelConfig ), idxMethode, propriete );
	}


	public void addStereotypeMethode( PanelConfiguration panelConfig, int idxMethode, String stereotype )
	{
		this.ctrl.addStereotypeMethode( this.getIdxClasse( panelConfig ), idxMethode, stereotype );
	}


	public void setStereotypeMethode( PanelConfiguration panelConfig, int idxMethode, int idxStereotype, String stereotype )
	{
		this.ctrl.setStereotypeMethode( this.getIdxClasse( panelConfig ), idxMethode, idxStereotype, stereotype );
	}


	public void removeStereotypeMethode( PanelConfiguration panelConfig, int idxMethode, String stereotype )
	{
		this.ctrl.removeStereotypeMethode( this.getIdxClasse( panelConfig ), idxMethode, stereotype );
	}

	// ---------------------------------- //
	// Modification de la classe Attribut //
	// ---------------------------------- //


	public void addAttribut( PanelConfiguration panelConfiguration )
	{
		this.ctrl.addAttribut( this.getIdxClasse( panelConfiguration ) );
	}


	public void setNomAttribut( PanelConfiguration panelConfig, int idxAttribut, String nomAttribut )
	{
		this.ctrl.setNomAttribut( this.getIdxClasse( panelConfig ), idxAttribut, nomAttribut );
	}


	public void setTypeAttribut( PanelConfiguration panelConfig, int idxAttribut, String typeAttribut )
	{
		this.ctrl.setTypeAttribut( this.getIdxClasse( panelConfig ), idxAttribut, typeAttribut );
	}


	public void setVisibiliteAttribut( PanelConfiguration panelConfig, int idxAttribut, char visibilite )
	{
		this.ctrl.setVisibiliteAttribut( this.getIdxClasse( panelConfig ), idxAttribut, visibilite );
	}


	public void addProprieteAttribut( PanelConfiguration panelConfig, int idxAttribut, String propriete )
	{
		this.ctrl.addProprieteAttribut( this.getIdxClasse( panelConfig ), idxAttribut, propriete );
	}


	public void setProprieteAttribut( PanelConfiguration panelConfig, int idxAttribut, int idxPropriete, String propriete )
	{
		this.ctrl.setProprieteAttribut( this.getIdxClasse( panelConfig ), idxAttribut, idxPropriete, propriete );
	}


	public void removeProprieteAttribut( PanelConfiguration panelConfig, int idxAttribut, String propriete )
	{
		this.ctrl.removeProprieteAttribut( this.getIdxClasse( panelConfig ), idxAttribut, propriete );
	}


	public void addStereotypeAttribut( PanelConfiguration panelConfig, int idxAttribut, String stereotype )
	{
		this.ctrl.addStereotypeAttribut( this.getIdxClasse( panelConfig ), idxAttribut, stereotype );
	}


	public void setStereotypeAttribut( PanelConfiguration panelConfig, int idxAttribut, int idxStereotype, String stereotype )
	{
		this.ctrl.setStereotypeAttribut( this.getIdxClasse( panelConfig ), idxAttribut, idxStereotype, stereotype );
	}


	public void removeStereotypeAttribut( PanelConfiguration panelConfig, int idxAttribut, String stereotype )
	{
		this.ctrl.removeStereotypeAttribut( this.getIdxClasse( panelConfig ), idxAttribut, stereotype );
	}


	// --------------------------------------- //
	// Modification de la classe ConstanteEnum //
	// --------------------------------------- //


	public void addConstanteEnum( PanelConfiguration panelConfig )
	{
		this.ctrl.addConstanteEnum( this.getIdxClasse( panelConfig ) );
	}


	public void setNomConstanteEnum( PanelConfiguration panelConfig, int idxConstante, String nomConstante )
	{
		this.ctrl.setNomConstanteEnum( this.getIdxClasse( panelConfig ), idxConstante, nomConstante );
	}


	public void addParametreConstanteEnum( PanelConfiguration panelConfig, int idxConstante )
	{
		this.ctrl.addParametreConstanteEnum( this.getIdxClasse( panelConfig ), idxConstante );
	}


	public void setNomParametreConstanteEnum( PanelConfiguration panelConfig, int idxConstante, int idxParametre, String nomParametre )
	{
		this.ctrl.setNomParametreConstanteEnum( this.getIdxClasse( panelConfig ), idxConstante, idxParametre, nomParametre );
	}
}
