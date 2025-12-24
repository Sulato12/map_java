/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testStructure;



import static org.junit.Assert.*;
import org.junit.Test;
import structure.HashDistance;




public class testHashDistance {

    /**
     * @author Elise Four
     * verifie que l'initialisation est bonne
     */

    @Test
    public void testInitialisation() {
        HashDistance hd = new HashDistance(10);
        hd.initialiserMaillon();
        for (int i = 0; i < hd.getTailleHash(); i++) {
            assertNotNull(hd.getDistances()[i]);
        }
    }
    
    /**
     * @author Elise Four
     * verifie que le constructeur est vide
     */

    @Test
    public void testConstructeur() {
        HashDistance hd = new HashDistance(10);
        assertEquals(10, hd.getTailleHash());
        assertNotNull(hd.getDistances());
    }
    
    /**
     * @author Elise Four
     * verifie le toString
     */

    @Test
    public void testToString() {
        HashDistance hd = new HashDistance(3);
        hd.initialiserMaillon();
        String result = hd.toString();
        assertNotNull(result);
        assertTrue(result.contains("tailleHash=3"));
    }
}
