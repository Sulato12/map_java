/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structure;

import geometrie.Graphe;
import geometrie.Sommet;

/**
 *
 * @author Aurélien Claudin
 */
public class HashPrincipal {
    MaillonHash[] hachage;
    int taille;
    
    private class MaillonHash {
        HashDistance tab;
        MaillonHash suiv;

        /**
        * @author Aurélien Claudin
        * @param tabSom : HashDistance
        * @param suivant : MaillonHash
        * constructeur
        */
        public MaillonHash(HashDistance tabSom, MaillonHash suivant){
            this.tab = tabSom;
            this.suiv = suivant;
        }
    }

    /**
     * @author Aurélien Claudin
     * @param taille : int
     * constructeur
     */
    public HashPrincipal(int taille){
        this.taille = taille;
        this.hachage = new MaillonHash[this.taille];
    }
    /**
     * @author Aurélien
     * précondition : le tableau à l'indice correspondant existe
     * @param indice : int
     * @return tab : HashDistance
     * retourne le tableau de hachage correspondant aux distances du sommet dont l'indice est passé en paramètre
     */
    public HashDistance getHashSom(int indice){
        MaillonHash hashCour = hachage[indice%taille];
        int pos = (int)(indice/taille);
        for (int i = 0; i < pos; i++){
            hashCour = hashCour.suiv;
        }
        return hashCour.tab;
    }
    /**
     * @author Aurélien
     * précondition : tous les sommets ont été mis par ordre croissant donc tous les sommets avec un indice moins élevé existent
     * @param indice 
     * ajoute un tableau de hachage de distances au bon endroit dans le tableau de hachage
     */
    public void ajoutHash(int indice){
        HashDistance nouvTab = new HashDistance(taille);
        nouvTab.initialiserMaillon();
        MaillonHash nouvMaillon = new MaillonHash(nouvTab,null);
        MaillonHash cour = hachage[indice%taille];
        if (cour == null){
            hachage[indice%taille] = nouvMaillon;
        }
        else{
            while (cour.suiv != null){
                cour = cour.suiv;
            }
            cour.suiv = nouvMaillon;
        }
    }
    /**
    * @author Aurélien
     * retourne la distance entre les sommets d'id id1 et id2
     * @param id1 : int 
     * @param id2 : int 
     * @return double 
     */
    public double distanceEntre(int id1, int id2){
        HashDistance hashId1 = getHashSom(id1);
        return hashId1.getDistance(id2);
    }

    @Override
    public String toString() {
        return "HashPrincipal{" +", taille=" + taille + "hachage=" + hachage + '}';
    }
}
