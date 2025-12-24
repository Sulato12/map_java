/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structure;


public class HashDistance {
    private MaillonDist[] distances;
    private int tailleHash;
    private class MaillonDist {
        double distance;
        MaillonDist suiv;

        /**
        * @param distance : double
        * @param suivant : MaillonDist
        * @author Aurelien Claudin
        * constructeur de MaillonDist
        */
        public MaillonDist(double distance, MaillonDist suivant) {
            this.suiv = suivant;
            this.distance = distance;
        }
        public MaillonDist(MaillonDist suiv){
            this.suiv = suiv;
        }
    }

     /**
     * @author Aurelien Claudin
     * @param taille : int
     * constructeur de HashDistance
     */
    public HashDistance(int taille){
        this.tailleHash = taille;
        distances = new MaillonDist[tailleHash];
    }
    /**
    * @author Aurelien Claudin
     * modifie la distance du sommet par rapport à celui dont l'id est id
     * @param id : int
     * @param dist : double
     */
    public void modifId(int id,double dist){
        MaillonDist cour = accederMaillon(id);
        cour.distance = dist;
    }

    /**
     * renvoie l'affichage en chaine de caractère correspondant à l'objet
     * @return String
     */
    @Override
    public String toString() {
        return "HashDistance{" + "distances=" + distances + ", tailleHash=" + tailleHash + '}';
    }
    /**
    * @author Aurelien Claudin
     * initialise les tailleHash maillons qui contiendront des distances
     */
    public void initialiserMaillon() {
        for (int i = 0; i < this.tailleHash ; i++){
            this.distances[i] = new MaillonDist(null);
        }
    }
    /**
    * @author Aurelien Claudin
     * renvoie le MaillonDist correspondant à l'id rentré en paramètre
     * @param id : int 
     * @return cour : MaillonDist
     */
    public MaillonDist accederMaillon(int id){
        MaillonDist cour = distances[id%tailleHash];
        for (int i = 0; i < (int)id/tailleHash;i++){
            if (cour.suiv == null){
                cour.suiv = new MaillonDist(null);
            }
            cour = cour.suiv;
        }
        return cour;
    }
    /**
    * @author Aurelien Claudin
     * renvoies le tableau de MaillonDist contenant les  distances
     * @return MaillonDist[]
     */
    public MaillonDist[] getDistances() {
        return distances;
    }
    /**
    * @author Aurelien Claudin
     * renvoies tailleHash qui est la la longueur de l'attribut tableau de MaillonDist
     * @return int
     */
    public int getTailleHash() {
        return tailleHash;
    }
    /**
    * @author Aurelien Claudin
     * renvoie la distance du maillon correspondant à l'id en paramètre
     * @param id : int
     * @return double
     */
    public double getDistance(int id) {
        MaillonDist md = accederMaillon(id) ;
        return md.distance ;
    }
}
