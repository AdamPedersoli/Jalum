package src;

import java.io.File;
import src.ihm.Frame;
import src.xml.GestionC;

public class Controleur
{
    private Frame    frame;
    private GestionC gestC;

    public Controleur()
    {
        this.gestC = new GestionC();
        this.frame = new Frame( this );
    }

    public void scannerFichier( File path )
    {
        this.gestC.scannerFichier( path );
    }

    public static void main( String[] args )
    {
        new Controleur();
    }
}
