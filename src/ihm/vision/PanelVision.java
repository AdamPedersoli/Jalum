package src.ihm.vision;

import static src.ihm.vision.ConstantesVision.LIAISON_ASSOCIATION;
import static src.ihm.vision.ConstantesVision.LIAISON_HERITAGE;
import static src.ihm.vision.ConstantesVision.LIAISON_IMPLEMENTATION;
import static src.ihm.vision.ConstantesVision.MARGE;
import static src.ihm.vision.ConstantesVision.ZOOM_MAX;
import static src.ihm.vision.ConstantesVision.ZOOM_MIN;
import static src.ihm.vision.ConstantesVision.ZOOM_PAS;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;

import src.Controleur;

public class PanelVision extends JPanel
{
	private Controleur		ctrl;
	private List<Bloc>		lstBlocs;
	private List<Liaison>	lstLiaisons;
	private Bloc			blocSelectionne;
	private double			zoom;
	private boolean			liaisonCoudees;

	public PanelVision(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.lstBlocs = new ArrayList<Bloc>();
		this.lstLiaisons = new ArrayList<Liaison>();
		this.zoom = 1.0;
		this.liaisonCoudees = false;

		this.setBackground( Color.decode( "#F7F8FA" ) );
		this.setOpaque( true );
		this.setLayout( null );

		GSouris gSouris = new GSouris( this );
		this.addMouseListener( gSouris );
		this.addMouseMotionListener( gSouris );
		this.addMouseWheelListener( gSouris );
	}


	/*---------------------------------------*/
	/* Dimensions des blocs pour l'export PDF */
	/* (à l'échelle du zoom affiché) */
	/*---------------------------------------*/
	public int getSizeBloc()
	{
		return this.lstBlocs.size();
	}


	public int getXBloc( int idx )
	{
		return (int) (this.lstBlocs.get( idx ).getX() * this.zoom);
	}


	public int getYBloc( int idx )
	{
		return (int) (this.lstBlocs.get( idx ).getY() * this.zoom);
	}


	public int getWidth( int idx )
	{
		return (int) Math.ceil( this.lstBlocs.get( idx ).getLargeur() * this.zoom );
	}


	public int getHeight( int idx )
	{
		return (int) Math.ceil( this.lstBlocs.get( idx ).getHauteur() * this.zoom );
	}


	public void vider()
	{
		this.lstBlocs.clear();
		this.blocSelectionne = null;
		this.lstLiaisons.clear();
		this.removeAll();
		this.revalidate();
		this.repaint();
	}

	public void addClasse( String nom, List<String> stereotypes, List<String> proprietes,
		boolean estAbstraite, List<String> lstConstantes, List<String> lstAttributs,
		List<String> lstConstructeurs, List<String> lstMethodes )
	{
		this.addClasse( nom, stereotypes, proprietes, estAbstraite,
			0, 0, lstConstantes, lstAttributs, lstConstructeurs, lstMethodes );
	}


	public void addClasse( String nom, List<String> stereotypes, List<String> proprietes,
		boolean estAbstraite, int posX, int posY,
		List<String> lstConstantes, List<String> lstAttributs,
		List<String> lstConstructeurs, List<String> lstMethodes )
	{
		Bloc bloc = new Bloc( nom, stereotypes, proprietes, estAbstraite,
			lstConstantes, lstAttributs, lstConstructeurs, lstMethodes );

		bloc.setPosition( posX, posY );

		this.add( bloc );
		this.lstBlocs.add( bloc );
	}


	public void majClasse( int idxClasse, String nom, List<String> stereotypes,
		List<String> proprietes, boolean estAbstraite,
		List<String> lstConstantes, List<String> lstAttributs,
		List<String> lstConstructeurs, List<String> lstMethodes )
	{
		if ( idxClasse < 0 || idxClasse >= this.lstBlocs.size() )
			return;

		Bloc ancien = this.lstBlocs.get( idxClasse );

		int x = ancien.getX();
		int y = ancien.getY();

		this.remove( ancien );

		Bloc nouveau = new Bloc( nom, stereotypes, proprietes, estAbstraite,
			lstConstantes, lstAttributs, lstConstructeurs, lstMethodes );

		nouveau.setPosition( x, y );

		this.lstBlocs.set( idxClasse, nouveau );

		if ( this.blocSelectionne == ancien )
			this.blocSelectionne = nouveau;

		this.add( nouveau );
		this.majTaille();
	}


	public void addLiaison( int idxSource, int idxCible, char type, String multSource, String multCible, String role, char sens )
	{
		if ( idxSource < 0 || idxSource >= this.lstBlocs.size() || idxCible < 0 || idxCible >= this.lstBlocs.size() )
		{
			return;
		}

		Bloc blocSource = this.lstBlocs.get( idxSource );
		Bloc blocCible = this.lstBlocs.get( idxCible );

		Liaison liaison = new Liaison( blocSource, blocCible, type, multSource, multCible, role, sens );
		this.lstLiaisons.add( liaison );
	}


	public double getZoom()
	{
		return this.zoom;
	}


	public void paint( Graphics g )
	{
		Graphics2D g2 = (Graphics2D) g;

		g2.setColor( this.getBackground() );
		g2.fillRect( 0, 0, this.getWidth(), this.getHeight() );
		g2.scale( this.zoom, this.zoom );

		super.paint( g2 );
	}


	public void paintComponent( Graphics g )
	{
		super.paintComponent( g );
		Graphics2D g2 = (Graphics2D) g;

		for ( Liaison l : this.lstLiaisons )
			l.dessiner( g2, this.liaisonCoudees );
	}


	private JViewport getViewport()
	{
		return (JViewport) SwingUtilities.getAncestorOfClass( JViewport.class, this );
	}


	public int getZoomX( MouseEvent e )
	{
		return (int) (e.getX() / this.zoom);
	}


	public int getZoomY( MouseEvent e )
	{
		return (int) (e.getY() / this.zoom);
	}


	public Bloc blocEn( int x, int y )
	{
		for ( int i = this.lstBlocs.size() - 1; i >= 0; i-- )
			if ( this.lstBlocs.get( i ).contient( x, y ) )
				return this.lstBlocs.get( i );

		return null;
	}


	public void selectionner( Bloc bloc )
	{
		this.blocSelectionne = bloc;
		this.repaint();

		if ( this.ctrl != null && bloc != null )
		{
			int idx = this.lstBlocs.indexOf( bloc );
			if ( idx != -1 )
				this.ctrl.selectionnerClasse( idx );
		}
	}


	public void selectionnerIndex( int idxClasse )
	{
		if ( idxClasse >= 0 && idxClasse < this.lstBlocs.size() )
		{
			this.blocSelectionne = this.lstBlocs.get( idxClasse );
			this.repaint();
		}
	}


	public void notifierDeplacementBloc( Bloc bloc )
	{
		if ( this.ctrl != null && bloc != null )
		{
			int idx = this.lstBlocs.indexOf( bloc );
			if ( idx != -1 )
			{
				this.ctrl.setPosXClasse( idx, bloc.getX() );
				this.ctrl.setPosYClasse( idx, bloc.getY() );
			}
		}
	}


	public void disposerAutomatiquement( List<int[]> lstAutresLiens )
	{
		List<Rectangle> lstRect = new ArrayList<Rectangle>();
		List<Dimension> lstTailles = new ArrayList<Dimension>();

		for ( Bloc b : this.lstBlocs )
		{
			lstRect.add( new Rectangle( b.getX(), b.getY(), b.getLargeur(), b.getHauteur() ) );
			lstTailles.add( new Dimension( b.getLargeur(), b.getHauteur() ) );
		}

		if ( !PlacementAuto.estMalPlace( lstRect ) )
			return;

		List<int[]> lstHierarchie = new ArrayList<int[]>();
		for ( Liaison l : this.lstLiaisons )
		{
			int[] paire = { this.lstBlocs.indexOf( l.getBlocSource() ), this.lstBlocs.indexOf( l.getBlocCible() ) };
			if ( l.getType() != LIAISON_ASSOCIATION )
				lstHierarchie.add( paire );
		}

		JViewport vp = this.getViewport();
		int largeurVisible = vp == null ? 0 : (int) (vp.getExtentSize().width / this.zoom);

		List<Point> lstPositions = PlacementAuto.calculer( lstTailles, lstHierarchie, lstAutresLiens, largeurVisible );

		for ( int i = 0; i < this.lstBlocs.size(); i++ )
		{
			Bloc bloc = this.lstBlocs.get( i );
			bloc.setPosition( lstPositions.get( i ).x, lstPositions.get( i ).y );
			this.notifierDeplacementBloc( bloc );
		}
	}


	public void changerChoixLiaisons()
	{
		this.liaisonCoudees = !this.liaisonCoudees;
		this.repaint();
	}


	public void majTaille()
	{
		int maxX = 0;
		int maxY = 0;

		for ( Bloc b : this.lstBlocs )
		{
			maxX = Math.max( maxX, b.getX() + b.getLargeur() );
			maxY = Math.max( maxY, b.getY() + b.getHauteur() );
		}

		int extraX = 0;
		int extraY = 0;

		JViewport vp = this.getViewport();
		if ( vp != null )
		{
			extraX = vp.getExtentSize().width;
			extraY = vp.getExtentSize().height;
		}

		this.setPreferredSize( new Dimension( (int) ((maxX + MARGE) * this.zoom) + extraX, (int) ((maxY + MARGE) * this.zoom) + extraY ) );
		this.revalidate();
		this.repaint();
	}


	public void zoomer( int crans, int sourisX, int sourisY )
	{
		double nouveau = this.zoom * Math.pow( 1 + ZOOM_PAS, -crans );
		nouveau = Math.max( ZOOM_MIN, Math.min( ZOOM_MAX, nouveau ) );

		if ( nouveau == this.zoom )
			return;

		double mx = sourisX / this.zoom;
		double my = sourisY / this.zoom;

		JViewport vp = this.getViewport();
		int sx = 0;
		int sy = 0;
		if ( vp != null )
		{
			Point pos = vp.getViewPosition();
			sx = sourisX - pos.x;
			sy = sourisY - pos.y;
		}

		this.zoom = nouveau;
		this.majTaille();

		if ( vp != null )
		{
			int nx = Math.max( 0, (int) (mx * this.zoom) - sx );
			int ny = Math.max( 0, (int) (my * this.zoom) - sy );

			SwingUtilities.invokeLater( new ActionPositionViewport( vp, nx, ny ) );
		}
	}


	public void deplacerVue( int dx, int dy )
	{
		JViewport vp = this.getViewport();
		if ( vp == null )
			return;

		Point p = vp.getViewPosition();
		p.translate( -dx, -dy );

		p.x = Math.max( 0, Math.min( p.x, this.getWidth() - vp.getWidth() ) );
		p.y = Math.max( 0, Math.min( p.y, this.getHeight() - vp.getHeight() ) );

		vp.setViewPosition( p );
	}


	private static class ActionPositionViewport implements Runnable
	{
		private final JViewport	vp;
		private final int		nx;
		private final int		ny;

		public ActionPositionViewport(JViewport vp, int nx, int ny)
		{
			this.vp = vp;
			this.nx = nx;
			this.ny = ny;
		}


		public void run()
		{
			this.vp.validate();
			this.vp.setViewPosition( new Point( this.nx, this.ny ) );
		}
	}
}




	
	
	

	
	
		
		
		
	


	
	
		
		
	
