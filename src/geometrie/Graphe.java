/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geometrie;

import Gestion.Lecture;
import Vue.DemandeNombreLieux;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.swing.JOptionPane;
import structure.*;


public class Graphe {
    private ArrayList<Sommet> sommetGraphe;
    private boolean euclidien;
    private String nom,commentaires;
    private int ordre;
    HashPrincipal matriceDistance;

    /**
     * @author Aurélien Claudin
     * constructeur de graphe quand il n'y a pas de fichier
     */
    public Graphe(){//constructeur simple
        this.sommetGraphe = new ArrayList<>();
        this.euclidien = true;
        this.ordre  = 0;
        this.calculerDistances();        
    }

    /**
     * @author Aurélien
     * @param nomFichier : String
     * @throws FileNotFoundException 
     * constructeur de graphe avec un fichier
     */
    public Graphe(String nomFichier) throws FileNotFoundException{
        this.sommetGraphe = new ArrayList<>();
        this.ordre = 0;
        if (Lecture.lecture(nomFichier,this)){
            JOptionPane.showMessageDialog(null,"Attention, votre fichier contient des données corrompues, vérifiez le format de celui-ci", "fichier corrompu", JOptionPane.ERROR_MESSAGE);
        }
        this.calculerDistances();
    }

    /**
     * @author Aurélien Claudin
     * reinitialise les sommets du graphe, remet le graphe a zero
     */
    public void reinitialiserSommets(){
        sommetGraphe = new ArrayList<>();
        ordre = 0;
        Sommet.reinitialiserId();
    }
    
    /**
     * @author Aurélien Claudin
     * @param s : Sommet
     * supprime un sommet
     */
    public void supprimerSommet(Sommet s){
        s.supprimer();
        sommetGraphe.remove(s);
        this.diminuerOrdre();
    }
    
    /**
     * @author Aurélien Claudin
     * @param b : boolean
     * change en euclidien ou en geographique
     */
    public void setEuclidien(boolean b){
        this.euclidien = b;
    }
    
    /**
     * @author Aurélien Claudin
     * indique le graphe est euclidien ou non
     * @return : boolean
     */
    public boolean getEuclidien(){
        return this.euclidien;
    }
    
    /**
     * @author Aurélien Claudin
     * @param nom : String
     * change le nom du graphe
     */
   public void setName(String nom){
       this.nom = nom;
   }
   
   /**
     * @author Aurélien Claudin
     * @param commentaire : String
     * change le commentaire du graphe
     */
    public void setComment(String commentaire){
        this.commentaires = commentaire;
    }
    
    /**
     * @author Aurélien Claudin
     * @return String
     * renvoie le nom du graphe
     */
    public String getName(){
        return this.nom;
    }
    
    /**
     * @author Aurélien Claudin
     * @return String
     * renvoie le commentaire du graphe
     */
    public String getComment(){
        return this.commentaires;
    }
    
    /**
     * @author Aurélien Claudin
     * @return int
     * renvoie l'ordre du graphe
     */
    public int getOrdre(){
        return ordre;
    }
    
    /**
     * @author Aurélien Claudin
     * @return ArrayList de Sommet
     * renvoie une liste contenant les sommets du graphe
     */
    public ArrayList<Sommet> getSommetGraphe(){
        return this.sommetGraphe;
    }

    /**
     * @author Aurélien Claudin
     * @return HashPrincipal
     * renvoie la matrice des distances
     */
     public HashPrincipal getMatriceDistance(){
        return this.matriceDistance;
    }

    /**
     * @author Aurélien Claudin
     * augmente l'ordre de 1
     */
    public void augmenterOrdre(){
        this.ordre += 1; 
    }
    
    /**
     * @author Aurélien Claudin
     * @return Sommet[]
     * renvoie le meilleur des 4 circuits donné par les 4 algo
     */
    public Sommet[] meilleurCircuit(){
        Sommet[] autreCircuit;
        double autrePoids;
        Sommet[] courtCircuit = this.LinKernighan();
        double poidsCourt = poidsCircuit(courtCircuit);
        
        autreCircuit = this.algoGlouton();
        autrePoids = poidsCircuit(autreCircuit);
        if (autrePoids < poidsCourt){
            poidsCourt = autrePoids;
            courtCircuit = autreCircuit;
        }
        autreCircuit = this.algoInsertion();
        autrePoids = poidsCircuit(autreCircuit);
        if (autrePoids < poidsCourt){
            poidsCourt = autrePoids;
            courtCircuit = autreCircuit;
        }
        autreCircuit = this.algoAleatoire();
        autrePoids = poidsCircuit(autreCircuit);
        if (autrePoids < poidsCourt){
            poidsCourt = autrePoids;
            courtCircuit = autreCircuit;
        }
        return courtCircuit;
        //return this.algoInsertion();
    }

    /**
     * @author Aurélien Claudin
     * diminue l'ordre de 1
     */
    public void diminuerOrdre(){
        this.ordre -= 1;
    }
    /**
     * @author Aurélien
     * @param x : double
     * @param y : double
     * @param nom : String
     * rajoute un sommet à la liste de sommets graphe 
     * @return : Sommet
     */
    public Sommet addSommet(double x, double y, String nom){
        Sommet som = new Sommet(x,y,nom,euclidien,true);
        sommetGraphe.add(som);
        augmenterOrdre();
        return som;
    }
    
    /**
     * @author Aurélien Claudin
     * @param x : double
     * @param y : double
     * @param nom : String
     * @return Sommet
     * ajoute un sommet en recalculant
     */
    public Sommet addNouvSommet(double x, double y, String nom){
        Sommet som = new Sommet(x,y,nom,euclidien,true);
        sommetGraphe.add(som);
        
        if (som.getId() == ordre){
            matriceDistance.ajoutHash(ordre);
        }
        augmenterOrdre();
        //à changer
        this.recalculer(som);
        return som;
    }

    /**
     * @author Aurélien Claudin
     * affiche tous les sommets du graphe
     */
    public void afficheGraphe(){
        for (Sommet som : sommetGraphe){
            System.out.println("id : "+som.getId()+", coordonnees : "+som.getCoord().toString());
        }
    }

    /**
     * @author Aurélien Claudin
     * met a jour la matrice des distances
     */
    public void calculerDistances() {
        if (this.ordre > 10){
            this.matriceDistance = new HashPrincipal(this.ordre);
        }
        else{
            this.matriceDistance = new HashPrincipal(10);
        }
        for (Sommet som : sommetGraphe){
            matriceDistance.ajoutHash(som.getId());
            System.out.println(som.getId());
        }
        Iterator<Sommet> it = sommetGraphe.iterator();
        HashDistance tabSommetP,tabS;
        Sommet somP;
        Coordonnees coordP,coordS;
        double distance;
        while(it.hasNext()){
            somP = (Sommet)it.next();
            if (!Sommet.estSupp(somP.getId())){
                coordP = somP.getCoord();
                tabSommetP = matriceDistance.getHashSom(somP.getId());
                for (Sommet s : sommetGraphe){
                    if (!Sommet.estSupp(s.getId())){
                        coordS = s.getCoord(); 
                        if (somP.getId() <= s.getId()){
                            distance = coordP.distance(coordS);
                            tabS = matriceDistance.getHashSom(s.getId());
                            tabSommetP.modifId(s.getId(),distance);
                            tabS.modifId(somP.getId(), distance);
                        }
                    }
                } 
            }
        }
    }
    

    /**
     * @author Aurélien Claudin
     * renvoie la liste des sommets selectionnes
     * @return : ArrayList de Sommet
     */
    public ArrayList<Sommet> getSommetsSelect(){
        ArrayList<Sommet> somSelect = new ArrayList<>();
        for (Sommet s : sommetGraphe){
            if (s.getSelect()){
                somSelect.add(s);
            }
        }
        return somSelect;
    }
    
    /**
     * @author Aurélien Claudin
     * renvoie le nombre de sommet selectionne
     * @return : int
     */
    public int getNbSelect(){
        int nb = 0;
        for (Sommet s : sommetGraphe){
            if (s.getSelect()){
                nb += 1;
            }
        }
        return nb;
    }
    
    /**
     * @param s : Sommet
     * @author Aurélien Claudin
     * met a jour la matrice des distances en ajoutant un sommet
     */
    public void recalculer(Sommet s){
        HashDistance hd;
        matriceDistance.ajoutHash(s.getId());
        HashDistance hashS = matriceDistance.getHashSom(s.getId());
        for (Sommet som : sommetGraphe){
            if (!Sommet.estSupp(som.getId())){
                hd = matriceDistance.getHashSom(som.getId());
                hd.modifId(s.getId(), s.getCoord().distance(som.getCoord()));
                hashS.modifId(som.getId(), s.getCoord().distance(som.getCoord()));
            }
        }  
    }
    

    /**
    * @author Aurelien
    * @return Sommet[]
    * creer le circuit en suivant l'algo de LinKernighan
    */
    public Sommet[] LinKernighan(){
        int nbSelect = getNbSelect();
        Sommet[] tabFinal = getSommetsSelect().toArray(new Sommet[nbSelect+1]);
        tabFinal[nbSelect] = tabFinal[0];
        double poidsGraphe = 0;
        boolean amelioration = true;
        double gain;
        HashDistance distanceSom ;
        poidsGraphe = poidsCircuit(tabFinal);
        while(amelioration){
            amelioration = false;
            for (int i = 0; i < tabFinal.length; i++){
                for (int j = i+2; j < tabFinal.length ; j++){
                    gain = LK2Opt(i,j,tabFinal);
                    if (gain > 0){
                        amelioration = true;
                        echangeSommet((i+1)%tabFinal.length,j,tabFinal);
                    }
                }
            }
        }
        return tabFinal;
    }
    
    /**
    * @param depart : int
    * @author Elise Four
    * @return Sommet[]
    * creer le circuit d'apres le poid de depart en suivant l'algo de LinKernighan
    */
    public Sommet[] LinKernighanD(int depart){
        int nbSelect = getNbSelect();
        Sommet[] tabFinal = getSommetsSelect().toArray(new Sommet[nbSelect+1]);
        echangeSommet(depart, 0, tabFinal);
        tabFinal[ordre] = tabFinal[0];
        double poidsGraphe = 0;
        boolean amelioration = true;
        double gain;
        HashDistance distanceSom ;
        poidsGraphe = poidsCircuit(tabFinal);
        while(amelioration){
            amelioration = false;
            for (int i = 0; i < tabFinal.length; i++){
                for (int j = i+2; j < tabFinal.length ; j++){
                    gain = LK2Opt(i,j,tabFinal);
                    if (gain > 0){
                        amelioration = true;
                        echangeSommet((i+1)%tabFinal.length,j,tabFinal);
                    }
                }
            }
        }
        return tabFinal;
    }
    
    /**
     * @author Aurelien Claudin
     * @param soms : Sommet[]
     * @return double
     * renvoie le poid du circuit pour une liste de sommet
     */
    public double poidsCircuit(Sommet[] soms){
        double poidsGraphe = 0;
        for (int i = 0; i < soms.length-1; i++){
            poidsGraphe += matriceDistance.distanceEntre(soms[i].getId(), soms[i+1].getId());
        }
        return poidsGraphe;
    }
    
    /**
    * @param soms : ArrayList de Sommet
    * @author Elise Four
    * @return double
    * renvoie le poid du circuit pour une ArrayList
    */
    public double poidsCircuitA(ArrayList<Sommet> soms){
        double poidsGraphe = 0;
        for (int i = 0; i < soms.size()-1; i++){
            poidsGraphe += matriceDistance.distanceEntre(soms.get(i).getId(), soms.get(i+1).getId());
        }
        return poidsGraphe;
    }

    /**
     * prend 4 points à la suite en paramètre et renvoie la différence entre le chemin de base et un chemin avec des points échangés
    * @param i : int
    * @param j : int
    * @param tab : Sommet[]
    * @author Aurelien Claudin
    * @return double
    */
    private double LK2Opt(int i, int j,Sommet[] tab){
        int idI = tab[i].getId(),idI2 = tab[(i+1)%tab.length].getId(),idJ = tab[j].getId(),idJ2 = tab[(j+1)%tab.length].getId();
        double avant = matriceDistance.distanceEntre(idI, idI2)+ matriceDistance.distanceEntre(idJ, idJ2);
        double apres = matriceDistance.distanceEntre(idI, idJ)+ matriceDistance.distanceEntre(idI2, idJ2);
        return avant - apres;
    }

    /**
    * @author Aloys Gayet
    * @return Sommet[]
    * creer le circuit en suivant l'algo Glouton
    */
   public Sommet[] algoGlouton(){
        
        int dernierid = getNbSelect()-1 ;
        Sommet[] cheminfinal = new Sommet[getNbSelect()+1] ;
        int distanceChemin ;
        int distancemin = Integer.MAX_VALUE ;
        int i ;
        int courantprov ;
        
        int indexSommetProche = 0 ;
        int nbSommetNonUtilise ;
        Sommet[] tab = getSommetsSelect().toArray(new Sommet[0]) ; //Crée un tableau contenant tous les éléments de l'arrayliste avec la bonne taille
        Sommet[] chemin = new Sommet[getNbSelect()+1] ;
        HashDistance hdCourant ;
        
        for(int courant = 0 ; courant <= dernierid ; courant++ ) {
            courantprov = courant ;
        distanceChemin = 0 ;
        chemin[0] = tab[courant] ;
        nbSommetNonUtilise = dernierid;
        echangeSommet(courant, nbSommetNonUtilise, tab) ;
        courant = nbSommetNonUtilise;
        
        while(nbSommetNonUtilise > 0) {
            hdCourant = matriceDistance.getHashSom(tab[courant].getId()); //Génére la table de hashage des distances du sommet courant
            indexSommetProche = 0 ;
            for(i = 0 ; i < nbSommetNonUtilise  ; i++){
                if(hdCourant.getDistance(tab[i].getId()) < hdCourant.getDistance(tab[indexSommetProche].getId()))
                    indexSommetProche = i ;
            }    
           distanceChemin += hdCourant.getDistance(tab[indexSommetProche].getId());
            nbSommetNonUtilise-- ;
            chemin[dernierid-nbSommetNonUtilise] = tab[indexSommetProche] ;
            
            echangeSommet(indexSommetProche, nbSommetNonUtilise, tab);
            courant = nbSommetNonUtilise;
            }
         chemin[getNbSelect()] = chemin[0] ;
         distanceChemin += matriceDistance.distanceEntre(chemin[getNbSelect() - 1].getId(), chemin[0].getId());//getHashSom(chemin[getNbSelect() - 1].getId()).getDistance(chemin[0].getId());
            
            if(distanceChemin < distancemin){
                distancemin = distanceChemin ;
                cheminfinal = Arrays.copyOf(chemin, chemin.length) ;
        }
        courant = courantprov ;
        }
        return cheminfinal ;
    }
    
    /**
    * @param courant : int
    * @author Elise Four
    * @return Sommet[]
    * creer le circuit d'apres un depart selon l'algo glouton
    */
    public Sommet[] algorithmeGloutonD(int courant){
        
        int dernierid = ordre-1 ;
        
        int indexSommetProche = 0 ;
        int nbSommetNonUtilise = dernierid;
        Sommet[] tab = sommetGraphe.toArray(new Sommet[0]) ; //Crée un tableau contenant tous les éléments de l'arrayliste avec la bonne taille
        Sommet[] chemin = new Sommet[ordre+1] ;
        HashDistance hdCourant ;
        chemin[0] = tab[courant] ;
        echangeSommet(courant, nbSommetNonUtilise, tab) ;
        
        while(nbSommetNonUtilise > 0) {
            courant = nbSommetNonUtilise ;
            hdCourant = matriceDistance.getHashSom(tab[courant].getId()); //Génére la table de hashage des distances du sommet courant
            indexSommetProche = 0 ;
            for(int i = 0 ; i < nbSommetNonUtilise - 1 ; i++){
                if(hdCourant.getDistance(tab[i].getId()) < hdCourant.getDistance(tab[indexSommetProche].getId()))
                    indexSommetProche = i ;
            }    
            nbSommetNonUtilise-- ;
            chemin[dernierid-nbSommetNonUtilise] = tab[indexSommetProche] ;
            
            echangeSommet(indexSommetProche, nbSommetNonUtilise, tab);
        }
        chemin[ordre] = chemin[0];
        return chemin;
    }
    
    
    /**
    * @param a : int
    * @param b : int
    * @param tab : Sommet[]
    * @author Aloys Gayet
    * echange 2 sommet dans la liste d'apres leur id
    */
    public static void echangeSommet(int a , int b , Sommet[] tab){
        Sommet echange = tab[a] ;
        tab[a] = tab[b] ;
        tab[b] = echange ;
    }
    
    /**
    * @author Aurelien Claudin
    * @return Sommet[]
    * creer le circuit aleatoirement
    */
    public Sommet[] algoAleatoire(){
        Sommet[] tabSomFinal = getSommetsSelect().toArray(new Sommet[getNbSelect()+1]);
        Sommet[] copySommets = getSommetsSelect().toArray(new Sommet[0]);
        int nbAlea;
        Random rd = new Random();
        for (int i = 0; i < copySommets.length ; i++){
            nbAlea = rd.nextInt(copySommets.length-i);
            tabSomFinal[i] = copySommets[i+nbAlea];
            echangeSommet(i,i+nbAlea,copySommets);
        }
        tabSomFinal[getNbSelect()] = tabSomFinal[0];
        return tabSomFinal;
    }
    
    /**
    * @param depart : int
    * @author Elise Four
    * @return Sommet[]
    * creer le circuit d'apres un depart aleatoirement
    */
    public Sommet[] algoAleatoireD(int depart){
        Sommet[] tabSomFinal = sommetGraphe.toArray(new Sommet[ordre+1]);
        Sommet[] copySommets = sommetGraphe.toArray(new Sommet[0]);
        int nbAlea;
        Random rd = new Random();
        for (int i = 0; i < copySommets.length ; i++){
            nbAlea = rd.nextInt(copySommets.length-i);
            tabSomFinal[i] = copySommets[i+nbAlea];
            echangeSommet(i,i+nbAlea,copySommets);
        }
        echangeSommet(0, depart, tabSomFinal);
        tabSomFinal[ordre] = tabSomFinal[0];
        return tabSomFinal;
    }
    

    /**
    * @author Elise Four
    * @return Sommet[]
    * creer le circuit selon l'algo par insertion
    */
    public Sommet[] algoInsertion() {
        Random rd = new Random();
        int depart = rd.nextInt(getSommetsSelect().size());

        ArrayList<Sommet> pioche = new ArrayList<>(getSommetsSelect());
        Sommet temp = pioche.get(0);
        pioche.set(0, pioche.get(depart));
        pioche.set(depart, temp);

        ArrayList<Sommet> tri = new ArrayList<>();
        tri.add(pioche.get(0));
        pioche.remove(0);

        for (Sommet s : pioche) {
            tri.add(s); 
            ArrayList<Sommet> meilleur = new ArrayList<>(tri);
            for (int i = 1; i < tri.size(); i++) {
                ArrayList<Sommet> lTemp = new ArrayList<>(tri);
                lTemp.remove(s);
                lTemp.add(i, s);
                if (poidsCircuitA(lTemp) < poidsCircuitA(meilleur)) {
                    meilleur = lTemp;
                }
            }
            tri = meilleur;
        }

        tri.add(tri.get(0)); 
        Sommet[] listeTrie = tri.toArray(new Sommet[tri.size()]);
        return listeTrie;
    }
    
    /**
    * @param depart : int
    * @author Elise Four
    * @return Sommet[]
    * creer le circuit d'apres un depart selon l'algo par insertion
    */
    public Sommet[] algoInsertionD(int depart) {

        ArrayList<Sommet> pioche = new ArrayList<>(sommetGraphe);
        Sommet temp = pioche.get(0);
        pioche.set(0, pioche.get(depart));
        pioche.set(depart, temp);

        ArrayList<Sommet> tri = new ArrayList<>();
        tri.add(pioche.get(0));
        pioche.remove(0);

        for (Sommet s : pioche) {
            tri.add(s); 
            ArrayList<Sommet> meilleur = new ArrayList<>(tri);
            for (int i = 1; i < tri.size(); i++) {
                ArrayList<Sommet> lTemp = new ArrayList<>(tri);
                lTemp.remove(s);
                lTemp.add(i, s);
                if (poidsCircuitA(lTemp) < poidsCircuitA(meilleur)) {
                    meilleur = lTemp;
                }
            }
            tri = meilleur;
        }

        tri.add(tri.get(0)); 
        Sommet[] listeTrie = tri.toArray(new Sommet[tri.size()]);
        return listeTrie;
    }
}

