package Vue;

import geometrie.Coordonnees;
import geometrie.Graphe;
import geometrie.Sommet;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLayeredPane;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.event.MouseInputListener;
import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.OSMTileFactoryInfo;
import org.jxmapviewer.VirtualEarthTileFactoryInfo;
import org.jxmapviewer.input.PanMouseInputListener;
import org.jxmapviewer.input.ZoomMouseWheelListenerCenter;
import org.jxmapviewer.painter.CompoundPainter;
import org.jxmapviewer.painter.Painter;
import org.jxmapviewer.viewer.DefaultTileFactory;
import org.jxmapviewer.viewer.GeoPosition;
import org.jxmapviewer.viewer.TileFactoryInfo;
import org.jxmapviewer.viewer.WaypointPainter;

/**
 *
 * @author Aloys GAYET
 */
public class MapMonde extends javax.swing.JComponent {

    final JXMapViewer mapViewer;
    private final Set<Waypoint> waypoints = new HashSet<>() ;
    private Graphe graphe ;
    private FenetrePrincipale f ;
    private Sommet[] circuit;
    private MouseListener ajoutSommetListener;
    private int  minX, minY ;
    private double mulX , mulY ;
    
    /**
     * Constructeur de MapMonde
     * @param g : Graphe
     * @param f : FenetrePrincipale
     */
    public MapMonde(Graphe g, FenetrePrincipale f) {

    this.graphe = g;
    this.f = f;
    setLayout(new BorderLayout());

    mapViewer = new JXMapViewer();

    JLayeredPane layeredPane = new JLayeredPane();
    layeredPane.setLayout(null);

    mapViewer.setBounds(0, 0, 800, 800);
    layeredPane.add(mapViewer, Integer.valueOf(0));

    JButton resetButton = new JButton("Position initiale");
    resetButton.setBounds(640, 760, 150, 30);
    layeredPane.add(resetButton, Integer.valueOf(1));
    resetButton.setBackground(new Color(185, 198, 174));

    resetButton.addActionListener(e -> adapterZoomEtPosition());
    add(layeredPane, BorderLayout.CENTER);

    initMap();
    initWaypoint();
}
    /**
     * Initialise les éléments graphiques et les événements de carte géographique
     */
public void initMap() {
    TileFactoryInfo info = new OSMTileFactoryInfo();
    DefaultTileFactory tileFactory = new DefaultTileFactory(info);
    mapViewer.setTileFactory(tileFactory);
    GeoPosition geo;
    if (!graphe.getSommetGraphe().isEmpty()){
        geo = new GeoPosition(
            graphe.getSommetGraphe().get(0).getCoord().coordx,
            graphe.getSommetGraphe().get(0).getCoord().coordy
        );
    }
    else{
        geo = new GeoPosition(0.0,0.0);
    }
    
    mapViewer.setAddressLocation(geo);
    mapViewer.setZoom(12);

    mapViewer.addMouseWheelListener(new ZoomMouseWheelListenerCenter(mapViewer));

    PanMouseInputListener mia = new PanMouseInputListener(mapViewer);
    mapViewer.addMouseListener(mia);
    mapViewer.addMouseMotionListener(mia);

    // Supprimer l'ancien listener d'ajout de sommet s'il existe
    if (ajoutSommetListener != null) {
        mapViewer.removeMouseListener(ajoutSommetListener);
    }

    ajoutSommetListener = new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            //Thread.dumpStack();

            if (!graphe.getEuclidien()) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    Point p = e.getPoint();
                    GeoPosition pos = mapViewer.convertPointToGeoPosition(p);

                    int option = JOptionPane.showConfirmDialog(
                        mapViewer,
                        "Voulez-vous ajouter un sommet à cette position ?",
                        "Ajouter un sommet",
                        JOptionPane.YES_NO_OPTION
                    );

                    if (option == JOptionPane.YES_OPTION) {
                        String nom = JOptionPane.showInputDialog("Nom du sommet :");
                        if (nom != null && !nom.trim().isEmpty()) {
                            graphe.addNouvSommet(pos.getLatitude(), pos.getLongitude(), nom);
                            f.getListe().revalidate();
                            f.getListe().setCellRenderer(new ListCheckBox(graphe,graphe.getSommetsSelect())); 
                            f.getModelList().prendreEnCompteModif();
                            f.getModelTable().changerDonnee();
                            mettreAJourCarte();
                            f.revalidate();
                            f.repaint();
                        }
                    }
                }
            }
        }
    };

    mapViewer.addMouseListener(ajoutSommetListener);
}                           
    /**
     * Ajoute tous les Waypoint à la carte géographique
     */
    void initWaypoint() {
    waypoints.clear();

    for (Sommet s : graphe.getSommetGraphe()){
        waypoints.add(new Waypoint(s.getNom(), new GeoPosition(s.getCoord().coordx, s.getCoord().coordy), s , graphe, this));
    }
    
    


    for (Waypoint wp : waypoints) {
        mapViewer.add(wp.getButton());
    }

    WaypointPainter<Waypoint> painter = new WaypointRender();
    painter.setWaypoints(waypoints);
    mapViewer.setOverlayPainter(painter);
    mapViewer.setLayout(null);

    updateButtonPositions();

    mapViewer.addPropertyChangeListener("zoom", evt -> updateButtonPositions());
    mapViewer.addPropertyChangeListener("centerPosition", evt -> updateButtonPositions());
}
    /**
     * Met à jour le nombre de WayPoints et leurs positions
     */
    void resetWaypoints() {
        mapViewer.removeAll();
    // retire les anciens boutons
    for (Component comp : mapViewer.getComponents()) {
        if (comp instanceof JButton) {
            mapViewer.remove(comp);
        }
    }
    waypoints.clear();

    // recrée les waypoints
    for (Sommet s : graphe.getSommetGraphe()) {
        Waypoint wp = new Waypoint(s.getNom(), new GeoPosition(s.getCoord().coordx, s.getCoord().coordy), s, graphe, this);
        waypoints.add(wp);
        mapViewer.add(wp.getButton());
    }

    updateButtonPositions();
    mapViewer.revalidate();
    mapViewer.repaint();
}

        private void updateButtonPositions() {
        for (Waypoint d : waypoints) {
            GeoPosition pos = d.getPosition();
            Point2D pt2d = mapViewer.convertGeoPositionToPoint(pos);
            Point pt = new Point((int) pt2d.getX(), (int) pt2d.getY());
            d.getButton().setSize(30, 30);
            d.getButton().setLocation(pt.x - 15, pt.y - 15);
            }
        }
    /**
     * Supprime tous les WayPoints de la map
     */
    private void clearWaypoint() {
        for(Waypoint d : waypoints){
            mapViewer.remove(d.getButton());
        }
        waypoints.clear() ;
        initWaypoint();
    }

    public FenetrePrincipale getF() {
        return f;
    }

    public Sommet[] getCircuit() {
        return circuit;
    }

    public void setCircuit(Sommet[] circuit) {
        this.circuit = circuit;
        afficherCircuit();
    }
    
    /**
     * permet d'afficher le circuit sur la carte géographique
     */
    public void afficherCircuit() {
        if (circuit == null || circuit.length < 2) return;

        List<GeoPosition> track = new ArrayList<>();
        for (Sommet s : circuit) {
            track.add(new GeoPosition(
                s.getCoord().coordx,
                s.getCoord().coordy
            ));
        }

        RouteTraceur rt = new RouteTraceur(track);

        WaypointPainter<Waypoint> wpPainter = new WaypointRender();
        wpPainter.setWaypoints(waypoints);

        List<Painter<JXMapViewer>> painters = new ArrayList<>();
        painters.add(wpPainter);
        painters.add(rt);

        CompoundPainter<JXMapViewer> compoundPainter = new CompoundPainter<>(painters);
        mapViewer.setOverlayPainter(compoundPainter);

        mapViewer.revalidate();
        mapViewer.repaint();
    }
    
    /**
     * adapte approximativement le zoom et la postition de l'utilisateur sur la carte géographique
     */
    public void adapterZoomEtPosition() {
    ArrayList<Sommet> listeSommet = graphe.getSommetGraphe();
    int i ;
    double moyX = 0;
    double moyY = 0 ;
    GeoPosition center = new GeoPosition(0, 0);
    if(listeSommet.size() != 0){
        for(i = 0 ; i < listeSommet.size() ; i++){
            moyX += listeSommet.get(i).getCoord().coordx ;
            moyY += listeSommet.get(i).getCoord().coordy ;
        }
        moyX = moyX / i ;
        moyY = moyY / i ; 

        center = new GeoPosition( moyX,  moyY);
    }

    mapViewer.setAddressLocation(center);

    int taille = graphe.getSommetGraphe().size();
    if (taille == 0) mapViewer.setZoom(18);
    else if (taille < 5) mapViewer.setZoom(5);
    else if (taille <= 10) mapViewer.setZoom(10);
    else if (taille <= 20) mapViewer.setZoom(14);
    else mapViewer.setZoom(16);
}
    /**
     * Met à jour l'affichage de la carte
     */
    public void mettreAJourCarte() {
    resetWaypoints(); 
    setCircuit(graphe.LinKernighan());
    if (circuit != null && circuit.length >= 2) {
        afficherCircuit();
    }
    this.revalidate();
    this.repaint();
}
    
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(800, 800);
}
    
}