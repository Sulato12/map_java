/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vue;

import Gestion.Enregistrement;
import Gestion.Lecture;
import geometrie.Graphe;
import geometrie.Sommet;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.HeadlessException;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultListSelectionModel;
import java.awt.event.ComponentListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.ListSelectionModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import modele.ListGrapheModel;
import modele.TableGrapheModel;

/**
 *
 * @author claud
 */
public class FenetrePrincipale extends JFrame{
    private Carte affichagePoints;
    private Graphe graphe;
    private JButton distancesButton;
    private JMenuBar barreDuHaut;
    private JMenu fichier,nouveau;
    private JList listeSom;
    private MapMonde mapGeo;
    private JLabel nomLabel,commentLabel,rechercheLabel,lieuxLabel;
    private JTextField nomGraphe,commentGraphe,rechercheField;
    private JMenuItem ouvrir,enregistrer,nouvEns,nouvCarte,nouvEuc,nouvEnsC;
    private TableGrapheModel modeleGraphe;
    private ListGrapheModel listModel;
    private JButton itineraireC;
    private ButtonGroup algosB;
    private JToggleButton meilleurB,aleaB,insertB,linKerB,gloutonB;
    
    public FenetrePrincipale(){
        super("SAE toucan");
        graphe = new Graphe();
        modeleGraphe = new TableGrapheModel(graphe);
        this.setIconImage(new ImageIcon("src/icones/logoEquipe4.png").getImage());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        initMenuBar();
        initComposants();
        initListeners();
        this.setPreferredSize(new Dimension(1000,1000));
        this.pack();
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setResizable(false);
        this.setVisible(true);
    }
    /**
     * initialisation de la barre de menu avec un menu fichier contenant des item ouvrir et enregistrer et un menu nouveau avec des items pour les différents choix
     */
    public void initMenuBar(){
        barreDuHaut = new JMenuBar();
        barreDuHaut.setBackground(new Color(36 , 122 , 93));
        
        fichier = new JMenu("Fichier");
        fichier.setForeground(Color.WHITE);
        nouveau = new JMenu("Nouveau");
        
        barreDuHaut.add(fichier);
        
        ouvrir = new JMenuItem("Ouvrir");
        enregistrer = new JMenuItem("Enregistrer en fichier texte");
        nouvEns = new JMenuItem("Nouvel ensemble de point aléatoires");
        nouvEnsC = new JMenuItem("Nouvelle carte avec coordonnées aléatoire");
        nouvCarte = new JMenuItem("Nouvelle carte vide");
        nouvEuc = new JMenuItem("Nouveau plan vide");
        
        nouveau.add(nouvEns);
        nouveau.add(nouvEnsC);
        nouveau.add(nouvEuc);
        nouveau.add(nouvCarte);
        
        fichier.add(ouvrir);
        fichier.add(enregistrer);
        fichier.add(nouveau);
        
        this.setJMenuBar(barreDuHaut);
    }
    public JList getListe(){
        return listeSom;
    }
    
    /**
     * initialisation de tous les composants en les placant comme indiqué ci-dessous
     * à gauche, l'affichage du graphe avec une carte euclidienne ou géographique ainsi que toutes ses informations, les différents algorithmes utilisables et le tableau des distances
     * à droite, la liste de tous les sommets avec la possibilité de les sélectionné/désélectionné, avec un champ pour la recherche dans la liste et un bouton de calcul d'itinéraire
     */
    public void initComposants(){
        
        JPanel pano = new JPanel();
        pano.setLayout(new GridBagLayout());
        pano.setPreferredSize(new Dimension(500,500));
        pano.removeAll();
        
        JPanel fondVert = new JPanel();
        fondVert.setLayout(new GridBagLayout());
        fondVert.setBackground(new Color(36 ,122 ,93));
        
        JPanel affichageGraphe = new JPanel();
        affichageGraphe.setLayout(new GridBagLayout());
        
        GridBagConstraints gc = new GridBagConstraints();
        if (graphe.getEuclidien()){
            affichagePoints = new Carte(this.graphe,this);
        }
        else{
            mapGeo = new MapMonde(graphe,this);
            mapGeo.setPreferredSize(new Dimension(800,800));
        }
        
        algosB = new ButtonGroup();
        meilleurB = new JToggleButton("itinéraire recommandé");
        meilleurB.setBackground(new Color(36 , 122, 93));
        meilleurB.setForeground(Color.WHITE);
        meilleurB.setSelected(true);
        insertB = new JToggleButton("Algorithme par insertion");
        insertB.setBackground(new Color(36 , 122, 93));
        insertB.setForeground(Color.WHITE);
        gloutonB = new JToggleButton("Algorithme glouton");
        gloutonB.setBackground(new Color(36 , 122, 93));
        gloutonB.setForeground(Color.WHITE);
        linKerB = new JToggleButton("Algorithme de Lin Kernighan");
        linKerB.setBackground(new Color(36 , 122, 93));
        linKerB.setForeground(Color.WHITE);
        aleaB = new JToggleButton("Chemin aléatoire");
        aleaB.setBackground(new Color(36 , 122, 93));
        aleaB.setForeground(Color.WHITE);
        algosB.add(meilleurB);
        algosB.add(insertB);
        algosB.add(gloutonB);
        algosB.add(linKerB);
        algosB.add(aleaB);
        
        distancesButton = new JButton("tableau de distances de tous les points");
        distancesButton.setBackground(new Color(185 , 198, 174));
        
        nomGraphe = new JTextField(50);
        nomGraphe.setText(graphe.getName());
        
        nomLabel = new JLabel("nom du graphe : ");
        
        commentGraphe = new JTextField(50);
        commentGraphe.setText(graphe.getComment());
        
        commentLabel = new JLabel("commentaires : ");
        
        rechercheLabel = new JLabel("recherche :");
        rechercheLabel.setFont(new Font("Arial",Font.BOLD,20));
        rechercheLabel.setForeground(Color.WHITE);
        lieuxLabel = new JLabel("lieux à visiter : ");
        lieuxLabel.setFont(new Font("Arial",Font.BOLD,20));
        lieuxLabel.setForeground(Color.WHITE);
        rechercheField = new JTextField();
        rechercheField.setPreferredSize(new Dimension(200,20));
        
        listModel = new ListGrapheModel(graphe);
        listeSom = new JList(listModel);
        ListSelectionModel selectListModel = listeSom.getSelectionModel();
        listeSom.setCellRenderer(new ListCheckBox(graphe,listModel.getSomFiltre()));
        listeSom.setVisibleRowCount(10);
        
        JScrollPane scrollList = new JScrollPane(listeSom);
        scrollList.setPreferredSize(new Dimension(200,800));
        
        itineraireC = new JButton("calculer l'itinéraire");
        itineraireC.setBackground(new Color(167,29,49));
        itineraireC.setForeground(Color.WHITE);
        
        
        gc.gridx = 0;
        gc.gridy = 0;
        affichageGraphe.add(nomLabel,gc);
        
        gc.gridx ++;
        gc.gridy = 0;
        gc.gridwidth = 4;
        gc.anchor = GridBagConstraints.CENTER;
        affichageGraphe.add(nomGraphe,gc);
        
        gc.gridy++;
        affichageGraphe.add(commentGraphe,gc);
        
        gc.gridx = 0;
        gc.gridwidth = 1;
        affichageGraphe.add(commentLabel,gc);
        
        gc.gridy++;
        gc.fill = GridBagConstraints.BOTH;
        gc.gridheight = 3;
        gc.gridwidth = 5;
        gc.anchor = GridBagConstraints.LINE_START;
        if (graphe.getEuclidien()) {
             affichageGraphe.add(affichagePoints, gc);
        } 
        else {
            
            this.affichagePoints = null ;
            mapGeo.initMap();
            mapGeo.resetWaypoints();
            mapGeo.setCircuit(graphe.LinKernighan());
            mapGeo.afficherCircuit();    
            mapGeo.adapterZoomEtPosition();
            affichageGraphe.add(mapGeo,gc);
        }
        
        gc.gridy = 6;
        gc.gridx = 0;
        gc.gridwidth = 1;
        gc.gridheight = 1;
        gc.insets = new Insets(10,0,0,0);
        gc.anchor = GridBagConstraints.CENTER;
        gc.fill = GridBagConstraints.BOTH;
        affichageGraphe.add(meilleurB,gc);
        
        gc.gridx++;
        gc.gridy = 6;
        affichageGraphe.add(gloutonB,gc);
        
        gc.gridx++;
        gc.gridy = 6;
        affichageGraphe.add(insertB,gc);
        
        gc.gridx++;
        gc.gridy = 6;
        affichageGraphe.add(linKerB,gc);
        
        gc.gridx++;
        gc.gridy = 6;
        affichageGraphe.add(aleaB,gc);
        
        gc.gridx = 0;
        gc.gridy++;
        gc.gridheight = 1;
        gc.gridwidth = 5;
        //gc.insets = new Insets(0,50,10,0);
        gc.anchor = GridBagConstraints.CENTER;
        gc.fill = GridBagConstraints.NONE;
        affichageGraphe.add(distancesButton,gc);
        
        
        gc.gridx = 0;
        gc.gridy = 0;
        gc.gridheight = 7;
        gc.gridwidth = 5;
        gc.weightx = 1.0;
        gc.weighty = 1.0;
        pano.add(affichageGraphe,gc);
        
        
        gc.gridwidth = 1;
        gc.gridheight = 1;
        gc.insets = new Insets(0,30,10,0);
        fondVert.add(rechercheLabel,gc);
        
        gc.gridx++;
        gc.anchor = GridBagConstraints.LINE_START;
        gc.insets = new Insets(0,-20,0,0);
        fondVert.add(rechercheField,gc);
        
        gc.gridy++;
        gc.gridx--;
        gc.gridwidth = 2;
        gc.anchor = GridBagConstraints.CENTER;
        gc.insets = new Insets(10,50,20,0);
        fondVert.add(lieuxLabel,gc);
        
        gc.gridy++;
        gc.fill = GridBagConstraints.VERTICAL;
        gc.gridheight = 3;
        fondVert.add(scrollList,gc);
        
        gc.gridx = 6;
        gc.gridy = 0;
        gc.gridheight = 6;
        gc.gridwidth = 2;
        gc.weightx = 1.0;
        gc.weighty = 1.0;
        gc.insets = new Insets(0,0,0,0);
        gc.fill = GridBagConstraints.BOTH;
        pano.add(fondVert,gc);
        
        this.setContentPane(pano);
    }
    
    /**
     * renvoie le modele utilisé pour le tableau des distances
     * @return TableGrapheModel
     */
    public TableGrapheModel getModelTable(){
        return this.modeleGraphe;
    }
    
    /**
     * renvoie le modele utilisé pour afficher la liste contenant tous les lieux
     * @return ListGrapheModel
     */
    public ListGrapheModel getModelList(){
        return this.listModel;
    }
    
    /**
     * initialise la valeur de affichagePoints avec la Carte en paramètre
     * @param c : Carte
     */
    public void setCarte(Carte c){
        affichagePoints = c;
    }
    
    /**
     * change la valeur de mapgeo avec la MapMonde passée en paramètre
     * @param m : MapMonde
     */
    public void setMap(MapMonde m){
        this.mapGeo = m;
    }
    
    /**
     * renvoie la MapMonde en attribut
     * @return MapMonde
     */
    public MapMonde getMap(){
        return mapGeo;
    }
    
    /**
     * renvoie l'attribut insertB qui est un JToggleButton correspondant à l'algo par insertion
     * @return jToggleButton
     */
    public JToggleButton getInsertButton(){
        return insertB;
    }
    
    /**
     * renvoie le bouton pour l'algo glouton
     * @return JToggleButton
     */
    public JToggleButton getGloutonButton(){
        return gloutonB;
    }
    
    /**
     * renvoie le bouton pour l'algorithme de Lin Kernighan
     * @return JToggleButton
     */
    public JToggleButton getLinKernighanButton(){
        return linKerB;
    }
    
    /**
     * renvoie le bouton correspondant au meilleur circuit possible avec nos algorithmes
     * @return JToggleButton
     */
    public JToggleButton getMeilleurButton(){
        return meilleurB;
    }
    
    /**
     * renvoie le bouton pour l'algo aléatoire
     * @return JtoggleButton
     */
    public JToggleButton getAleaButton(){
        return aleaB;
    }
    
    /**
     * renvoie l'attribut de type Carte
     * @return Carte
     */
    public Carte getCarte(){
        return this.affichagePoints;
    }
    
    /**
     * renvoie le bouton qui calcule l'itinéraire
     * @return JButton
     */
    public JButton getItineraireC(){
        return this.itineraireC;
    }
    
    /**
     * initialise tous les listeners de la page
     */
    public void initListeners(){
        for (ActionListener listenerA : itineraireC.getActionListeners()){
            itineraireC.removeActionListener(listenerA);
        }
        for (ActionListener listenerA : ouvrir.getActionListeners()){
            ouvrir.removeActionListener(listenerA);
        }
        for (ActionListener listenerA : nouvEns.getActionListeners()){
            nouvEns.removeActionListener(listenerA);
        }
        for (ActionListener listenerA : nouvEnsC.getActionListeners()){
            nouvEnsC.removeActionListener(listenerA);
        }
        for (ActionListener listenerA : enregistrer.getActionListeners()){
            enregistrer.removeActionListener(listenerA);
        }
        for (ActionListener listenerA : distancesButton.getActionListeners()){
            distancesButton.removeActionListener(listenerA);
        }
        for (MouseListener listenerM : listeSom.getMouseListeners()){
            listeSom.removeMouseListener(listenerM);
        }
        for (ComponentListener listenerC : this.getComponentListeners()){
            this.removeComponentListener(listenerC);
        }
        for (ActionListener listenerA : nouvEuc.getActionListeners()){
            nouvEuc.removeActionListener(listenerA);
        }
        for (ActionListener listenerA : meilleurB.getActionListeners()){
            meilleurB.removeActionListener(listenerA);
        }
        for (ActionListener listenerA : aleaB.getActionListeners()){
            aleaB.removeActionListener(listenerA);
        }
        for (ActionListener listenerA : gloutonB.getActionListeners()){
            gloutonB.removeActionListener(listenerA);
        }
        for (ActionListener listenerA : insertB.getActionListeners()){
            insertB.removeActionListener(listenerA);
        }
        for (ActionListener listenerA : linKerB.getActionListeners()){
            linKerB.removeActionListener(listenerA);
        }
        
        ActionListener actionDoClick = new ActionListener() {
            @Override
            /**
             * fait un clique sur le bouton de calcul d'itinéraire
             */
            public void actionPerformed(ActionEvent e) {
                itineraireC.doClick();
            }
        };
        meilleurB.addActionListener(actionDoClick);
        gloutonB.addActionListener(actionDoClick);
        insertB.addActionListener(actionDoClick);
        linKerB.addActionListener(actionDoClick);
        aleaB.addActionListener(actionDoClick);
        nouvEuc.addActionListener(new ActionListener() {
            @Override
            /**
             * fait un nouveau plan de avec une Carte vide
             */
            public void actionPerformed(ActionEvent e) {
                Sommet.reinitialiserId();
                graphe = new Graphe();
                affichagePoints = new Carte(graphe,FenetrePrincipale.this);
                mapGeo = null;
                modeleGraphe.changerDonnee();
                listeSom.revalidate();
                listeSom.repaint();
                affichagePoints.revalidate();
                affichagePoints.repaint();
                FenetrePrincipale.this.initComposants();
                FenetrePrincipale.this.revalidate();
                FenetrePrincipale.this.repaint();
                FenetrePrincipale.this.initListeners();
            }
        });
        nouvCarte.addActionListener(new ActionListener() {
            @Override
            /**
             * fait un nouveau plan géographique avec une MapMonde vide
             */
            public void actionPerformed(ActionEvent e) {
                Sommet.reinitialiserId();
                graphe = new Graphe();
                graphe.setEuclidien(false);
                mapGeo = new MapMonde(graphe,FenetrePrincipale.this);
                mapGeo.adapterZoomEtPosition();
                affichagePoints = null;
                modeleGraphe = new TableGrapheModel(graphe);
                modeleGraphe.changerDonnee();
                listeSom.revalidate();
                listeSom.repaint();
                mapGeo.revalidate();
                mapGeo.repaint();
                FenetrePrincipale.this.initComposants();
                FenetrePrincipale.this.revalidate();
                FenetrePrincipale.this.repaint();
                FenetrePrincipale.this.initListeners();
            }
        });
        this.addComponentListener(new ComponentAdapter() {
            @Override
            /**
             * sert à remettre la page à sa localisation initiale à chaque fois qu'elle bouge
             */
            public void componentMoved(ComponentEvent e) {
                FenetrePrincipale.this.setLocationRelativeTo(null);
            }
        });
        itineraireC.addActionListener(new ActionListener() {
            @Override
            /**
             * calcul l'itinéraire avec une page de type CalculItineraireFrame
             */
            public void actionPerformed(ActionEvent e) {
                CalculItineraireFrame chargement = new CalculItineraireFrame(FenetrePrincipale.this,graphe);
                //affichagePoints.setCircuit(FenetrePrincipale.this.graphe.LinKernighan());
                if (graphe.getEuclidien()){
                    affichagePoints.revalidate();
                    affichagePoints.repaint();
                }
                
                FenetrePrincipale.this.revalidate();
                FenetrePrincipale.this.repaint();
            }
        });
        ouvrir.addActionListener(new ActionListener() {
            @Override
            /**
             * ouvre un nouveau fichier avec un explorateur de fichier
             */
            public void actionPerformed(ActionEvent e) {
                JFileChooser explorateur = new JFileChooser();
                explorateur.setDialogTitle("ouvrir");
                explorateur.setCurrentDirectory(new File(System.getProperty("user.dir")));
                File selectedFile;
                FileInputStream fichierLu;
                
                int result = explorateur.showOpenDialog(FenetrePrincipale.this);
                
                if (result == JFileChooser.APPROVE_OPTION){
                    selectedFile = explorateur.getSelectedFile();
                    try{
                        Sommet.reinitialiserId();
                        graphe = new Graphe(selectedFile.getAbsolutePath());
                        
                        if (graphe.getEuclidien()){
                            FenetrePrincipale.this.affichagePoints = new Carte(graphe,FenetrePrincipale.this);
                        }
                        else{
                            FenetrePrincipale.this.mapGeo = new MapMonde(graphe,FenetrePrincipale.this);
                        }
                        FenetrePrincipale.this.initComposants();
                        if (graphe.getEuclidien()){
                            affichagePoints.revalidate();
                            affichagePoints.repaint();
                        }else{
                            mapGeo.revalidate();
                            mapGeo.repaint();
                        }
                        
                        modeleGraphe.changerDonnee();
                        
                        listeSom.revalidate();
                        modeleGraphe = new TableGrapheModel(FenetrePrincipale.this.graphe);
                        FenetrePrincipale.this.revalidate();
                        FenetrePrincipale.this.repaint();
                        FenetrePrincipale.this.initListeners();

                        // Lis le fichier ici avec fis
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(FenetrePrincipale.this, "impossible de trouver le fichier", "erreur d'ouverture", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        nouvEns.addActionListener(new ActionListener() {
            @Override
            /**
             * génére un nouvel ensemble de points aléatoire sur un plan euclidien
             */
            public void actionPerformed(ActionEvent e) {
                Sommet.reinitialiserId();
                DemandeNombreLieux dmd = new DemandeNombreLieux(graphe,FenetrePrincipale.this,true);
            }
        });
        nouvEnsC.addActionListener(new ActionListener() {
            @Override
            /**
             * génère un nouvel ensemble de points sur un plan géographique
             */
            public void actionPerformed(ActionEvent e) {
                Sommet.reinitialiserId();
                DemandeNombreLieux dmd = new DemandeNombreLieux(graphe,FenetrePrincipale.this,false);
            }
        });
        rechercheField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            /**
             * à chaque fois qu'un caractère est insérer dans le champ, un filtre est activé dans la liste
             */
            public void insertUpdate(DocumentEvent e) {
                String recherche = FenetrePrincipale.this.rechercheField.getText();
                listModel.setFiltre(recherche);
            }

            @Override
            /**
             * à chaque fois qu'un caractère est supprimé dans le champ, un filtre est activé dans la liste
             */
            public void removeUpdate(DocumentEvent e) {
                String recherche = FenetrePrincipale.this.rechercheField.getText();
                listModel.setFiltre(recherche);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                
            }
        });
        enregistrer.addActionListener(new ActionListener() {
            @Override
            /**
             * choisit un fichier à l'aide d'une xplorateur de fichier pour sauvegarder
             */
            public void actionPerformed(ActionEvent e) {
                try{
                    if (!graphe.getEuclidien()){
                        throw new PasEuclidienException("votre plan doit être euclidien pour enregistrer");
                    }
                    JFileChooser explorateur = new JFileChooser();
                    explorateur.setDialogTitle("Enregistrer sous");

                    explorateur.setCurrentDirectory(new File(System.getProperty("user.dir")));
                    File selectedFile;

                    int result = explorateur.showSaveDialog(FenetrePrincipale.this);
                    if (result == JFileChooser.APPROVE_OPTION){
                        selectedFile = explorateur.getSelectedFile();
                        try{
                            Enregistrement.enregistrer(graphe,selectedFile);
                        } catch(IOException ex){
                            JOptionPane.showMessageDialog(null,ex.getMessage(), "erreur d'enregistrement",JOptionPane.ERROR_MESSAGE);
                        }
                    }
                } catch(PasEuclidienException exc){
                    JOptionPane.showMessageDialog(null,exc.getMessage(), "erreur d'enregistrement",JOptionPane.ERROR_MESSAGE);
                }
                
            }
        });
        nomGraphe.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            /**
             * à chaque fois qu'un caractère est ajouté dans le champ, le nom du graphe est mis à jour
             */
            public void insertUpdate(DocumentEvent e) {
                graphe.setName(nomGraphe.getText());
            }

            @Override
            /**
             * à chaque fois qu'un caractère est supprimé dans le champ, le nom du graphe est mis à jour
             */
            public void removeUpdate(DocumentEvent e) {
                graphe.setName(nomGraphe.getText());
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                
            }
        });
        commentGraphe.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            /**
             * à chaque fois qu'un caractère est ajouté dans le champ, la description du graphe est mis à jour
             */
            public void insertUpdate(DocumentEvent e) {
                graphe.setComment(commentGraphe.getText());
            }

            @Override
            /**
             * à chaque fois qu'un caractère est supprimé dans le champ, la description du graphe est mis à jour
             */
            public void removeUpdate(DocumentEvent e) {
                graphe.setComment(commentGraphe.getText());
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                
            }
        });
        distancesButton.addActionListener(new ActionListener() {
            @Override
            /**
             * ouvre une page contenant le tableau de distance entre les points
             */
            public void actionPerformed(ActionEvent e) {
                FenetreTable f = new FenetreTable(graphe,modeleGraphe,FenetrePrincipale.this);
            }
        });
        listeSom.addMouseListener(new MouseListener() {
            @Override
            /**
             * sélectionne/déselectionne les éléments cliqué à l'intérieur de la JListe en attribut
             */
            public void mouseClicked(MouseEvent e) {
                int index = listeSom.locationToIndex(e.getPoint());
                if (index >= 0){
                    Sommet s = FenetrePrincipale.this.listModel.getSomFiltre().get(index);
                    System.out.println("index :"+s.getNom());
                    s.changeSelect();
                    ListSelectionModel ls = FenetrePrincipale.this.getListe().getSelectionModel();
                    ls.clearSelection();
                    FenetrePrincipale.this.getListe().revalidate();
                    FenetrePrincipale.this.revalidate();
                    FenetrePrincipale.this.getListe().repaint();
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                
            }
 
            @Override
            public void mouseEntered(MouseEvent e) {
                
            }

            @Override
            public void mouseExited(MouseEvent e) {
                
            }
        });
    }

}

