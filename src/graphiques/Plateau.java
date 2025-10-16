package graphiques;

import classes.Grille;
import classes.Joueur;

import javax.swing.border.EtchedBorder;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.Objects;

public class Plateau extends JFrame {
    /**
     * Grille du jeu, contient le matleau de case.
     */
    public static final int SIZE = 10; // grille 10x10
    private Grille g1, g2;
    //private Joueur joueur1,joueur2,ordi;
    private Grillefenetre grilleFenetreAdv, grilleFenetre;
    public static JLabel[][] mat, matAdv;// matleau de JLabels
    private JLabel[] entete, enteteVerti, enteteAdv, enteteVertiAdv;//entete de la matrice
    //				Pour joueur 1
    private JPanel panelControle = new JPanel(); // panel de gauche
    private JPanel panelGrille = new JPanel(); // panel du bas ( grille )
    private JPanel panelGrilleTab = new JPanel(); // panel du bas ( grille )
    private JPanel panelGrilleTabVerti = new JPanel(); // panel du bas ( grille )
    //private JPanel panelGrilleBasFen = new JPanel();
    //					Pour joueur 2
    private JPanel panelGrilleAdv = new JPanel(); // panel du bas ( grille )
    private JPanel panelGrilleTabVertiAdv = new JPanel(); // panel du bas ( grille )
    private JPanel panelGrilleTabAdv = new JPanel(); // panel du bas ( grille )
    GridLayout gridLayoutentete = new GridLayout();
    GridLayout gridLayoutenteteAdv = new GridLayout();
    GridLayout gridLayoutenteteVerti = new GridLayout();
    GridLayout gridLayoutenteteVertiAdv = new GridLayout();
    GridLayout gridLayout1 = new GridLayout();
    GridLayout gridLayout2 = new GridLayout();
    public  JButton boutonDebuter = new JButton();
    public static JTextField champTexte = new JTextField();
    public static JOptionPane optionPane = new JOptionPane();
    private JButton boutonReset = new JButton();
    private JButton ajoutManuel = new JButton();
    //private JComboBox comboBox = new JComboBox();
    private JButton boutonCache = new JButton();
    /*private JPanel panelblanc = new JPanel();
    private JPanel panelnoir = new JPanel();*/
    /**
     * Constructeur, appelle mŽthode JBInit
     */
    public Plateau() {
        try {
            initFenetre();
            //this.setIconImage(new ImageIcon(getClass().getResource("icone_jar.png")).getImage());
            setExtendedState(JFrame.MAXIMIZED_BOTH);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * initialise la surface de jeu. Créé tout les Elements et initialise leur position leur couleur.. etc
     */
    private void initFenetre() throws Exception {
        mat = new JLabel[SIZE][SIZE]; // création d' un plateau de JLabel
        matAdv = new JLabel[SIZE][SIZE];
        entete = new JLabel[SIZE];
        enteteAdv = new JLabel[SIZE];
        enteteVerti = new JLabel[SIZE];
        enteteVertiAdv = new JLabel[SIZE];
        /*-----------------Créations des grilles-------------------*/
            g1 = new Grille();
            g2 = new Grille();
            grilleFenetre = new Grillefenetre();
            grilleFenetreAdv = new Grillefenetre();
            //active = new Active();
        //------------------------------------------------------------------------------------------------------------------------
        this.getContentPane().setLayout(null);
        this.setTitle("Bienvenue au Jeu Combat navale!!!");
        this.setIconImage(new ImageIcon(getClass().getResource("/ressources/icon.png")).getImage());

        panelControle.setBounds(new Rectangle(55, 10, 1150, 45));
        panelControle.setBorder(BorderFactory
                .createEtchedBorder(EtchedBorder.RAISED));
        panelControle.setLayout(null);

        panelGrilleTab.setBounds(new Rectangle(55, 65, 550, 45));
        panelGrilleTab.setBorder(BorderFactory
                .createEtchedBorder(EtchedBorder.RAISED));

        panelGrilleTabVerti.setBounds(new Rectangle(10, 106, 45, 460));
        panelGrilleTabVerti.setBorder(BorderFactory
                .createEtchedBorder(EtchedBorder.RAISED));

        panelGrille.setBounds(new Rectangle(55, 105, 550, 465));
        panelGrille.setBorder(BorderFactory
                .createEtchedBorder(EtchedBorder.RAISED));

        panelGrille.setLayout(gridLayout1);
        panelGrilleTab.setLayout(gridLayoutentete);
        panelGrilleTabVerti.setLayout(gridLayoutenteteVerti);
        panelGrilleTabAdv.setLayout(gridLayoutenteteAdv);
        panelGrilleTabVertiAdv.setLayout(gridLayoutenteteVertiAdv);

        /* entete tableau...*/

        gridLayoutentete.setColumns(SIZE);
        gridLayoutenteteAdv.setColumns(SIZE);

        gridLayoutenteteVerti.setRows(SIZE);
        gridLayoutenteteVertiAdv.setRows(SIZE);

        gridLayout1.setColumns(SIZE);
        gridLayout1.setRows(SIZE);

        this.getContentPane().add(panelGrille, null);
        this.getContentPane().add(panelGrilleTab, null);
        this.getContentPane().add(panelGrilleTabVerti, null);
        this.getContentPane().add(panelGrilleTabAdv, null);
        this.getContentPane().add(panelGrilleTabVertiAdv, null);

        panelControle.add(boutonReset, null);
        panelControle.add(champTexte, null);
        panelControle.add(boutonDebuter, null);
        this.getContentPane().add(panelControle, null);
        boutonDebuter.setBounds(new Rectangle(15, 10, 130, 25));
        boutonDebuter.setText("DEBUTER");

//boutonDebuter.setEnabled(false);

        champTexte.setBounds(new Rectangle(300, 10, 515, 25));
        champTexte.setForeground(Color.BLUE);
        champTexte.setFont(new Font("Calibri", Font.ITALIC, 18));

        /* 				les écouteurs 			*/

        boutonReset.setText("RESET");
        boutonReset.setBounds(new Rectangle(820, 10, 130, 25));
        GestionnaireEvenement gest = new GestionnaireEvenement();
        GestionnaireEvenementK gestK = new GestionnaireEvenementK();

        boutonDebuter.addMouseListener(gest);
        boutonReset.addMouseListener(gest);

        boutonDebuter.addKeyListener(gestK);
        boutonReset.addKeyListener(gestK);
//------------------------------------------------------------------------------------------------------------------
        panelGrilleTabAdv.setBounds(new Rectangle(655, 65, 550, 45));
        panelGrilleTabAdv.setBorder(BorderFactory
                .createEtchedBorder(EtchedBorder.RAISED));

        panelGrilleTabVertiAdv.setBounds(new Rectangle(610, 106, 45, 465));
        panelGrilleTabVertiAdv.setBorder(BorderFactory
                .createEtchedBorder(EtchedBorder.RAISED));

        panelGrilleAdv.setBounds(new Rectangle(655, 105, 550, 465));
        panelGrilleAdv.setBorder(BorderFactory
                .createEtchedBorder(EtchedBorder.RAISED));
        panelGrilleAdv.setLayout(gridLayout2);
        gridLayout2.setColumns(SIZE);
        gridLayout2.setRows(SIZE);

        this.getContentPane().add(panelGrilleAdv, null);
        panelControle.add(boutonCache, null);
        panelControle.add(ajoutManuel, null);
        this.getContentPane().add(panelControle, null);
        ajoutManuel.setBounds(new Rectangle(150, 10, 130, 25));
        ajoutManuel.setText("AjoutJ1");

        /* 				les écouteurs			 */
        boutonCache.setText("AFFICHE");
        boutonCache.setBounds(new Rectangle(990, 10, 130, 25));

        GestionnaireEvenement gestAdv = new GestionnaireEvenement();
        GestionnaireEvenementK gestAdvK = new GestionnaireEvenementK();
        ajoutManuel.addMouseListener(gestAdv);
        boutonCache.addMouseListener(gestAdv);

        ajoutManuel.addKeyListener(gestAdvK);
        boutonCache.addKeyListener(gestAdvK);
//----------------------------------------------------------------------------------------------------------------
        for (int colonne = 0; colonne < SIZE; colonne++) {
            entete[colonne]=new JLabel();
            enteteAdv[colonne]=new JLabel();

            panelGrilleTab.add(entete[colonne]);// ajouter au Panel
            panelGrilleTabAdv.add(enteteAdv[colonne]);// ajouter au Panel

            entete[colonne].setOpaque(true);
            entete[colonne].setHorizontalAlignment(SwingConstants.CENTER); // pour
            entete[colonne].setBackground(new Color(250,250,250,250));
            //met les JLabel une bordure de couleur noire
            entete[colonne].setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0),3));
            char alphabet1=grilleFenetre.getJoueur().intToChar(colonne);
            entete[colonne].setIcon(new ImageIcon(this.getClass().getResource("/ressources/"+alphabet1+".gif") ) );
            enteteAdv[colonne].setOpaque(true);
            enteteAdv[colonne].setHorizontalAlignment(SwingConstants.CENTER); // pour
            enteteAdv[colonne].setBackground(new Color(250,250,250,250));

            //met les JLabel une bordure de couleur noire
            enteteAdv[colonne].setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0),3));
            char alphabet2=grilleFenetreAdv.getJoueur().intToChar(colonne);
            enteteAdv[colonne].setIcon(new ImageIcon(this.getClass().getResource("/ressources/"+alphabet2+".gif") ) );
        }
        for (int ligne = 0; ligne < SIZE; ligne++) {
            enteteVerti[ligne] = new JLabel();
            enteteVertiAdv[ligne] = new JLabel();

            panelGrilleTabVerti.add(enteteVerti[ligne]);// ajouter au Panel
            panelGrilleTabVertiAdv.add(enteteVertiAdv[ligne]);// ajouter au Panel

            enteteVerti[ligne].setOpaque(true);
            enteteVerti[ligne].setHorizontalAlignment(SwingConstants.CENTER); // pour
            enteteVerti[ligne].setBackground(new Color(250, 250, 250, 250));

            enteteVertiAdv[ligne].setOpaque(true);
            enteteVertiAdv[ligne].setHorizontalAlignment(SwingConstants.CENTER); // pour
            enteteVertiAdv[ligne].setBackground(new Color(250, 250, 250, 250));
            //met les JLabel une bordure de couleur noire
            enteteVerti[ligne].setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0), 3));
            enteteVertiAdv[ligne].setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0), 3));

            enteteVerti[ligne].setIcon(new ImageIcon(this.getClass().getResource("/ressources/"+ (ligne+1) + ".gif")));
            enteteVertiAdv[ligne].setIcon(new ImageIcon(this.getClass().getResource("/ressources/"+ (ligne+1) + ".gif")));

        }
        //J'attribue la couleur aux JLabels
        for (int ligne = 0; ligne < SIZE; ligne++) {
            for (int colonne = 0; colonne < SIZE; colonne++) {
                mat[colonne][ligne] = new JLabel(); // création du JLabel
                mat[colonne][ligne].setOpaque(true);
                panelGrille.add(mat[colonne][ligne]); // ajouter au Panel
                mat[colonne][ligne].setOpaque(true);
                mat[colonne][ligne].setHorizontalAlignment(SwingConstants.CENTER); // pour
                mat[colonne][ligne].addMouseListener(gest); // ajouter l'Ecouteur aux
                // ajout gestionnnaire de clavier
                mat[colonne][ligne].addKeyListener(gestK);
                //mat[colonne][ligne].addm
                mat[colonne][ligne].setBackground(new Color(100, 150, 200, 250));
                //met les JLabel une bordure de couleur noire
                mat[colonne][ligne].setBorder(BorderFactory.createLoweredSoftBevelBorder());

                matAdv[colonne][ligne] = new JLabel(); // création du JLabel
                matAdv[colonne][ligne].setOpaque(true);
                panelGrilleAdv.add(matAdv[colonne][ligne]); // ajouter au Panel
                matAdv[colonne][ligne].setOpaque(true);
                matAdv[colonne][ligne].setHorizontalAlignment(SwingConstants.CENTER); // pour
                matAdv[colonne][ligne].addMouseListener(gestAdv); // ajouter l'Ecouteur aux
                // ajout gestionnnaire de clavier
                matAdv[colonne][ligne].addKeyListener(gestK);
                matAdv[colonne][ligne].setBackground(new Color(100, 150, 200, 250));
                //met les JLabel une bordure de couleur noire
                matAdv[colonne][ligne].setBorder(BorderFactory.createLoweredSoftBevelBorder());
            }
        }
        //--------------------------------     ---------------------------------------
        // for (int ligne = 0; ligne < SIZE; ligne++) {
        //     for (int colonne = 0; colonne < SIZE; colonne++) {
        //         matAdv[colonne][ligne] = new JLabel(); // création du JLabel
        //         matAdv[colonne][ligne].setOpaque(true);
        //         panelGrilleAdv.add(matAdv[colonne][ligne]); // ajouter au Panel
        //         matAdv[colonne][ligne].setOpaque(true);
        //         matAdv[colonne][ligne].setHorizontalAlignment(SwingConstants.CENTER); // pour
        //         matAdv[colonne][ligne].addMouseListener(gestAdv); // ajouter l'Ecouteur aux
        //         // ajout gestionnnaire de clavier
        //         matAdv[colonne][ligne].addKeyListener(gestK);
        //         matAdv[colonne][ligne].setBackground(new Color(100, 150, 200, 250));
        //         //met les JLabel une bordure de couleur noire
        //         matAdv[colonne][ligne].setBorder(BorderFactory.createLoweredSoftBevelBorder());
        //     }
        // }
    }
    //----------------------------------------------------------------------------------------------------------------------------
    //Je remet tous les attributs de la classe a 0
    public void RAZ()
    {
        for (int ligne = 0; ligne < SIZE; ligne++)
            for (int colonne = 0; colonne < SIZE; colonne++) {
                mat[colonne][ligne].setIcon(null);
                g1.getCase(colonne, ligne).setBateau(null);
                g1.compteurRAZ();
                matAdv[colonne][ligne].setIcon(null);
                g2.getCase(colonne, ligne).setBateau(null);
                g2.compteurRAZ();
                afficheTouteCaseIcon(g1);
            }
        champTexte.setText("");
        boutonDebuter.setEnabled(true);
        ajoutManuel.setEnabled(true);
    }
    public void afficheTouteCaseIcon(Grille g) {
        //Affiche les icons sur la grille (bateaux...)
        for(int i = 0; i<mat.length; i++){
            //Affiche les chiffres verticale de la matrice
            for(int j = 0; j<mat.length; j++){
                mat[i][j].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Casebleu.png") ) );
                matAdv[i][j].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Casebleu.png") ) );
            }
        }
    }
    //------------------------------------------------------------------------------------------------
    public void ajoutBateauSurPar(Grille g,Joueur j) {
        //coordonées manuelles ...avec condition
        //on recupere les données(X,Y,repere) de la fenetre grilleFenetre et on ajoute au grille de la fenetre Navale
        //pour le joueur 1
        int Xpa			= grilleFenetre.getPosPa().getColonne();
        int Ypa			= grilleFenetre.getPosPa().getLigne();
        int reperePa	= grilleFenetre.getPosPa().getRepere();

        int Xcr   		= grilleFenetre.getPosCr().getColonne();
        int Ycr			= grilleFenetre.getPosCr().getLigne();
        int repereCr	= grilleFenetre.getPosCr().getRepere();

        int Xsm			= grilleFenetre.getPosSm().getColonne();
        int Ysm			= grilleFenetre.getPosSm().getLigne();
        int repereSm	= grilleFenetre.getPosSm().getRepere();

        int Xct			= grilleFenetre.getPosCt().getColonne();
        int Yct			= grilleFenetre.getPosCt().getLigne();
        int repereCt	= grilleFenetre.getPosCt().getRepere();

        int Xtp			= grilleFenetre.getPosTp().getColonne();
        int Ytp			= grilleFenetre.getPosTp().getLigne();
        int repereTp	= grilleFenetre.getPosTp().getRepere();

        g.initMat();
        j.ajoutPorteAvions(g, Xpa, Ypa, reperePa);
        j.ajoutCroiseur(g, Xcr, Ycr, repereCr);
        j.ajoutSousMarin(g, Xsm, Ysm, repereSm);
        j.ajoutContreTorpilleur(g, Xct, Yct, repereCt);
        j.ajoutTorpilleur(g, Xtp, Ytp, repereTp);
    }
    public void ajoutBateauSurParAdv(Grille g,Joueur j) {
        //coordonées manuelles ...avec condition
        //on recupere les données(X,Y,repere) de la fenetre grilleFenetre et on ajoute au grille de la fenetre Navale
        //pour le joueur 2
        JOptionPane.showMessageDialog(null, grilleFenetre.getJoueur().getNom()+" joue en premier lieu sur la GRILLE DROITE" );
        int Xpa=grilleFenetreAdv.getPosPa().getColonne();
        int Ypa=grilleFenetreAdv.getPosPa().getLigne();
        int reperePa=grilleFenetreAdv.getPosPa().getRepere();

        int Xcr=grilleFenetreAdv.getPosCr().getColonne();
        int Ycr=grilleFenetreAdv.getPosCr().getLigne();
        int repereCr=grilleFenetreAdv.getPosCr().getRepere();

        int Xsm=grilleFenetreAdv.getPosSm().getColonne();
        int Ysm=grilleFenetreAdv.getPosSm().getLigne();
        int repereSm=grilleFenetreAdv.getPosSm().getRepere();

        int Xct=grilleFenetreAdv.getPosCt().getColonne();
        int Yct=grilleFenetreAdv.getPosCt().getLigne();
        int repereCt=grilleFenetreAdv.getPosCt().getRepere();

        int Xtp=grilleFenetreAdv.getPosTp().getColonne();
        int Ytp=grilleFenetreAdv.getPosTp().getLigne();
        int repereTp=grilleFenetreAdv.getPosTp().getRepere();

        g2.initMat();
        j.ajoutPorteAvions(g2, Xpa, Ypa, reperePa);
        j.ajoutCroiseur(g2, Xcr, Ycr, repereCr);
        j.ajoutSousMarin(g2, Xsm, Ysm, repereSm);
        j.ajoutContreTorpilleur(g2, Xct, Yct, repereCt);
        j.ajoutTorpilleur(g2, Xtp, Ytp, repereTp);
    }
    public void activeGrille(Grille g) {
        for(int i = 0; i<mat.length; i++){
            for(int j = 0; j<mat.length; j++){
                if(g.getCase(i, j).getEtat()=="non_touche") {
                    g.getCase(i, j).setEtatCache("active");
                    if(g==g1)
                        mat[i][j].setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0),2));
                    else if(g==g2)
                        matAdv[i][j].setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0),2));
                }
            }
        }
    }
    public void desactiveGrille(Grille g) {
        for(int i = 0; i<mat.length; i++){
            for(int j = 0; j<mat.length; j++){
                g.getCase(i, j).setEtatCache("desactive");
                //boutonDebuter.setEnabled(true);
                if(g==g1)
                    mat[i][j].setBorder(BorderFactory.createLineBorder(new Color(192, 192, 192),2));
                else if(g==g2)
                    matAdv[i][j].setBorder(BorderFactory.createLineBorder(new Color(192, 192, 192),2));
            }
        }
    }
    //Je remet tout les attributs de la classe a 0
    public void afficheBateauCache()
    {
        for (int ligne = 0; ligne < SIZE; ligne++)
            for (int colonne = 0; colonne < SIZE; colonne++) {

                if(g1.getCase(ligne,colonne).estOccupe())
                {
                    mat[ligne][colonne].setIcon(new ImageIcon(this.getClass().getResource("/ressources/SonicDG.gif") ) );
                }
                if(g2.getCase(ligne,colonne).estOccupe())
                    matAdv[ligne][colonne].setIcon(new ImageIcon(this.getClass().getResource("/ressources/SonicGD.gif") ) );
            }
    }
    /** classe privee pour la gestion des evenements du clavier
     *
     * @author
     *
     */
    private class GestionnaireEvenementK extends KeyAdapter{
        /*public void keyPressed(KeyEvent eve) {
            optionPane.showMessageDialog(null, "Clavier pressé!!!");
            //champTexteAdv.requestFocus();
            //boutonReset.requestFocus();
            }*/
        public void keyTyped(KeyEvent eve) {
            JOptionPane.showMessageDialog(null,"Clavier appuillé...");
            ajoutManuel.requestFocus();

            if (eve.getSource() == ajoutManuel) {
                boutonCache.setEnabled(false);
                if(ajoutManuel.getText()=="AjoutJ1") {
                    grilleFenetre.setSize(750,605);
                    grilleFenetre.setVisible(true);
                    grilleFenetre.setLocationRelativeTo(null);
                    String nomModif1=JOptionPane.showInputDialog("Changer de nom:","Joueur1");
                    grilleFenetre.getJoueur().setNom(nomModif1);
                    grilleFenetre.repaint();
                    ajoutManuel.setText("AjoutJ2");
                }
                else if(ajoutManuel.getText()=="AjoutJ2") {
                    grilleFenetreAdv.setSize(750,605);
                    grilleFenetreAdv.setVisible(true);
                    grilleFenetreAdv.setLocationRelativeTo(null);
                    String nomModif2=JOptionPane.showInputDialog("Changer de nom:","Joueur2");
                    grilleFenetreAdv.getJoueur().setNom(nomModif2);
                    grilleFenetreAdv.repaint();
                    ajoutManuel.setText("AjoutJ1");
                }
            }
        }
    }
    /** classe privee pour la gestion des evenements de la souris.
     *
     * @author
     *
     */
    private class GestionnaireEvenement extends MouseAdapter {
        int ligneClic;
        int colonneClic;
        /** methode s'excutant si l'on clique sur la surface de jeu. La methode determine ensuite ou est-ce que l'on cliquer
         * et fait les action en consequence
         *
         */
        public void mouseEntered(MouseEvent eve) {
            if (eve.getSource() instanceof JLabel)
            {
                for (int i = 0; i < SIZE; i++)
                    for (int j = 0; j < SIZE; j++)
                        if ( (eve.getSource() == mat[j][i]) && (g1.getCase(j, i).getEtatCache()=="active") ) {
                            mat[j][i].setIcon(new ImageIcon(this.getClass().getResource("/ressources/CasebleuC.png") ) );
                            mat[j][i].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
                        }
                        else if((eve.getSource() == matAdv[j][i]) && (g2.getCase(j, i).getEtatCache()=="active")){
                            matAdv[j][i].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
                            matAdv[j][i].setIcon(new ImageIcon(this.getClass().getResource("/ressources/CasebleuC.png") ) );  
                        }         
            }
        }
        public void mouseExited(MouseEvent eve) {
            if (eve.getSource() instanceof JLabel)
            {
                for (int i = 0; i < SIZE; i++)
                    for (int j = 0; j < SIZE; j++)
                        if ( (eve.getSource() == mat[j][i]) && (g1.getCase(j, i).getEtatCache()=="active") ) {
                            mat[j][i].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Casebleu.png") ) );
                            mat[j][i].setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0),2));
                        }
                        else if ( (eve.getSource() == matAdv[j][i]) && (g2.getCase(j, i).getEtatCache()=="active") ){
                            matAdv[j][i].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Casebleu.png") ) );
                            matAdv[j][i].setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0),2));
                        }                    
            }
        }
        public void mouseClicked(MouseEvent eve) {
            // si on clique sur le bouton débuter
            if( (eve.getSource() == boutonDebuter) && (boutonDebuter.isEnabled()==true) )
            {
                //initialise le champ texte, apelle la méthode débuter, et initialise toutes les variables
                //----------------------------------------------------------------------------------------------
                //Met toutes les cases en cases bleu
                afficheTouteCaseIcon(g1);
                afficheTouteCaseIcon(g2);
                //---------------------------------------------------------------------------------------------
                champTexte.setText("                               "+grilleFenetre.getJoueur().getNom()+" joue sur la grille DROITE");
                boutonCache.setEnabled(true);
                boutonCache.setText("AFFICHE");
                //Ajoute les bateaux manuellements ou automatiques des bateaux sur les 2 grilles(gauche/droite)
                ajoutBateauSurPar(g1,grilleFenetre.getJoueur());
                //-------------------------g1:grilleFenetre et g2: grilleFenetreAdv---------------------------------------
                ajoutBateauSurParAdv(g2,grilleFenetreAdv.getJoueur());
                //--------------*****------------------------------
                activeGrille(g2);
                desactiveGrille(g1);
                boutonDebuter.setEnabled(false);
                //active.setActive(true);
            }
            // si on clique sur le bouton reset
            else if (eve.getSource() == boutonReset)
            {
                //j'appelle la Méthode RAZ
                RAZ();
                desactiveGrille(g1);
                desactiveGrille(g2);
            }
            /*
             * 						Pour la partie adverse
             * */
            if (eve.getSource() == ajoutManuel) {
                boutonCache.setEnabled(false);
                if(ajoutManuel.getText()=="AjoutJ1") {
                    grilleFenetre.setSize(750,605);
                    grilleFenetre.setVisible(true);
                    grilleFenetre.setLocationRelativeTo(null);
                    String nomModif1=JOptionPane.showInputDialog("Changer de nom:","Joueur1");
                    grilleFenetre.getJoueur().setNom(nomModif1);
                    grilleFenetre.repaint();
                    ajoutManuel.setText("AjoutJ2");
                }
                else if(ajoutManuel.getText()=="AjoutJ2") {
                    grilleFenetreAdv.setSize(750,605);
                    grilleFenetreAdv.setVisible(true);
                    grilleFenetreAdv.setLocationRelativeTo(null);
                    String nomModif2 = JOptionPane.showInputDialog("Changer de nom:","Joueur2");
                    grilleFenetreAdv.getJoueur().setNom(nomModif2);
                    grilleFenetreAdv.repaint();
                    ajoutManuel.setText("AjoutJ1");
                }
            }
            // si on clique sur le bouton reset
            else if ( (eve.getSource() == boutonCache) && (boutonCache.getText() == "AFFICHE" ) ){
                //j'appelle la Méthode RAZ
                afficheBateauCache();
                boutonCache.setText("CACHE");
            }
            else if((eve.getSource() == boutonCache) && (boutonCache.getText() == "CACHE" )){
                afficheTouteCaseIcon(g1);
                afficheTouteCaseIcon(g2);
                boutonCache.setEnabled(false);
            }
            else if (eve.getSource() instanceof JLabel) // donc on a cliqué sur un Label
            {
                for (int i = 0; i < SIZE; i++)
                    //je détermine sur quelle Jlabel on a cliqué
                    for (int j = 0; j < SIZE; j++)
                        if ( (eve.getSource() == mat[j][i]) && (g1.getCase(j, i).getEtatCache()=="active") ) {
                            ligneClic = i+1;
                            colonneClic = j;
                            char colChar=grilleFenetreAdv.getJoueur().intToChar(colonneClic);
                            champTexte.setText("                                                     "+grilleFenetreAdv.getJoueur().getNom()+" joue "+colChar+" "+ligneClic);
                            grilleFenetreAdv.getJoueur().tireSurGrille(g1, colonneClic, ligneClic-1);
                            if( g1.getCase(j,i).estOccupe()) {
                                //si la case n'est pas vide  donc touché
                                getToolkit().beep();
                                mat[colonneClic][ligneClic-1].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Touche.gif") ) );
                                g1.getCase(j, i).setEtat("touche");
                            }
                            else{
                                mat[colonneClic][ligneClic-1].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Dansleau.png") ) );
                                g1.getCase(j, i).setEtat("touche");
                            }
                            if(g1.getCompteur()==17) {
                                //Terminal.ecrireStringln("     Félicitation "+grilleFenetreAdv.getJoueur().getNom()+":vous avez gagné!!!");
                                JOptionPane.showMessageDialog(null,"Félicitation "+grilleFenetreAdv.getJoueur().getNom()+" a gagné"  ,"GAGNANT!!! ",Plateau.optionPane.INFORMATION_MESSAGE);
                                break;
                            }
                            //Active la grille num 1
                            desactiveGrille(g1);
                            activeGrille(g2);
                        }
                        //-------------------Grille 2------------------------------------------------------------
                        else if( (eve.getSource() == matAdv[j][i] ) && (g2.getCase(j, i).getEtatCache()=="active") ){
                            ligneClic = i+1;
                            colonneClic = j;
                            char colChar=grilleFenetre.getJoueur().intToChar(colonneClic);
                            champTexte.setText("                                                  "+grilleFenetre.getJoueur().getNom()+" joue "+colChar+" "+ligneClic);
                            grilleFenetre.getJoueur().tireSurGrille(g2, colonneClic, ligneClic-1);
                            if( g2.getCase(j,i).estOccupe()) {
                                //si la case n'est pas vide  donc touché
                                getToolkit().beep();
                                matAdv[colonneClic][ligneClic-1].setIcon(new ImageIcon(Objects.requireNonNull(this.getClass().getResource("/ressources/Touche.gif"))) );
                                g2.getCase(j, i).setEtat("touche");
                            }
                            else{
                                matAdv[colonneClic][ligneClic-1].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Dansleau.png") ) );
                                g2.getCase(j, i).setEtat("touche");
                            }
                            if(g2.getCompteur()==17) {
                                //Terminal.ecrireStringln("     Félicitation "+grilleFenetre.getJoueur().getNom()+":vous avez gagné!!!");
                                JOptionPane.showMessageDialog(null,"Félicitation "+grilleFenetre.getJoueur().getNom()+" a gagné"  ,"GAGNANT!!! ",Plateau.optionPane.INFORMATION_MESSAGE);
                                break;
                            }
                            desactiveGrille(g2);
                            activeGrille(g1);
                        }
            }
        }
    }
}
