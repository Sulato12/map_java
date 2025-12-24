/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testModele;


import geometrie.Coordonnees;
import geometrie.Graphe;
import geometrie.Sommet;
import modele.ListGrapheModel;
import static org.junit.Assert.*;
import org.junit.Test;

public class testListGrapheModel {

    /**
     * @author Elise Four
     * verifie que le modele est vide si le graphe est vide
     */
    @Test
    public void testModelVide() {
        Graphe g = new Graphe();
        ListGrapheModel model = new ListGrapheModel(g);

        assertEquals(0, model.getSize());
    }
    
    /**
     * @author Elise Four
     * verifie que l'ajout des sommet et le getElement fonctionne
     */

    @Test
    public void testAjoutSommetEtGetElementAt() {
        Graphe g = new Graphe();
        g.addSommet(10.0, 20.0, "A");

        ListGrapheModel model = new ListGrapheModel(g);

        assertEquals(1, model.getSize());
        Sommet s = (Sommet) model.getElementAt(0);
        assertEquals("A", s.getNom());
        Coordonnees coor = new Coordonnees(10.0,20.0, true);
        assertEquals(coor, s.getCoord());
    }
    

}
