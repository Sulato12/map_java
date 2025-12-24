/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testGestion;

import Gestion.EcritureFichier;
import geometrie.Sommet;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.Assert.*;
import org.junit.Test;





public class testEcritueFichier {
    /*
    /**
     * @author Elise Four
     * verifie que la comparaison du meilleur poid fonctionne
     ****  A BESOIN DE JUNIT5 POUR FONCTIONNER
     **** JUNIT5 PAS COMPATIBLE AVEC ANT
    @TempDir
    static Path tempDir;

    @Test
    void testMeilGI() {
        EcritureFichier ef = assertDoesNotThrow(EcritureFichier::new);
        assertEquals(3.0, ef.meilGI(5.0, 3.0));
        assertEquals(2.0, ef.meilGI(2.0, 8.0));
    }
*/  

    /**
     * @author Elise Four
     * verifie que la ligne est bien ecrite est juste
     */
    @Test
    public void testEcritureLigne() throws IOException {
        EcritureFichier ef = new EcritureFichier();
        File resFile = new File("resultatsX_Y.txt");

        if (resFile.exists()) resFile.delete(); 

        ef.ecritureLigne("TestFile", 12.5, 9.3, 9.3);

        assertTrue(resFile.exists());

        String contenu = Files.readString(resFile.toPath());
        assertTrue(contenu.contains("TestFile"));
        assertTrue(contenu.contains("12.5"));
        assertTrue(contenu.contains("9.3"));
    }
/*
    @Test
    public void testCreationVoyage() throws IOException {
        EcritureFichier ef = new EcritureFichier();
        Sommet.reinitialiserId();

        Sommet[] sommets = new Sommet[]{
                new Sommet(1, 1, "A", true, true),
                new Sommet(2, 2, "B", true, true),
                new Sommet(3, 3, "C", true, true)
        };

        File voyageFile = tempDir.resolve("voyageTest.txt").toFile();
        ef.creationVoyage(voyageFile.getAbsolutePath(), sommets);

        assertTrue(voyageFile.exists());

        String content = Files.readString(voyageFile.toPath());
        for (Sommet s : sommets) {
            assertTrue(content.contains(String.valueOf(s.getId())));
        }
    } 
*/

}
