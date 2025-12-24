/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testGeometrie;



import geometrie.Coordonnees;
import static org.junit.Assert.*;
import org.junit.Test;



public class testCoordonnees {
    
    /**
     * @author Elise Four
     * verifie que les distances euclidiennes sont justes
     */
    @Test
    public void testDistanceEuclidienne() {
        Coordonnees c1 = new Coordonnees(0, 0, true);
        Coordonnees c2 = new Coordonnees(3, 4, true); // distance = 5
        assertEquals(5.0, c1.distance(c2), 1e-9);
    }
    
    /**
     * @author Elise Four
     * verifie que des coordonnees egales le sont bien et que hashCode fonctionne
     */
    @Test
    public void testEqualsEtHashCode() {
        Coordonnees c1 = new Coordonnees(1.0, 2.0, true);
        Coordonnees c2 = new Coordonnees(1.0, 2.0, true);
        Coordonnees c3 = new Coordonnees(1.0, 2.0, false);

        assertEquals(c1, c2);
        assertNotEquals(c1, c3);
        assertEquals(c1.hashCode(), c2.hashCode());
    }
    
    /**
     * @author Elise Four
     * verifie que le toString est bon
     */
    @Test
    public void testToString() {
        Coordonnees c = new Coordonnees(3.14, 2.72, true);
        String expected = "Classe Coordonnees, coordx : 3.14, coordy : 2.72, euclidien : true";
        assertEquals(expected, c.toString());
    }

    /**
     * @author Elise Four
     * verifie que le type est bon
     */
    @Test
    public void testInegaliteTypes() {
        Coordonnees c = new Coordonnees(1.0, 1.0, true);
        assertNotEquals(c, "une chaîne");
    }
}

    
    

    
    

    
    


    

