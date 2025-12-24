/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geometrie;

import geometrie.Coordonnees;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Sommet {
    private int id;
    private Coordonnees coord;
    private String nom;
    private String description;
    private boolean selectionne;
    private static List<Integer> idSupp = new ArrayList<>();
    private static int dernierId = 0;

    /**
    * @param x : double
    * @param y : double
    * @param nom : String
    * @param euclidien : boolean
    * @param select : boolean
    * @author Aurelien Claudin
    * constructeur du sommet
    */
    public Sommet(double x,double y, String nom, boolean euclidien,boolean select){
        attribuerId();
        this.coord = new Coordonnees(x,y,euclidien);
        this.nom = nom;
        if(nom.equals("")){
            this.nom = String.valueOf((id+1));
        }
        this.selectionne = select;

        
    }

    /**
    * @author Aurelien Claudin
    * attribue un id au sommet
    */
    private void attribuerId(){
        if (idSupp.isEmpty()){
            id = dernierId;
            dernierId += 1;
        }
        else{
            id = (int)idSupp.get(0);
            idSupp.remove(0);
        }
    }

    /**
    * @author Aurelien Claudin
    * @return String
    * renvoie la description du sommet
    */
    public String getDescription() {
        return description;
    }
    
    /**
    * @param nouvD : String
    * @author Aurelein Claudin
    * change la description
    */
    public void setDescription(String nouvD){
        this.description = nouvD;
    }
    
    /**
    * @author Aurelien Claudin
    * reinitialise le compteur d'id
    */
    public static void reinitialiserId(){
        dernierId =0;
        idSupp.clear();
        
    }
    
    /**
    * @author Aurelien Claudin
    * @return boolean
    * indique si le sommet est selectionne
    */
    public boolean getSelect(){
        return this.selectionne;
    }
    
    /**
    * @author Aurelien Claudin
    * @return int
    * compteur de sommet pour l'id
    */
    public static int NbSupp(){
        return idSupp.size();
    }
    
    /**
    * @author Aurelein Claudin
    * @return String
    * renvoie l'affichage du sommet
    */
    @Override
    public String toString() {
        return "Sommet{" + "id=" + id + ", coord=" + coord + ", nom=" + nom + '}';
    }
    
    /**
    * @author Aurelien Claudin
    * @return int
    * renvoie le dernier id atribue
    */
    public static int getDernierId(){
        return dernierId;
    }
    /**
     * @author Aurélien
     * @return int
     * guetteur qui renvoie l'identifiant du sommet
     */
    public int getId(){
        return this.id;
    }
    /**
     * guetteur qui renvoie le nom du sommet
     * @author Aurélien Claudin
     * @return : String
     */
    public String getNom(){
        return this.nom;
    }
    /**
     * guetteur qui renvoie les coordonnées associés au sommet
     * @author Aurélien Clzudin
     * @return coord
     */
    public Coordonnees getCoord(){
        return this.coord;
    }

    /**
     * methode qui modifie la valeur de l'attribut nom
     * @param nom : String
     * @author Aurelien Claudin
     */
    public void setNom(String nom){
        this.nom = nom;
    }

    /**
     * @param id : int
     * @author Aurelien Claudin
     * ajoute un id a IdSupp
     */
    public static void addIdSupp(int id){
        idSupp.add(id);
    }
    
     /**
     * @author Aurelien Claudin
     * change la selection
     */
    public void changeSelect(){
        this.selectionne = !selectionne;
    }

     /**
     * @param id : int
     * @author Aurelien Claudin
     * @return boolean
     * indique si un sommet a ete supprimer d'apres son id
     */
    public static boolean estSupp(int id){
        return idSupp.contains(id);
    }
    
     /**
     * @author Aurelien Claudin
     * @return boolean
     * indique si aucun sommet n'a ete supprime
     */
    public static boolean AucunSupp(){
        return idSupp.isEmpty();
    }
    
     /**
     * @author Aurelien Claudin
     * supprime le sommet
     */
    public void supprimer(){
        idSupp.add(this.id);
    }

    /**
     * methode qui compare un objet avec l'instance au niveau de leur contenu
     * @author Aurélien Claudin
     * @param o : Object
     * @return retourne un booléen true si o est égal à this et false sinon
     */
    @Override
    public boolean equals(Object o){
        if (!(o instanceof Sommet)){
            return false;
        }
        Sommet s = (Sommet)o;
        return this.coord.equals(s.coord) && this.nom.equals(s.nom);
    }
}
