/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vue;

import geometrie.Graphe;
import geometrie.Sommet;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.SwingWorker;
import javax.swing.Timer;

/**
 *
 * @author claud
 */
public class CalculItineraireFrame extends JDialog{

    public CalculItineraireFrame(FenetrePrincipale fen,Graphe g) {
        super(fen,"",true);
        
        this.setUndecorated(true);
        this.setLocationRelativeTo(null);
        JLabel message = new JLabel("chargement...");
        message.setFont(new Font("Arial",Font.BOLD,20));
        message.setPreferredSize(new Dimension(200,100));
        message.setBackground(new Color(34,122,93));
        message.setForeground(Color.WHITE);
        message.setOpaque(true);
        this.getContentPane().add(message);
        Timer animation= new Timer(100, new ActionListener() {
            @Override
            /**
             * éxécute une animation en changeant l'état du texte du JLabel en attribut toutes les 100 ms
             */
            public void actionPerformed(ActionEvent e) {
                if (message.getText().equals("chargement...")){
                    message.setText("chargement·..");
                }
                else if (message.getText().equals("chargement·..")){
                    message.setText("chargement.·.");
                }
                else if(message.getText().equals("chargement.·.")){
                    message.setText("chargement..·");
                }
                else{
                    message.setText("chargement...");
                }
            }
        });
        animation.start();
        this.pack();
        //fait en sorte d'éxécuter les algorithmes en même temps que faire tourner la page
        new SwingWorker<Void, Void>() {
            @Override
            /**
             * fait le calcul des algorithmes en fonctions de l'option sélectionnéee
             */
            protected Void doInBackground() throws Exception {
                Sommet[] circuit;
                if (fen.getMeilleurButton().isSelected()){
                    circuit = g.meilleurCircuit();
                }
                else if (fen.getGloutonButton().isSelected()){
                    circuit = g.algoGlouton();
                }
                else if(fen.getInsertButton().isSelected()){
                    circuit = g.algoInsertion();
                }
                else if (fen.getLinKernighanButton().isSelected()){
                    circuit = g.LinKernighan();
                }
                else{
                    circuit = g.algoAleatoire();
                }
                if (g.getEuclidien()){
                    fen.getCarte().setCircuit(circuit);
                }
                else{
                    fen.getMap().setCircuit(circuit);
                }
                return null;
            }

            @Override
            /**
             * arrête l'animation de la page et la ferme
             */
            protected void done() {
                animation.stop();
                dispose();
            }
        }.execute();
        this.setVisible(true);
        
        
    }
    
}
