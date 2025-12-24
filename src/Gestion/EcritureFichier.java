/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestion;

import geometrie.Graphe;
import geometrie.Sommet;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;



public class EcritureFichier {
    private double pAlea, pGlou, pInser, pLink,meilleur;
    private int depart;
    String fichier;
    
    /**
    * 
    * @throws IOException
    * @author Elise Four
    * creer les fichiers demandé pour les 10 fichiers d'evaluation
    */
    public EcritureFichier() throws IOException{
        Graphe g;
        Random rd;
        
        for(int i=1;i<11;i++){
            Sommet.reinitialiserId();
            if (true){
               fichier= "eval"+i+".txt";
                g = new Graphe(fichier);
                rd = new Random();
                pAlea=g.poidsCircuit(g.algoAleatoireD(depart));
                pGlou=g.poidsCircuit(g.algorithmeGloutonD(depart));
                pInser=g.poidsCircuit(g.algoInsertionD(depart));
                pLink=g.poidsCircuit(g.LinKernighanD(depart));
                meilleur=meilGI(pGlou, pInser);
                ecritureLigne(fichier,pGlou,pInser,g.poidsCircuit(g.meilleurCircuit()));
                creationVoyage("voyage"+i+".txt",meilleurC(g, depart) ); 
            }
            
        }
        
    }
    
    /**
     * @param nom
     * @param g : Graphe
     * @param d : int
     * @author Elise Four
     * renvoie le resultat du meilleur algorithme
    */
    public Sommet[] meilleurC(Graphe g,int d){
        Sommet[] sM;
        double m1,m2;
        String nom1,nom2;
        if(pAlea<pGlou){
            m1=pAlea;
            nom1="A";
        }
        else{
            m1=pGlou;
            nom1="G";
        }
            
        if(pInser<pLink){
            m2=pInser;
            nom2="I";
        }
        else{
            m2=pLink;
            nom2="L";
        }
        if(m1<m2){
            if(nom1.equals("A"))
                sM=g.algoAleatoire();
            else
                sM=g.algoGlouton();
        }
        else{
            if(nom2.equals("I"))
                sM=g.algoInsertion();
            else
                sM=g.LinKernighan();
            
        }
        return sM;
    }
    /**
    * @param g : double
    * @param i : double
    * @author Elise Four
    * renvoie le plus petit poid entre celui de l'algo glouton et celui de l'algo par insertion
    */
    public double meilGI(double g,double i){
        double m=g; 
        if(i<m)
                m=i;
        return m;   
    }
    
    public void creationVoyage(String nom, Sommet[] g) throws IOException{
        File file = new File(nom);
        FileWriter f = new FileWriter(file);
        try (BufferedWriter bufWriter = new BufferedWriter(f)) {
            for(int i=0;i<g.length;i++){
                String s = Integer.toString(g[i].getId()+1);
                bufWriter.write(s+"\n");
                //bufWriter.newLine();
            }
        }
    }
    /**
    * @param nomFichier : String
    * @param lG : double
    * @param lI : double
    * @param meilleur1 : double
    * @throws IOException
    * @author Elise Four
    * ecrie une ligne dans le fichier "resultatsX-Y.txt" pour un des fichiers d'evaluation
    */
    public void ecritureLigne(String nomFichier, double lG, double lI, double meilleur1) throws IOException{
        File file = new File("resultatsX_Y.csv");
        
        if (file.createNewFile()) {
            System.out.println("File created: " + file.getName());
        } else {
            System.out.println("File already exists.");
        }
        String ligne=nomFichier+";"+lG+";"+lI+";"+meilleur1;

        try (FileWriter fileWriter = new FileWriter("resultatsX_Y.csv", true); 
            BufferedWriter bufWriter = new BufferedWriter(fileWriter)) {
            bufWriter.write(ligne);
            bufWriter.newLine();
        }
    }
}

