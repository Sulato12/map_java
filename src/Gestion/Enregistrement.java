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


public class Enregistrement {

    /**
     * @param g : Graphe
     * @param chemin : File
     * @author Aurelien Claudin
     * @throws IOException
     * ecrit un fichier qui contient les differentes etapes du parcours
    */
    public static void enregistrer(Graphe g,File chemin) throws IOException{
        try{
            FileWriter fw = new FileWriter(chemin);
            try (BufferedWriter bw = new BufferedWriter(fw)){
                bw.write("NAME : "+g.getName()+"\n");
                bw.write("COMMENT : "+g.getComment()+"\n");
                bw.write("DIMENSION : "+g.getOrdre()+"\n");
                bw.write("EDGE_WEIGHT_TYPE : EUC_2D\n");
                bw.write("NODE_COORD_SECTION\n");
                for (Sommet s : g.getSommetGraphe()){
                    bw.write(s.getId()+" "+s.getCoord().coordx+" "+s.getCoord().coordy+"\n");
                }
                bw.write("EOF");
            }
        } catch(IOException e){
            throw new IOException("emplacement non trouvé");
        }
        
    }
}
