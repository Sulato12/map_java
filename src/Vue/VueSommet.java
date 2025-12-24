/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vue;

import geometrie.Graphe;
import geometrie.Sommet;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JComponent;
import javax.swing.ToolTipManager;

/**
 *
 * @author p2401296
 */
public class VueSommet extends JComponent{
    private Sommet s ;
    private Graphe g;
    private Carte carte;
    private FenetrePrincipale fp ;
    public VueSommet(Sommet s,Graphe g,Carte c, FenetrePrincipale fp){
        this.s = s;
        this.fp = fp ;
        this.g = g;

        ToolTipManager.sharedInstance().setInitialDelay(100);
        this.setToolTipText("x : "+String.valueOf(((int)(s.getCoord().coordx)/10)*10.0)+" - y : "+String.valueOf(((int)(s.getCoord().coordy)/10)*10.0));
        this.carte = c;
        
        this.initListeners();
    }
    
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        g.setColor(new Color(36 , 122 , 93));
        g.fillOval(0,0,10,10);
    }
    
    /**
     * initialise les listeners du Jcomponent
     */
    public void initListeners(){
        this.addMouseListener(new MouseAdapter() {
            
            @Override
            /**
             * quand le sommet est cliqué, une page indiquant ses informations apparait
             */
            public void mousePressed(MouseEvent e){
                SommetInformation si = new SommetInformation(s,g, VueSommet.this,fp,carte,carte.getFenetre().getListe(),null);
            }
        });
    }
    
    @Override
    public Dimension getPreferredSize(){
        return new Dimension(10,10);
    }
}