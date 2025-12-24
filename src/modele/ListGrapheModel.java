/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import geometrie.Graphe;
import geometrie.Sommet;
import java.util.ArrayList;
import javax.swing.AbstractListModel;
import javax.swing.ListSelectionModel;


public class ListGrapheModel extends AbstractListModel{
    private Graphe g;
    private String filtre;
    private ArrayList<Sommet> sommetsFiltre;
    
     /**
     * @param g : Graphe
     * @author Aurelien Claudin
     * constructeur du modele d'apres un graphe
     */
    public ListGrapheModel(Graphe g){
        this.g = g;
        this.filtre = "";
        sommetsFiltre = new ArrayList<>();
        filtrerGraphe();
    }
    
     /**
     * @param filtre : String
     * @author Aurelien Claudin
     * change le filtre
     */
    public void setFiltre(String filtre){
        this.filtre = filtre;
        filtrerGraphe();
        fireContentsChanged(this, 0, getSize()-1);
    }
    
     /**
     * @author Aurelien Claudin
     * filtre le graphe d'apres l'attribut filtre
     */
    public void filtrerGraphe(){
        sommetsFiltre.clear();
        for( Sommet s : g.getSommetGraphe()){
            //System.out.println(s.getNom());
            //System.out.println(s.getNom().length() >= filtre.length() && s.getNom().substring(0,filtre.length()).equals(filtre));
            if (s.getNom().startsWith(filtre)){
                sommetsFiltre.add(s);
            }
        }
        fireContentsChanged(this, 0, getSize()-1);
        //System.out.println(sommetsFiltre);
    }
    
     /**
     * @author Aurelien Claudin
     * @return int
     * renvoie la taille de la liste de sommet filtre
     */
    @Override
    public int getSize() {
        return sommetsFiltre.size();
    }
    
     /**
     * @author Aurelien Claudin
     * @return ArrayLis de Sommet
     * renvoie la liste de sommet filtre
     */
    public ArrayList<Sommet> getSomFiltre(){
        filtrerGraphe();
        return sommetsFiltre;
    }

     /**
     * @param index : int
     * @author Aurelien Claudin
     * @return Object
     * renvoie un sommet filtre d'apres son index
     */
    @Override
    public Object getElementAt(int index) {
        return sommetsFiltre.get(index);
    }

     /**
     * @author Aurelien Claudin
     * 
     */
    public void prendreEnCompteModif(){
        int index = g.getOrdre()-1;
        fireIntervalAdded(this, index, index);
        filtrerGraphe();
    }
}
