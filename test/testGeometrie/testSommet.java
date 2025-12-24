/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testGeometrie;


import geometrie.Coordonnees;
import geometrie.Sommet;
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;


public class testSommet {
    
    /**
     * @author Elise Four
     * avant chaque test on reinitialise les id
     */
    @Before
    public void resetIds() {
        Sommet.reinitialiserId(); // Remet les ID à 0 avant chaque test
    }

    /**
     * @author Elise Four
     * verifie que la creation de sommet marche
     */
    @Test
    public void testCreationSommet() {
        Sommet s = new Sommet(1.0, 2.0, "A", true, true);
        assertEquals(0, s.getId());
        assertEquals("A", s.getNom());
        assertTrue(s.getSelect());
        Coordonnees coord = new Coordonnees(1.0,2.0,true);
        assertEquals(coord,s.getCoord());
    }

    /**
     * @author Elise Four
     * verifie que l'attribution automatique d'id fonctionne bien
     */
    @Test
    public void testAttributionIdAuto() {
        Sommet s1 = new Sommet(0, 0, "S1", true, false);
        Sommet s2 = new Sommet(1, 1, "S2", true, false);
        assertEquals(0, s1.getId());
        assertEquals(1, s2.getId());
    }

    /**
     * @author Elise Four
     * verifie que l'ajout automatique d'id prenne en compte la suppression d'un sommet
     */
    @Test
    public void testReutilisationIdSupp() {
        Sommet s1 = new Sommet(0, 0, "S1", true, false);
        int id1 = s1.getId();
        s1.supprimer(); // Marquer l'ID comme supprimé

        Sommet s2 = new Sommet(1, 1, "S2", true, false);
        assertEquals(id1, s2.getId()); // Devrait réutiliser l’ID de s1
    }

    /**
     * @author Elise Four
     * verifie que le changement de estSelectionne fonctionne
     */
    @Test
    public void testChangeSelect() {
        Sommet s = new Sommet(0, 0, "Test", true, false);
        assertFalse(s.getSelect());
        s.changeSelect();
        assertTrue(s.getSelect());
    }

    /**
     * @author Elise Four
     * verifie que 2 sommets egaux sont bien egaux
     */
    @Test
    public void testEquals() {
        Sommet s1 = new Sommet(0, 0, "A", true, false);
        Sommet s2 = new Sommet(0, 0, "A", true, false);
        assertTrue(s1.equals(s2));
    }

    /**
     * @author Elise Four
     * verifie que 2 sommets differents sont bien differents
     */
    @Test
    public void testEqualsFalseWithDifferentCoord() {
        Sommet s1 = new Sommet(0, 0, "A", true, false);
        Sommet s2 = new Sommet(1, 1, "A", true, false);
        assertFalse(s1.equals(s2));
    }

    /**
     * @author Elise Four
     * verifie le ToString
     */
    @Test
    public void testToStringNotNull() {
        Sommet s = new Sommet(1, 2, "S", true, true);
        String str = s.toString();
        assertNotNull(str);
        assertTrue(str.contains("id"));
        assertTrue(str.contains("coord"));
    }

}
