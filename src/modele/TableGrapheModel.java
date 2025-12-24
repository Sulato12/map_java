/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import geometrie.Graphe;
import geometrie.Sommet;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;


public class TableGrapheModel extends AbstractTableModel{
    private Graphe g;

     /**
     * @param g : Graphe
     * @author Aurelien Claudin
     * constructeur de tableGrapheModel
     */
    public TableGrapheModel(Graphe g){
        this.g = g;
    }

     /**
     * @author Aurelien Claudin
     * @return int
     * renvoie le nombre de ligne
     */
    @Override
    public int getRowCount() {
        return g.getSommetGraphe().size()+Sommet.NbSupp();
    }

     /**
     * @author Aurelien Claudin
     * @return int
     * renvoie le nombre de collonne
     */
    @Override
    public int getColumnCount() {
        return g.getSommetGraphe().size()+Sommet.NbSupp()+1;
    }
    
     /**
     * @param column : int
     * @author Aurelien Claudin
     * @return String
     * renvoie le nom de la collonne 
     */
    @Override
    public String getColumnName(int column){
        if (column == 0){
            return " ";
        }
        else{
            return String.valueOf(column-1);
        }
    }
    
     /**
     * @author Aurelien Claudin
     * 
     */
    public void changerDonnee(){
        this.fireTableDataChanged();
    }
    
     /**
     * @param rowIndex : int
     * @param columnIndex : int
     * @author Aurelien Claudin
     * @return Object
     * renvoie l'objet a la bonne case du modele
     */
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        if (columnIndex == 0){
            return String.valueOf(rowIndex+1);
        }
        else if (Sommet.estSupp(rowIndex) || Sommet.estSupp(columnIndex-1)){
            return null;
        }
        return (double)((int)(g.getMatriceDistance().distanceEntre(rowIndex,columnIndex-1)*10)/10.0);
    }
    
}
