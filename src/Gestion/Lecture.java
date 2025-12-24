/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestion;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;
import geometrie.Graphe;


public class Lecture {
    /**
     * @author Aurélien
     * @param nomFichier : String
     * @param g : Graphe
     * @throws FileNotFoundException 
     * lit un fichier 
     * @return boolean
     */
    public static boolean lecture (String nomFichier, Graphe g) throws FileNotFoundException{
        //peut être qu'on devra mettre notre lecture dans la classe Graphe
        String ligne = "";
        boolean erreur = false;
        boolean presenceDErreur = false;
        FileInputStream file = new FileInputStream(nomFichier);
        Scanner sc = new Scanner(file);
        boolean continuer = true;
        while (sc.hasNext() && continuer){
            if(ligne.length()>= 18 && ligne.substring(0,18).equals("NODE_COORD_SECTION")){
                continuer = false;
                continue;
            }
            else if (ligne.length()>= 6 && ligne.substring(0,4).equals("NAME")){
                g.setName(ligne.substring(6,ligne.length()));
            }
            else if (ligne.length()>= 9 && ligne.substring(0,7).equals("COMMENT")){
                g.setComment(ligne.substring(9,ligne.length()));
            }
            else if(ligne.length() >= 16 && ligne.substring(0,16).equals("EDGE_WEIGHT_TYPE")){
                if (ligne.substring(ligne.length()-6,ligne.length()).equals("EUC_2D")){
                    g.setEuclidien(true);
                }
                else {
                    g.setEuclidien(false);
                }
            }
            ligne = sc.nextLine();
        }
        String tmp;
        int num = 0;// ne sert à rien pour l'instant
        int taille;
        double coordx = 0.0,coordy = 0.0;
        int i;
        while(sc.hasNext()){
            tmp = "";
            i = 0;
            ligne = sc.nextLine();
            
            taille = ligne.length();
            //pour annuler l'espace qui est parfois présent sans aucune raison
            while (i < taille && ligne.charAt(i) == ' '){
                i++;
            }
            if (ligne.substring(i,ligne.length()).startsWith("EOF")){
                continue;
            }
            //pour lire le numéro du point (pas forcément utile)
            while(i < taille && ligne.charAt(i) != ' '){
                tmp = tmp + ligne.charAt(i);
                i++;
            }
            if (i >= taille){
                erreur = true;
            }
            i++;
            try{
                num = Integer.parseInt(tmp);
            }catch (NumberFormatException e){
                erreur = true;
            }
            //pour lire la première coordonnée
            tmp = "";
            if (g.getEuclidien()){
                while (!erreur && i < taille && ligne.charAt(i) != ' '){
                    tmp = tmp + ligne.charAt(i);
                    i++;
                }
                if (i >= taille){
                    erreur = true;
                }
                try{
                   coordx = Double.parseDouble(tmp); 
                } catch(NumberFormatException e){
                    erreur = true;
                }
            }
            else{
                int D=0,M=0;
                double DD=0;
                //on prend le "D" de la coordonnée
                while (!erreur && i < taille && ligne.charAt(i) != '.'){
                    tmp = tmp + ligne.charAt(i);
                    i++;
                }
                if (i >= taille){
                    erreur = true;
                }
                try{
                   D = Integer.parseInt(tmp); 
                } catch(NumberFormatException e){
                    erreur = true;
                }
                //on prend le "M" de la coordonnée
                tmp = "";
                i++;
                while (!erreur && i < taille && ligne.charAt(i) != ' '){
                    tmp = tmp + ligne.charAt(i);
                    i++;
                }
                if (i >= taille){
                    erreur = true;
                }
                try{
                   M = Integer.parseInt(tmp); 
                } catch(NumberFormatException e){
                    erreur = true;
                }
                //on calcule la coordonnée en x
                DD = D+M/60.0;
                coordx = DD;
            }
            //pour lire la deuxième coordonnée
            tmp = "";
            i++;
            if(g.getEuclidien()){
                while (!erreur && i < taille){
                    tmp = tmp + ligne.charAt(i);
                    i++;
                }
                try{
                    coordy = Double.parseDouble(tmp);
                } catch (NumberFormatException e){
                    erreur = true;
                }
            }
            else{
                int D=0,M=0;
                double DD=0;
                //on prend le "D" de la coordonnée
                while (!erreur && i < taille && ligne.charAt(i) != '.'){
                    tmp = tmp + ligne.charAt(i);
                    i++;
                }
                try{
                   D = Integer.parseInt(tmp); 
                } catch(NumberFormatException e){
                    erreur = true;
                }
                //on prend le "M" de la coordonnée
                tmp = "";
                i++;
                while (!erreur && i < taille && ligne.charAt(i) != ' '){
                    tmp = tmp + ligne.charAt(i);
                    i++;
                }
                try{
                   M = Integer.parseInt(tmp); 
                } catch(NumberFormatException e){
                    erreur = true;
                }
                //on calcule la coordonnée en y
                DD = D+M/60.0;
                coordy = DD;
            }
            //pour ajouter un sommet
            if(!erreur){
                g.addSommet(coordx, coordy, "");
            }
            else{
                presenceDErreur = true;
            }
            erreur = false;  
        }
        return presenceDErreur;
    }
}
