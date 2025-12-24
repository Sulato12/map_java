/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testApplication;
import geometrie.Graphe;
import java.io.FileNotFoundException;
import static org.junit.Assert.*;
import org.junit.Test;


public class testLogiciel {
    
    /**
     * @author Elise Four
     * verifie que le graphe est bien cree
     */
    @Test
    public void testChargementGraphe() throws FileNotFoundException  {
    Graphe g = new Graphe("DataTest/test6.txt");
    assertNotNull(g);
    }
    
}