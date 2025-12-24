/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testGeometrie;


import geometrie.Graphe;
import geometrie.Sommet;
import static org.junit.Assert.*;
import org.junit.Test;


public class testGraphe {
    
    /**
     * @author Elise Four
     * verifie que le constructeur marche bien
     */
    @Test
    public void testConstructeurParDefaut() {
        Graphe g = new Graphe();
        assertEquals(0, g.getOrdre());
        assertTrue(g.getSommetGraphe().isEmpty());
        assertNotNull(g.getMatriceDistance());
    }
    
    /**
     * @author Elise Four
     * verifie l'ajout de sommet
     */
    @Test
    public void testAjoutSommet() {
        Graphe g = new Graphe();
        Sommet s = g.addSommet(1.0, 2.0, "A");
        assertEquals(1, g.getOrdre());
        assertEquals("A", s.getNom()); // à adapter selon `Sommet`
        assertTrue(g.getSommetGraphe().contains(s));
    }
    
    /**
     * @author Elise Four
     * verifie que la suppression marche bien
     */
    @Test
    public void testSupprimerSommet() {
        Graphe g = new Graphe();
        Sommet s = g.addSommet(1.0, 2.0, "A");
        g.supprimerSommet(s);
        assertFalse(g.getSommetGraphe().contains(s));
    }

    /**
     * @author Elise Four
     * verifie que la reinitialisation fonctionne
     */
    @Test
    public void testReinitialiserSommets() {
        Graphe g = new Graphe();
        g.addSommet(1, 2, "A");
        g.reinitialiserSommets();
        assertEquals(0, g.getSommetGraphe().size());
    }
    
    /**
     * @author Elise Four
     * verifie que le depart et l'arrive de l'algo glouton sont egaux et que la taille est bonne
     */
    @Test
    public void testAlgoGloutonAvec3Sommets() {
        Graphe g = new Graphe();
        g.addSommet(0, 0,"A");
        g.addSommet(1, 0, "B");
        g.addSommet(0, 1, "C");
        g.calculerDistances();

        Sommet[] circuit = g.algoGlouton();
        assertEquals(circuit[0], circuit[circuit.length - 1]); // circuit fermé
        assertEquals(4,circuit.length); // 3 sommets + retour
    }
    
    /**
     * @author Elise Four
     * verifie que le depart et l'arrive de l'algo aleatoire sont egaux et que la taille est bonne
     */
    @Test
    public void testAlgoAleatoireAvec3Sommets() {
        Graphe g = new Graphe();
        g.addSommet(0, 0, "A");
        g.addSommet(1, 0, "B");
        g.addSommet(0, 1, "C");
        g.calculerDistances();

        Sommet[] circuit = g.algoAleatoire();
        assertEquals(circuit[0], circuit[circuit.length - 1]); // circuit fermé
        assertEquals(4, circuit.length); // 3 sommets + retour
    }
    
    /**
     * @author Elise Four
     * verifie que le depart et l'arrive de l'algo insertion sont egaux et que la taille est bonne
     */
    @Test
    public void testAlgoInsertionAvec3Sommets() {
        Graphe g = new Graphe();
        g.addSommet(0, 0, "A");
        g.addSommet(1, 0, "B");
        g.addSommet(0, 1, "C");
        g.calculerDistances();

        Sommet[] circuit = g.algoInsertion();
        assertEquals(circuit[0], circuit[circuit.length - 1]); // circuit fermé
        assertEquals(4, circuit.length); // 3 sommets + retour
    }
    
    /**
     * @author Elise Four
     * verifie que le depart et l'arrive de l'algo LinKernighan sont egaux et que la taille est bonne
     */
    @Test
    public void testAlgoLinKernighanAvec3Sommets() {
        Graphe g = new Graphe();
        g.addSommet(0, 0, "A");
        g.addSommet(1, 0, "B");
        g.addSommet(0, 1, "C");
        g.calculerDistances();

        Sommet[] circuit = g.LinKernighan();
        assertEquals(circuit[0], circuit[circuit.length - 1]); // circuit fermé
        assertEquals(4, circuit.length); // 3 sommets + retour
    }
    
    
    /**
     * @author Elise Four
     * verifie que l'algo glouton marche avec un seul sommet
     */
    @Test
    public void testGloutonCircuitAvecUnSeulSommet() {
        Graphe g = new Graphe();
        g.addSommet(0, 0, "Solo");
        g.calculerDistances();

        Sommet[] res = g.algoGlouton();
        assertEquals(2, res.length);
        assertEquals(res[0], res[1]);
    }
    
    /**
     * @author Elise Four
     * verifie que l'algo aleatoire marche avec un seul sommet
     */
    @Test
    public void testAleatoireCircuitAvecUnSeulSommet() {
        Graphe g = new Graphe();
        g.addSommet(0, 0, "Solo");
        g.calculerDistances();

        Sommet[] res = g.algoAleatoire();
        assertEquals(2, res.length);
        assertEquals(res[0], res[1]);
    }
    
    /**
     * @author Elise Four
     * verifie que l'algo insertion marche avec un seul sommet
     */
    @Test
    public void testInsertionCircuitAvecUnSeulSommet() {
        Graphe g = new Graphe();
        g.addSommet(0, 0, "Solo");
        g.calculerDistances();

        Sommet[] res = g.algoInsertion();
        assertEquals(2, res.length);
        assertEquals(res[0], res[1]);
    }
    
    /**
     * @author Elise Four
     * verifie que l'algo LinKerdighan marche avec un seul sommet
     */
    @Test
    public void testLinKerdighanCircuitAvecUnSeulSommet() {
        Graphe g = new Graphe();
        g.addSommet(0, 0, "Solo");
        g.calculerDistances();

        Sommet[] res = g.LinKernighan();
        assertEquals(2, res.length);
        assertEquals(res[0], res[1]);
    }
}


