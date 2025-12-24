/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testStructure;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import structure.HashDistance;
import structure.HashPrincipal;




public class testHashPrincipal {
    private HashPrincipal hp;

    /**
     * @author Elise Four
     * avant chaque test on cree un HashPrincipal de taille 3
     */

    @Before
    public void setUp() {
        hp = new HashPrincipal(3); // taille = 3
    }

    /**
     * @author Elise Four
     * verifie l'ajout d'un maillon et la recuperation de son nom
     */
    @Test
    public void testAjoutEtGetHashSom() {
        hp.ajoutHash(0); // doit créer un MaillonHash à l’indice 0
        assertNotNull(hp.getHashSom(0));
    }

    /**
     * @author Elise Four
     * verifie que l'on peut ajouter plusieur maillon dont le hash est le meme
     */
    @Test
    public void testAjoutPlusieursHashDansMêmeCase() {
        hp.ajoutHash(0); // id = 0 => index = 0, pos = 0
        hp.ajoutHash(3); // id = 3 => index = 0, pos = 1
        hp.ajoutHash(6); // id = 6 => index = 0, pos = 2

        assertNotNull(hp.getHashSom(0));
        assertNotNull(hp.getHashSom(3));
        assertNotNull(hp.getHashSom(6));

        assertNotSame(hp.getHashSom(0), hp.getHashSom(3));
        assertNotSame(hp.getHashSom(3), hp.getHashSom(6));
    }

    /**
     * @author Elise Four
     * verifie que les distances sont bonnes
     */
    @Test
    public void testDistanceEntre() {
        hp.ajoutHash(0);
        hp.ajoutHash(1);

        hp.getHashSom(0).modifId(1, 12.0);
        assertEquals(12.0, hp.distanceEntre(0, 1), 0.0001);
    }

    /**
     * @author Elise Four
     * verifie que le toString
     */
    @Test
    public void testToString() {
        hp.ajoutHash(0);
        String s = hp.toString();
        assertNotNull(s);
        assertTrue(s.contains("taille=3"));
    }

    /**
     * @author Elise Four
     * verifie que l'ajout et la distance pour les Hash 
     */
    @Test
    public void testAjoutEtDistanceLongueListe() {
        for (int i = 0; i < 10; i++) {
            hp.ajoutHash(i);
            hp.getHashSom(i).modifId((i + 1), i * 1.5);
        }

        assertEquals(9 * 1.5, hp.distanceEntre(9, 10), 0.0001);
    }

    /**
     * @author Elise Four
     * verifie que l'ajout ne cree pas de doublon lorsque le hash est le meme
     */
    @Test
    public void testAjoutHashSansDoublons() {
        hp.ajoutHash(0);
        HashDistance h1 = hp.getHashSom(0);
        hp.ajoutHash(3); // Même index (3 % 3 = 0), nouveau Maillon

        HashDistance h2 = hp.getHashSom(3);
        assertNotSame(h1, h2);
    }


}
