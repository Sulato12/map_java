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
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 *
 * @author p2401296
 */
public class SommetInformation extends JDialog{
    private Sommet s;
    private Graphe g;
    private Carte carte;
    private JList maListe;
    private MapMonde mm;
    
    private JButton supprimerPoint;
    private JLabel noteLabel,nomLabel,coordxL,coordyL,idLabel;
    private JTextField noteField,nomField;
    public SommetInformation(Sommet s, Graphe g, VueSommet vs,FenetrePrincipale f, Carte c, JList maListe, MapMonde mm){
        super(f,"informations",true);
        this.s = s;
        this.g = g;
        this.maListe = maListe;
        this.mm = mm;
        this.carte = c; 
        if (g.getEuclidien()) {
            if (vs != null) {
                this.setLocationRelativeTo(vs);
            } 
            else {
                this.setLocationRelativeTo(null);
            }   
        } 
        else {
            this.setLocationRelativeTo(null);
        }
        
        this.setIconImage(new ImageIcon("src/icones/logoEquipe4.png").getImage());
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(vs);
        this.initComposants();
        this.initListeners();
        this.pack();
        this.setVisible(true);
    }
    
    /**
     * initialise tous les composants de la page
     */
    public void initComposants(){
        JPanel pano = new JPanel();
        pano.setLayout(new GridBagLayout());
        pano.setBackground(new Color(36,122,93));
        GridBagConstraints gc = new GridBagConstraints();
        
        supprimerPoint = new JButton("supprimer la destination");
        supprimerPoint.setBackground(new Color(167,29,49));
        supprimerPoint.setForeground(Color.WHITE);
        
        noteLabel = new JLabel("description :");
        noteLabel.setForeground(Color.WHITE);
        
        nomField = new JTextField(20);
        nomField.setText(s.getNom());
        
        noteField = new JTextField();
        noteField.setPreferredSize(new Dimension(40,70));
        noteField.setText(s.getDescription());
        
        JScrollPane scroll = new JScrollPane(noteField);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setPreferredSize(new Dimension(40,70));
        //il faut régler des trucs plus tard
        
        nomLabel = new JLabel("nom : ");
        nomLabel.setForeground(Color.WHITE);
        
        idLabel = new JLabel("id : "+(s.getId()+1));
        idLabel.setForeground(Color.WHITE);
        
        coordxL = new JLabel(String.valueOf(s.getCoord().coordx));
        coordyL = new JLabel(String.valueOf(s.getCoord().coordy));
        
        gc.gridx = 0;
        gc.gridy = 0;
        gc.insets = new Insets(5,5,5,5);
        gc.anchor = GridBagConstraints.LINE_START;
        pano.add(idLabel,gc);
        
        gc.gridy++;
        gc.gridwidth = 1;
        gc.fill = GridBagConstraints.HORIZONTAL;
        pano.add(nomLabel,gc);
        
        gc.gridx++;
        gc.anchor = GridBagConstraints.LINE_END;
        pano.add(nomField,gc);
        
        gc.gridy++;
        gc.gridx = 0;
        gc.anchor = GridBagConstraints.LINE_START;
        pano.add(noteLabel,gc);
        
        gc.gridy++;
        gc.gridwidth = 2;
        pano.add(scroll,gc);
        
        gc.gridy++;
        gc.anchor = GridBagConstraints.CENTER;
        gc.fill = GridBagConstraints.BOTH;
        pano.add(supprimerPoint,gc);
        
        this.setContentPane(pano);
    }
    
    /**
     * initialise tous les listeners de la page
     */
    public void initListeners(){
        nomField.getDocument().addDocumentListener(new DocumentListener(){
            @Override
            /**
             * quand du texte est inséré, le nom du sommet est mis à jour
             */
            public void insertUpdate(DocumentEvent e) {
                s.setNom(nomField.getText());
                SommetInformation.this.maListe.revalidate();
                SommetInformation.this.maListe.repaint();
            }

            @Override
            /**
             * quand du texte est supprimé, met à jour le nom du sommet sans permettre d'avoir un nom vide
             */
            public void removeUpdate(DocumentEvent e) {
                if (!nomField.getText().isEmpty()){
                    s.setNom(nomField.getText());
                    SommetInformation.this.maListe.revalidate();
                    SommetInformation.this.maListe.repaint();
                }
                else{
                    s.setNom(String.valueOf((s.getId()+1)));
                    SommetInformation.this.maListe.revalidate();
                    SommetInformation.this.maListe.repaint();
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                
            }
            
        });
        noteField.getDocument().addDocumentListener(new DocumentListener(){
            @Override
            /**
             * quand du texte est inséré, la descripttion du sommet est mis à jour
             */
            public void insertUpdate(DocumentEvent e) {
                s.setDescription(noteField.getText());
            }

            @Override
            /**
             * quand du texte est supprimé, la descripttion du sommet est mis à jour
             */
            public void removeUpdate(DocumentEvent e) {
                s.setDescription(noteField.getText());
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                
            }
        
        });
        supprimerPoint.addActionListener(new ActionListener() {
            @Override
            /**
             * quand on clique sur supprimé, le sommet est supprimé du Graphe et son ids est mis dans les ids supprimés pour être réutiliser après, tous les modeles et visuels sont mis à jour
             */
            public void actionPerformed(ActionEvent e) {
                //int sortie = JOptionPane.showConfirmDialog(carte.getFenetre(), "Êtes-vous sûrs de vouloir supprimer ce point ?","suppression d'un point",JOptionPane.YES_NO_OPTION);
                //if (sortie == 0){
                    g.supprimerSommet(s);

                if (g.getEuclidien()) {
                    if (carte != null && carte.getFenetre() != null) {
                        carte.revalidate();
                        carte.repaint();
                        carte.getFenetre().getModelList().filtrerGraphe();
                        carte.getFenetre().getListe().revalidate();
                        carte.getFenetre().getListe().repaint();
                        carte.getFenetre().getModelTable().changerDonnee();
                        carte.getFenetre().revalidate();
                        carte.getFenetre().repaint();
                        if (carte.getCircuit() != null){
                            carte.getFenetre().getItineraireC().doClick();
                        }
                    }
                } 
                else {
                    if (mm != null && mm.getF() != null) {
                        mm.getF().getModelList().filtrerGraphe();
                        mm.getF().getListe().revalidate();
                        mm.getF().getListe().repaint();
                        mm.getF().getModelTable().changerDonnee();
                        mm.mettreAJourCarte();
                        mm.getF().revalidate();
                        mm.getF().repaint();
                        if (mm.getCircuit() != null){
                            mm.getF().getItineraireC().doClick();
                        }
                    }
                }
                dispose(); // On ferme la fenêtre dans tous les cas
                
            }
        });
    }
}
