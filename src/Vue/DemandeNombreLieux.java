/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vue;

import geometrie.Graphe;
import geometrie.Sommet;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import modele.ListGrapheModel;

/**
 *
 * @author p2401296
 */
public class DemandeNombreLieux extends JDialog{
    private Graphe g;
    private FenetrePrincipale f;
    private boolean euc;
    JTextField coordMaxX,coordMinX,coordMaxY,coordMinY,nombreLieux;
    JLabel nombreLieuxLabel,coordMaxLabel,coordMinLabel,xLabel,yLabel;
    JButton valider;
    public DemandeNombreLieux(Graphe g,FenetrePrincipale fen, boolean euc){
        super(fen,"demande de nouveaux lieux",true);
        this.g = g;
        this.f = fen;
        this.euc = euc;
        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        initComposants();
        initListeners();
        //this.setPreferredSize(new Dimension(400,400));
        this.setLocationRelativeTo(null);
        this.pack();
        this.setVisible(true);
    }
    public void initComposants(){
        JPanel pano = new JPanel();
        pano.setLayout(new GridBagLayout());
        pano.setBackground(new Color(36,122,93));
        GridBagConstraints gc = new GridBagConstraints();
        
        nombreLieuxLabel = new JLabel("saisir le nombre de lieux à générer :");
        nombreLieuxLabel.setForeground(Color.WHITE);
        coordMaxLabel = new JLabel("|coordonnée maximum ");
        coordMaxLabel.setForeground(Color.WHITE);
        coordMinLabel = new JLabel("coordonnée minimum |");
        coordMinLabel.setForeground(Color.WHITE);
        xLabel = new JLabel("(abscisses) x :");
        xLabel.setForeground(Color.WHITE);
        yLabel = new JLabel("(ordonnées) y :");
        yLabel.setForeground(Color.WHITE);
        
        nombreLieux = new JTextField();
        coordMaxX = new JTextField();
        coordMaxY = new JTextField();
        coordMinX = new JTextField();
        coordMinY = new JTextField();
        
        valider = new JButton("Valider");
        valider.setBackground(new Color(185,198,174));
        
        gc.gridx = 0;
        gc.gridy = 0;
        gc.gridwidth = 4;
        gc.anchor = GridBagConstraints.CENTER;
        pano.add(nombreLieuxLabel,gc);
        
        gc.gridy++;
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(2,15,2,15);
        pano.add(nombreLieux,gc);
        
        gc.gridy++;
        gc.gridwidth = 1;
        gc.gridx++;
        gc.insets = new Insets(0,0,0,0);
        pano.add(coordMinLabel,gc);
        
        gc.gridx++;
        gc.gridwidth = 1;
        pano.add(coordMaxLabel,gc);
        
        gc.gridx = 0;
        gc.gridy++;
        pano.add(xLabel,gc);
        
        gc.gridx++;
        gc.insets = new Insets(0,5,0,5);
        pano.add(coordMinX,gc);
        
        gc.gridx++;
        pano.add(coordMaxX,gc);
        
        gc.gridy++;
        gc.gridx = 0;
        gc.insets = new Insets(0,0,0,0);
        pano.add(yLabel,gc);
        
        gc.gridx++;
        gc.insets = new Insets(0,5,0,5);
        pano.add(coordMinY,gc);
        
        gc.gridx++;
        pano.add(coordMaxY,gc);
        
        gc.gridy ++;
        gc.gridx = 0;
        gc.gridwidth = 3;
        gc.insets = new Insets(2,15,2,15);
        gc.fill = GridBagConstraints.BOTH;
        pano.add(valider,gc);
        
        this.setContentPane(pano);
    }   
    public void initListeners(){
        valider.addActionListener(new ActionListener() {
            @Override
            /**
             * génère en fonction de ce qui est entré dans les champs, différentes coordonnées de point et les met dans le Graphe associé tout en gérant les Exception liés au format des entrés
             */
            public void actionPerformed(ActionEvent e) {
                int nLieux;
                double minX,minY,maxX,maxY;
                try{
                    nLieux = Integer.parseInt(DemandeNombreLieux.this.nombreLieux.getText());
                    minX = Double.parseDouble(DemandeNombreLieux.this.coordMinX.getText());
                    minY = Double.parseDouble(DemandeNombreLieux.this.coordMinY.getText());
                    maxX = Double.parseDouble(DemandeNombreLieux.this.coordMaxX.getText());
                    maxY = Double.parseDouble(DemandeNombreLieux.this.coordMaxY.getText());
                    
                    Sommet.reinitialiserId();
                    g.reinitialiserSommets();
                    Random rd = new Random();
                    for (int i = 0; i < nLieux;i++){
                        double x,y;
                        x = minX + rd.nextDouble()*(maxX-minX);
                        y = minY + rd.nextDouble()*(maxY-minY);
                        Sommet s = g.addSommet(x, y, "");
                        g.recalculer(s);
                        f.getModelList().prendreEnCompteModif();
                    }
                    g.setName("");
                    g.setComment("");
                    g.setEuclidien(euc);
                    f.getModelTable().changerDonnee();
                    f.getListe().revalidate();
                    f.getListe().repaint();
                    if (euc){
                        f.setCarte(new Carte(g,f));
                        f.setMap(null);
                        f.getCarte().calculerBornes();
                        f.getCarte().revalidate();
                        f.getCarte().repaint();
                    }
                    else{
                        f.setMap(new MapMonde(g,f));
                        f.setCarte(null);
                        f.getMap().revalidate();
                        f.getMap().repaint();
                    }
                    f.initComposants();
                    f.initListeners();
                    f.revalidate();
                    f.repaint();
                }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(DemandeNombreLieux.this,"un ou plusieurs des champs ne sont pas correctement remplis","erreur de champ",JOptionPane.ERROR_MESSAGE);
                }
                dispose();
            }
        });
    }
}
