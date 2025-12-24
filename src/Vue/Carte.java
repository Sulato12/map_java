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
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.ToolTipManager;

/**
 *
 * @author claud
 */
public class Carte extends JComponent{
    private Graphe graphe;
    private Sommet[] circuit;
    private FenetrePrincipale fenP;
    private int minX,minY;
    private double mulX,mulY;
    
    public Carte(Graphe graphe,FenetrePrincipale f){
        this.graphe = graphe;
        this.fenP = f;
        this.setLayout(null);
        this.setBorder(BorderFactory.createLineBorder(new Color(11,32,39), 2));
        this.setBorder(BorderFactory.createTitledBorder("carte euclidienne"));
        calculerBornes();
        this.setPreferredSize(new Dimension(710,730));
        ToolTipManager.sharedInstance().setInitialDelay(500);
        this.setToolTipText("minimum x : "+String.valueOf(minX)+"  minimum y : "+String.valueOf(minY));
        this.initListeners();
        this.setBackground(Color.WHITE);
        this.setOpaque(true);
        this.setVisible(true);
    }
    
    @Override
    public void paintComponent(Graphics g){
        this.removeAll();
        super.paintComponent(g);
        g.setColor(Color.RED);
        int x,y;
        VueSommet vs ;
        for (Sommet som : graphe.getSommetGraphe()){
            if(!Sommet.estSupp(som.getId())){
                //System.out.println("X : "+(int)(((som.getCoord().coordx-minX)*mulX)-3));
                //System.out.println("Y : "+(int)(((som.getCoord().coordy-minY)*mulY)-3));
                x = (int)((som.getCoord().coordx-minX)*mulX)+7;
                y = (int)(700-(som.getCoord().coordy-minY)*mulY+12);
                vs = new VueSommet(som,graphe,this,this.fenP);
                vs.setBounds(x, y, 10,10);
                this.add(vs);
            }
            
        }
        if (circuit != null){
            g.setColor(new Color(167,29,49));
            int i =0;
            while (i < circuit.length-1){
                if(!Sommet.estSupp(circuit[i].getId()) && !Sommet.estSupp(circuit[i+1].getId())){
                    g.drawLine((int)((circuit[i].getCoord().coordx-minX)*mulX)+7+5,((int)(700-(circuit[i].getCoord().coordy-minY)*mulY))+12+5,(int)((circuit[i+1].getCoord().coordx-minX)*mulX)+7+5,((int)(700-(circuit[i+1].getCoord().coordy-minY)*mulY))+12+5);
                }
                i++;
            }
        }
    } 
    
    /**
     * prend le paramètre comme attribut 
     * @param resultAlgo : Sommet[]
     */
    public void setCircuit(Sommet[] resultAlgo){
        this.circuit = resultAlgo;
    }
    
    /**
     * renvoie la fenêtre où est affichée la Carte
     * @return FenetrePrincipale
     */
    public FenetrePrincipale getFenetre(){
        return fenP;
    }
    
    /**
     * renvoie le circuit en attribut
     * @return Sommet[]
     */
    public Sommet[] getCircuit(){
        return this.circuit;
    }
    
    /**
     * initialise tous les listeners de la Carte
     */
    public void initListeners(){
        this.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                
            }

            @Override
            public void mousePressed(MouseEvent e) {
               
            }

            @Override
            /**
             * quand la souris clique à un endroit de la Carte, rajoute un point à cet endroit
             */
            public void mouseReleased(MouseEvent e) {
                int sortie = JOptionPane.showConfirmDialog(fenP,"Ajouter une destination ici ?","Ajout d'un point", JOptionPane.YES_NO_OPTION);
                if (sortie == 0){
                    double x = e.getX();
                    double y = e.getY();
                    x = ((x-7)/mulX)+minX;
                    y = ((700-(y-12))/mulY)+minY;
                    graphe.addNouvSommet(x, y,"");
                    Carte.this.revalidate();
                    Carte.this.repaint();
                    Carte.this.fenP.getListe().setCellRenderer(new ListCheckBox(graphe,graphe.getSommetsSelect())); 
                    Carte.this.fenP.getModelList().prendreEnCompteModif();
                    Carte.this.fenP.getListe().revalidate();
                    Carte.this.fenP.getListe().repaint();
                    fenP.revalidate();
                    fenP.repaint();
                    
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                
            }

            @Override
            public void mouseExited(MouseEvent e) {
                
            }
        });
    }
    
    /**
     * fonction qui calcule les bornes de la Carte pour une mise à l'échelle
     */
    public void calculerBornes(){
        ArrayList<Sommet> listeSommet = graphe.getSommetGraphe();
        if (listeSommet.size() > 1){
            minX = (int)listeSommet.get(0).getCoord().coordx;
            minY = (int)listeSommet.get(0).getCoord().coordy;
            int maxX = (int)listeSommet.get(0).getCoord().coordx;
            int maxY = (int)listeSommet.get(0).getCoord().coordy;
            for (Sommet s : listeSommet){
                if (s.getCoord().coordx < minX){
                    minX = (int) s.getCoord().coordx;
                }
                else if (s.getCoord().coordx > maxX){
                    maxX = (int) s.getCoord().coordx;
                }
                if (s.getCoord().coordy > maxY){
                    maxY = (int) s.getCoord().coordy;
                }
                else if (s.getCoord().coordy < minY){
                    minY = (int) s.getCoord().coordy;
                }
            }
            mulX = 700.0/(maxX-minX);
            mulY = 700.0/(maxY-minY);
        }
        else{
            minX = 0;
            minY = 0;
            mulX = 1;
            mulY = 1;
        }
    } 
}

