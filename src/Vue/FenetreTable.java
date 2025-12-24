/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vue;

import geometrie.Graphe;
import java.awt.BorderLayout;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import modele.TableGrapheModel;

/**
 *
 * @author p2401296
 */
public class FenetreTable extends JDialog{
    private JTable tabDistances;
    private TableGrapheModel modeleGraphe;
    private Graphe g;
    
    public FenetreTable(Graphe g,TableGrapheModel tgb, FenetrePrincipale fen){
        super(fen,"tableau des distances entre les sommets",true);
        this.g = g;
        this.modeleGraphe = tgb;
        initComposants();
        initListeners();
        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        this.setPreferredSize(fen.getPreferredSize());
        this.setLocationRelativeTo(null);
        this.pack();
        this.setVisible(true);
    }
    
    public void initComposants(){
        JPanel pano = new JPanel();
        pano.setLayout(new BorderLayout());
        
        tabDistances = new JTable(modeleGraphe);  
        tabDistances.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        TableColumnModel tModel = tabDistances.getColumnModel();
        TableColumn col;
        for (int i = 0; i < tabDistances.getColumnCount(); i++){
            col = tModel.getColumn(i);
            col.setMinWidth(5);
        }
        JScrollPane scroll = new JScrollPane(tabDistances);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        
        pano.add(scroll,BorderLayout.CENTER);
        
        this.setContentPane(pano);
    }
    public void initListeners(){
        ;
    }
}
