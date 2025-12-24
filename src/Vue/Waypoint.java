package Vue;
import geometrie.Graphe;
import geometrie.Sommet;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JButton;
import org.jxmapviewer.viewer.DefaultWaypoint;
import org.jxmapviewer.viewer.GeoPosition;

/**
 * 
 * @author Aloys GAYET
 */
public class Waypoint extends DefaultWaypoint {
    
    private String name;
    private JButton button ;
    private Carte c ;
    private Sommet s ;
    private Graphe g ;
    private MapMonde mm ;

    /**
     * 
     * @param name : String
     * @param coord : GeoPosition
     * @param s : Sommet
     * @param g : Graphe
     * @param mm : MapMonde
     */
    public Waypoint(String name, GeoPosition coord, Sommet s , Graphe g, MapMonde mm) {
        super(coord);
        this.s = s ;
        this.g = g ;
        this.mm = mm ;
        c = new Carte(g , mm.getF()) ;
        this.name = name;
        initButton() ;
    }
    
    /**
     * initialise un bouton et tous ces événements
     */
    public void initButton() {
    button = new BoutonMap(s);
    button.addMouseListener(new MouseListener() {
        @Override
        public void mouseClicked(MouseEvent e) {}

        @Override
        public void mousePressed(MouseEvent e) {}

        @Override
        public void mouseReleased(MouseEvent e) {
                SommetInformation si = new SommetInformation(s, g, null,mm.getF() ,c, c.getFenetre().getListe(), mm);
        }

        @Override
        public void mouseEntered(MouseEvent e) {}

        @Override
        public void mouseExited(MouseEvent e) {}
    });
}

    public String getName() {
        return name;
    }

    public JButton getButton() {
        return button;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setButton(JButton button) {
        this.button = button;
    }
     
}