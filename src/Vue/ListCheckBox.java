/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vue;

import geometrie.Graphe;
import geometrie.Sommet;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JList;
import javax.swing.ListCellRenderer;

/**
 *
 * @author p2401296
 */
public class ListCheckBox extends JCheckBox implements ListCellRenderer{
    private Graphe g;
    private ArrayList<Sommet> somFiltre;
    public ListCheckBox(Graphe g, ArrayList<Sommet> somFiltre){
        this.g = g;
        this.somFiltre = somFiltre;
        this.setPreferredSize(new Dimension(100,30));
        this.setFont(new Font("Arial",Font.BOLD,20));
        this.setBorder(BorderFactory.createEmptyBorder(5,2,5,2));
    }
    
    @Override
    /**
     * renvoie un Component correspondant à ce qui s'affiche dans la liste contenant tous les points
     */
    public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
        Sommet s = (Sommet)value;
        this.setText(s.getNom());
        this.setSelected(s.getSelect());
        
        
        return this;
    }
    
}
