package Vue;

import geometrie.Sommet;
import java.awt.Cursor;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.ToolTipManager;

/**
 * 
 * @author Aloys GAYET
 */
public class BoutonMap extends JButton {
    
    /**
     * construit un BoutonMap
     * @param s : Sommet
     */
    public BoutonMap(Sommet s){
    setContentAreaFilled(false) ;
    ToolTipManager.sharedInstance().setInitialDelay(100);
    this.setToolTipText("latitude : "+s.getCoord().coordx+" - longitude : "+s.getCoord().coordy);
    setIcon(new ImageIcon(getClass().getResource("/icones/icon_verte_map2.png"))) ;
    setCursor(new Cursor(Cursor.HAND_CURSOR)) ;
    setSize(new Dimension(24,24)) ;
}    
}