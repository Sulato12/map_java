package Vue;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Stroke;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.painter.Painter;
import org.jxmapviewer.viewer.GeoPosition;

/**
 *
 * @author Aloys GAYET
 */
public class RouteTraceur implements Painter<JXMapViewer> {
    private final List<GeoPosition> track;

    /**
     * construit un RoutTraceur
     * @param track : List de GeoPositions
     */
    public RouteTraceur(List<GeoPosition> track) {
        this.track = track;
    }

    /**
     * Dessine un circuit sur une carte géographique
     * @param g : Graphics2D
     * @param map : JXMapViewer
     * @param width : int
     * @param height  : int
     */
    @Override
    public void paint(Graphics2D g, JXMapViewer map, int width, int height) {
        if (track == null || track.size() < 2) return;

        Color oldColor = g.getColor();
        Stroke oldStroke = g.getStroke();

        g.setColor(new Color(167,29,49));
        g.setStroke(new BasicStroke(3));

        List<Point2D> points = track.stream()
            .map(map::convertGeoPositionToPoint)
            .collect(Collectors.toList());
        
        for (int i = 0; i < points.size() - 1; i++) {
            Point2D p1 = points.get(i);
            Point2D p2 = points.get(i + 1);
            g.draw(new Line2D.Double(p1, p2));
        }

        g.setColor(oldColor);
        g.setStroke(oldStroke);
    }
}