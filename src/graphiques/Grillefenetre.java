package graphiques;

import classes.*;

import java.awt.Dimension;
import java.awt.Rectangle;
import javax.swing.border.EtchedBorder;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.Color;
public class Grillefenetre extends JFrame {
    /**
     * Grille du jeu, contient le matleau de case.
     */
    private Grille g; // Grille
    private Joueur joueur1,joueur2;
    private Position posPa,posCr,posCt,posSm,posTp;
    private JLabel[][] mat;// matleau de JLabels
    private JLabel[] entete,enteteVerti;//entete de la matrice
    //				Pour joueur 1
    private JPanel panelControle = new JPanel(); // panel de gauche
    private JPanel panelGrille = new JPanel(); // panel du bas ( grille )
    private JPanel panelGrilleTab = new JPanel(); // panel du bas ( grille )
    private JPanel panelGrilleTabVerti = new JPanel(); // panel du bas ( grille )
    private JPanel panelGrilleBasFen = new JPanel();
    GridLayout gridLayoutentete = new GridLayout();
    GridLayout gridLayoutenteteVerti = new GridLayout();
    GridLayout gridLayout1 = new GridLayout();
    private JButton boutonAleatoire = new JButton();
    private JButton boutonValider = new JButton();
    private JButton boutonReset = new JButton();
    public static JTextField champTexte = new JTextField();
    private  JOptionPane optionPane= new JOptionPane();
    private JButton boutonRetour = new JButton();
    //private JButton ajoutManuel = new JButton();
    private JButton boutonCache = new JButton();
    public JLabel getMat(int x,int y) {
        return mat[x][y];
    }
    public Position getPosPa() {
        return posPa;
    }
    public Position getPosCr() {
        return posCr;
    }
    public Position getPosCt() {
        return posCt;
    }
    public Position getPosSm() {
        return posSm;
    }
    public Position getPosTp() {
        return posTp;
    }
    public Joueur getJoueur() {
        return joueur1;
    }
    /**
     * Constructeur, appelle m�thode JBInit
     */
    public Grillefenetre()
    {
        try {
            initFenetre();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * initialise la surface de jeu. Cr�� tous les �lements et initialise leur position.. etc
     */
    private void initFenetre() throws Exception {
        mat = new JLabel[10][10]; // création du matirce leau de JLabel
        entete  = new JLabel[10];
        enteteVerti = new JLabel[10];
        g = new Grille(); // cr�ation de la grille
        joueur1=new Joueur("JOUEUR1","debut");
        //initialisation
        g.initMat();

        this.getContentPane().setLayout(null);
        //this.setSize(new Dimension(784, 585));
        this.setSize(new Dimension(1245, 750));
        this.setTitle("Ajouter votre bateau!!! "+joueur1.getNom());
        this.setIconImage(new ImageIcon(getClass().getResource("/ressources/icon.png")).getImage());
        panelControle.setBounds(new Rectangle(55, 10, 550, 45));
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

        //entete tableau...
        gridLayoutentete.setColumns(10);
        gridLayoutenteteVerti.setRows(10);
        gridLayout1.setColumns(10);
        gridLayout1.setRows(10);

        this.getContentPane().add(panelGrille, null);
        this.getContentPane().add(panelGrilleTab,null);
        this.getContentPane().add(panelGrilleTabVerti,null);
        panelControle.add(boutonRetour, null);
        panelControle.add(champTexte, null);
        panelControle.add(boutonAleatoire, null);
        panelControle.add(boutonValider, null);
        panelControle.add(boutonReset, null);

        this.getContentPane().add(panelControle, null);
        //boutonAleatoire.setBounds(new Rectangle(15, 10, 130, 25));
        boutonAleatoire.setBounds(new Rectangle(10, 10, 100, 25));
        boutonValider.setBounds(new Rectangle(120, 10, 100, 25));
        boutonRetour.setBounds(new Rectangle(335, 10, 100, 25));
        boutonReset.setBounds(new Rectangle(440, 10, 100, 25));
        champTexte.setBounds(new Rectangle(230, 10, 100, 25));

        // les �couteurs
        boutonRetour.setText("RETOUR");
        boutonValider.setText("VALIDER");
        boutonReset.setText("RESET");
        boutonAleatoire.setText("ALEATOIRE");

        GestionnaireEvenement gest = new GestionnaireEvenement();
        boutonAleatoire.addMouseListener(gest);
        boutonRetour.addMouseListener(gest);
        boutonReset.addMouseListener(gest);
        boutonValider.addMouseListener(gest);

        GestionnaireEvenementK gestK = new GestionnaireEvenementK();
        boutonAleatoire.addKeyListener(gestK);
        boutonRetour.addKeyListener(gestK);
        boutonReset.addKeyListener(gestK);
        boutonValider.addKeyListener(gestK);

//------------------------------------------------------------------------------------------------------------------
        // les �couteurs
        boutonCache.setText("AFFICHE");
        boutonCache.setBounds(new Rectangle(390, 10, 130, 25));
//----------------------------------------------------------------------------------------------------------------

        for (int colonne = 0; colonne < 10; colonne++) {
            entete[colonne]=new JLabel();
            panelGrilleTab.add(entete[colonne]);// ajouter au Panel
            entete[colonne].setOpaque(true);
            entete[colonne].setHorizontalAlignment(SwingConstants.CENTER); // pour
            entete[colonne].setBackground(new Color(250,250,250,250));
            //met les JLabel une bordure
            entete[colonne].setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0),3));
            char alphabet1=joueur1.intToChar(colonne);
            entete[colonne].setIcon(new ImageIcon(this.getClass().getResource("/ressources/"+alphabet1+".gif") ) );
        }

        for (int ligne = 0; ligne < 10; ligne++) {
            enteteVerti[ligne]=new JLabel();
            panelGrilleTabVerti.add(enteteVerti[ligne]);// ajouter au Panel
            enteteVerti[ligne].setOpaque(true);
            enteteVerti[ligne].setHorizontalAlignment(SwingConstants.CENTER); // pour
            enteteVerti[ligne].setBackground(new Color(250,250,250,250));
            //met les JLabel une bordure de couleur noire
            enteteVerti[ligne].setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0),3));
        }
        //Affiche les {1-10} verticales
        for(int i=1;i<=10;i++) {
				/*String dossierIcone = "Icon/";
				enteteVerti[i-1].setIcon(new ImageIcon(dossierIcone +i+".gif"));*/
            enteteVerti[i-1].setIcon(new ImageIcon(this.getClass().getResource("/ressources/"+i+".gif") ) );
        }
        //J'attribue la couleur aux JLabels
        for (int ligne = 0; ligne < 10; ligne++) {
            for (int colonne = 0; colonne < 10; colonne++) {
                mat[colonne][ligne] = new JLabel(); // cr�ation du JLabel
                mat[colonne][ligne].setOpaque(true);
                panelGrille.add(mat[colonne][ligne]); // ajouter au Panel
                mat[colonne][ligne].setOpaque(true);
                mat[colonne][ligne].setHorizontalAlignment(SwingConstants.CENTER); // pour
                mat[colonne][ligne].addMouseListener(gest); // ajouter l'Ecouteur a la souris
                mat[colonne][ligne].addKeyListener(gestK); // ajouter l'Ecouteur au clavier
                mat[colonne][ligne].setBackground(new Color(100,150,200,250));
                //met les JLabel une bordure
                //mat[colonne][ligne].setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0),3));
                mat[colonne][ligne].setBorder(BorderFactory.createLoweredSoftBevelBorder());
                //afficheTouteCaseIcon();
            }
        }
    }
    public void  removePosition() {
        posPa=null;
        posCr=null;
        posCt=null;
        posSm=null;
        posTp=null;
    }
    /** classe privee pour la gestion des evenements du clavier
     *
     * @author
     *
     */
    private class GestionnaireEvenementK extends KeyAdapter{
        int j=0;
        int i=9;
        int sauveI=0;
        //keyPressed!! key
        public void keyTyped(KeyEvent eve) {
            //optionPane.showMessageDialog(null, "Clavier press�!!!");
        }
        public void keyPressed(KeyEvent eve) {
            //optionPane.showMessageDialog(null,"Clavier appuill�...");
            int key=eve.getKeyCode();

            if (key==KeyEvent.VK_UP)
            {

			/*	mat[j][0].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
				mat[j][1].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
				mat[j][2].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
				mat[j][3].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
				mat[j][4].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
				mat[j][5].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
				mat[j][6].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
				mat[j][7].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
				mat[j][8].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));*/
                sauveI=i-1;
                sauveI--;
                if(i>0) {
                    //i--;
                    sauveI=i--;
                    //mat[j][i-1].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
                    //mat[j][i].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
                    mat[j][sauveI].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Casebleu.png") ) );
                    mat[j][sauveI].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
                    sauveI=i+1;
                    sauveI++;
                }
                optionPane.showMessageDialog(null, "Valeur de i== "+sauveI);
            }
            if( key==KeyEvent.VK_DOWN  )
            {
                if(i<mat.length) { //i<10
                    if(i>0) {
                        //sauveI=i-1;
                        mat[j][i-1].setIcon(null);
                        mat[j][i-1].setBorder(BorderFactory.createLoweredSoftBevelBorder());
                    }
                    mat[j][i].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Casebleu.png") ) );
                    mat[j][i].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
                    i++;
                }
                else
                {
                    i=0 ; //i=0
                    mat[j][mat.length-1].setIcon(null);
                    mat[j][mat.length-1].setBorder(BorderFactory.createLoweredSoftBevelBorder());
                    mat[j][i].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Casebleu.png") ) );
                    mat[j][i].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
                    i++;
                }
                sauveI=i;
                sauveI--;
                optionPane.showMessageDialog(null, "Valeur de i== "+i);
            }
            if (key==KeyEvent.VK_LEFT)
            {
                if((j>=0) ) {
                    if((j<9) ) {
                        mat[j+1][i].setIcon(null);
                        mat[j+1][i].setBorder(BorderFactory.createLoweredSoftBevelBorder());
                    }
                    else if (mat[j][i].getIcon()==null){	//optionPane.showMessageDialog(null, "Pas de null");
                        mat[j][i].setIcon(new ImageIcon(this.getClass().getResource("/ressources/<Casebleu.png") ) );
                        mat[j][i].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
                    }
                    mat[j][i].setIcon(null);
                    mat[j][i].setBorder(BorderFactory.createLoweredSoftBevelBorder());
                    mat[j][i].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Casebleu.png") ) );
                    mat[j][i].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
                    mat[j][i].requestFocus();
                    j--;
                    // sauveI=i;
                }
                else
                {
                    j=9;
                    mat[0][j].setIcon(null);
                    mat[0][j].setBorder(BorderFactory.createLoweredSoftBevelBorder());
                }
            }
            if (key==KeyEvent.VK_RIGHT)
            {
                if(j<=9) {
                    if(j>0) {
                        mat[j-1][i].setIcon(null);
                        mat[j-1][i].setBorder(BorderFactory.createLoweredSoftBevelBorder());
                        //mat[j][i-1].requestFocus();
                    }
                    else if (mat[j][i].getIcon()==null){	//optionPane.showMessageDialog(null, "Pas de null");
                        mat[j][i].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Casebleu.png") ) );
                        mat[j][i].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
                    }
                    //i--;
                    mat[j][i].setIcon(null);
                    mat[j][i].setBorder(BorderFactory.createLoweredSoftBevelBorder());
                    //i++;
                    //if(mat[j][i].getIcon()==null)
                    mat[j][i].setIcon(new ImageIcon(this.getClass().getResource("ressources/Casebleu.png") ) );
                    mat[j][i].setBorder(BorderFactory.createLineBorder(new Color(255, 255, 0),2));
                    //mat[j][i].requestFocus();
                    j++;
                }
                else
                {
                    j=j-10; //j=0
                    //if(mat[j][9].getIcon()!=null)
                    mat[9][j].setIcon(null);
                    mat[9][j].setBorder(BorderFactory.createLoweredSoftBevelBorder());
                }
            }
        }
        //keyReleased
        public void keyReleased(KeyEvent eve) {
            //optionPane.showMessageDialog(null,"Clavier liberer...");
        }
    }
    /** classe privee pour la gestion des evenements de la souris.
     *
     * @author  Andry
     *
     */
    private class GestionnaireEvenement extends MouseAdapter {
        int ligneClic;
        int colonneClic;
        /** methode s'excutant si l'on clique sur la surface de jeu. La methode determine ensuite ou est-ce que l'on cliquer
         * et fait les actions en consequence
         *
         */
        public void mouseClicked(MouseEvent eve) {
            // si on clique sur le bouton Al�atoire
            if( (eve.getSource() == boutonAleatoire) && (boutonAleatoire.isEnabled()==true) ) {
                //initialise le champ texte, apelle la m�thode d�buter, et initialise toutes les variables

                champTexte.setText(""+joueur1.getNom()+"placer votre bateau");
                //boutonAleatoire.setEnabled(false);

                //boutonCache.setEnabled(true);
                boutonCache.setText("AFFICHE");
                g.initMat();
                RAZ();
                initCase(g);
                activeGrille(g);
                //-----------------------Ajout automatique------------------------------------------
                posPa=new Position(0,0,1);
                posCr=new Position(0,0,1);
                posCt=new Position(0,0,1);
                posSm=new Position(0,0,1);
                posTp=new Position(0,0,1);
                //---------------------Met au hasard les bateaux------------------------------------------------------
                if(joueur1.getEtat()=="debut") {
                    joueur1.creerPartie(g,getPosPa(),getPosCr(),getPosCt(),getPosSm(),getPosTp());
                    //optionPane.showMessageDialog(null, "Position x="+getPosPa().getColonne()+" y= "+getPosPa().getLigne()+"repere= "+getPosPa().getRepere());
                }
                else if(joueur1.getEtat()=="fini") {
                    //removePosition();
                    posPa.setColonne(getPosPa().getColonne());
                    posPa.setLigne(getPosPa().getLigne());

                    posCr.setColonne(getPosCr().getColonne());
                    posCr.setLigne(getPosCr().getLigne());

                    posCt.setColonne(getPosCt().getColonne());
                    posCt.setLigne(getPosCt().getLigne());

                    posSm.setColonne(getPosSm().getColonne());
                    posSm.setLigne(getPosSm().getLigne());

                    posTp.setColonne(getPosTp().getColonne());
                    posTp.setLigne(getPosTp().getLigne());

                    optionPane.showMessageDialog(null,"Mandalo ato...");

                    joueur2.creerPartie(g,posPa,posCr,posCt,posSm,posTp);
                    //joueur2.creer(g);
                }
                //---------------------affiche les bateaux cach�s...------------------------------------------i
                afficheBateauCache();
            }
            // si on clique sur le bouton reset
            else if(eve.getSource()==boutonValider) {
                //je sauve sur la grille1 et je RAZ la grille de la classe GrilleFenetre
                joueur1.setEtat("fini");
                optionPane.showMessageDialog(null, "Au tour du joueur2 de placer ses bateaux...");
                setVisible(false);
            }
            // si on clique sur le bouton reset
            else if (eve.getSource() == boutonRetour) {
                //j'appelle la M�thode RAZ
                RAZ();
                //desactiveGrille(g);
                setVisible(false);
            }
            else if(eve.getSource()==boutonReset) {
                optionPane.showMessageDialog(null,"Ajouter votre bateau sur la case ou appuyez sur le bouton ALEATOIRE...");
                RAZ();
                removePosition();
                joueur1.setEtat("debut");
                //joueur2.setEtat("debut");
            }
            else if (eve.getSource() instanceof JLabel) // donc on a cliqu� sur un Label
            {
                for (int i = 0; i < 10; i++)
                    //je d�termine sur quelle Jlabel on a cliqu�
                    for (int j = 0; j < 10; j++)
                        if ( (eve.getSource() == mat[j][i]) && (g.getCase(j,i).getEtatCase()=="non_prise")  ) {
                            ligneClic = i+1;
                            colonneClic = j;
                            if(joueur1.getEtat()=="debut") {
                                char colChar=joueur1.intToChar(colonneClic);
                                champTexte.setText(joueur1.getNom()+" joue "+colChar+" "+ligneClic);
                                //champTexte.setText("Etat=="+g.getCase(j,i).getEtat()+",EtatCase== "+g.getCase(j,i).getEtatCase()+"EtatCache=="+g.getCase(j,i).getEtatCache());
                                //eto lay ovaina...
                                placement(joueur1,j,i);
                            }
                            else
                            if(joueur1.getEtat()=="fini") {
                                char colChar=joueur2.intToChar(colonneClic);
                                champTexte.setText(joueur2.getNom()+" joue "+colChar+" "+ligneClic);
                                placement(joueur2,j,i);
                            }
                        }
            }
        }
        //------------------------------------------Placement manuel----------------------------------------------------------------------------------
        public void placement(Joueur jo,int j,int i) {
            int repere=1;
            int joueur=1;
            if(joueur==1 || joueur==2) {
                int reponse=optionPane.showConfirmDialog( null,
                        "Veuillez choisir l'emplacement du bateau OK pour HORIZONTALE et ANNULER pour VERTICALE:",
                        "Question?",
                        JOptionPane.OK_CANCEL_OPTION);
	/*test si le bateau est d�ja plac� sinon place le prochain bateau
	if (g.getCase(j,i).getBateau() instanceof Porte_avions )*/
                if(testCasePa()==false) {
                    if(reponse==JOptionPane.OK_OPTION) {
                        repere=2;
                        jo.ajoutPorteAvions(g, j, i, repere);
                    }
                    else{
                        repere=1;
                        jo.ajoutPorteAvions(g, j, i, repere);
                    }
                    //position choisi par le joueur
                    posPa=new Position(j,i,repere);
                    //---------------------------
                    posPa.setColonne(j);
                    posPa.setLigne(i);
                    posPa.setRepere(repere);
                    afficheBateauCache();
                }
                else
                if(testCaseCr()==false) {
                    if(reponse==JOptionPane.OK_OPTION) {
                        repere=2;
                        jo.ajoutCroiseur(g, j, i, repere);
                    }
                    else{
                        repere=1;
                        jo.ajoutCroiseur(g, j, i, repere);
                    }
                    //position choisi par le joueur
                    posCr=new Position(j,i,repere);
                    //-----------------------------
                    posCr.setColonne(j);
                    posCr.setLigne(i);
                    posCr.setRepere(repere);
                    afficheBateauCache();
                }
                else
                if(testCaseCt()==false) {
                    if(reponse==JOptionPane.OK_OPTION) {
                        repere=2;
                        jo.ajoutContreTorpilleur(g, j, i, repere);
                    }
                    else{
                        repere=1;
                        jo.ajoutContreTorpilleur(g, j, i, repere);
                    }
                    //position choisi par le joueur
                    posCt=new Position(j,i,repere);
                    //-----------------------------
                    posCt.setColonne(j);
                    posCt.setLigne(i);
                    posCt.setRepere(repere);
                    afficheBateauCache();

                }
                else
                if(testCaseSm()==false) {
                    if(reponse==JOptionPane.OK_OPTION) {
                        repere=2;
                        jo.ajoutSousMarin(g, j, i, repere);
                    }
                    else{
                        repere=1;
                        jo.ajoutSousMarin(g, j, i, repere);
                    }
                    //position choisi par le joueur
                    posSm=new Position(j,i,repere);
                    //----------------------------
                    posSm.setColonne(j);
                    posSm.setLigne(i);
                    posSm.setRepere(repere);
                    afficheBateauCache();
                }
                else
                if(testCaseTp()==false) {
                    if(reponse==JOptionPane.OK_OPTION) {
                        repere=2;
                        jo.ajoutTorpilleur(g, j, i, repere);
                    }
                    else{
                        repere=1;
                        jo.ajoutTorpilleur(g, j, i, repere);
                    }
                    //position choisi par le joueur
                    posTp=new Position(j,i,repere);
                    //--------------------------------
                    posTp.setColonne(j);
                    posTp.setLigne(i);
                    posTp.setRepere(repere);
                    afficheBateauCache();
                }
                else
                {
                    optionPane.showMessageDialog(null, "Tous les Bateaux sont placés...");
                    joueur++;
                    //placement(jo,j,i);
                }
            }
            //joueur 1 a termin� son placement
            else {
                if(joueur>2)
                    optionPane.showMessageDialog(null, "Tous les Bateaux sont placés...Vous pouvez jouer...(--)");
            }
        }
        //--------------------------------------------------------------------------------------------------------------------------
        //Je remet tous les attributs de la classe a 0
        public void RAZ()
        {
            for (int ligne = 0; ligne < 10; ligne++)
                for (int colonne = 0; colonne < 10; colonne++) {
                    mat[colonne][ligne].setIcon(null);
                    g.getCase(colonne, ligne).setBateau(null);
                }
        }
        //Je remet tout les attributs de la classe a 0
        public void afficheBateauCache()
        {
            for (int ligne = 0; ligne < 10; ligne++)
                for (int colonne = 0; colonne < 10; colonne++) {
                    //String dossierIcone = "Icon/";
                    if(g.getCase(ligne,colonne).estOccupe()){
                        //mat[ligne][colonne].setIcon(new ImageIcon(dossierIcone +"SonicDG.gif"));
                        mat[ligne][colonne].setIcon(new ImageIcon(this.getClass().getResource("/ressources/SonicDG.gif") ) );
                        g.getCase(ligne, colonne).setEtatCase("prise");
                    }
                }
        }
        public boolean testCasePa() {
            boolean test=false;
            for(int i = 0; i<mat.length; i++){
                for(int j = 0; j<mat.length; j++){
                    if(g.getCase(i,j).getBateau() instanceof PorteAvions)
                    {
                        test=true;
                        break;
                    }
                }
            }
            return test;
        }
        public boolean testCaseCr() {
            boolean test=false;
            for(int i = 0; i<mat.length; i++){
                for(int j = 0; j<mat.length; j++){
                    if(g.getCase(i,j).getBateau() instanceof Croiseur)
                    {
                        test=true;
                        break;
                    }
                }
            }
            return test;
        }
        public boolean testCaseSm() {
            boolean test=false;
            for(int i = 0; i<mat.length; i++){
                for(int j = 0; j<mat.length; j++){
                    if(g.getCase(i,j).getBateau() instanceof SousMarin)
                    {
                        test=true;
                        break;
                    }
                }
            }
            return test;
        }
        public boolean testCaseTp() {
            boolean test=false;
            for(int i = 0; i<mat.length; i++){
                for(int j = 0; j<mat.length; j++){
                    if(g.getCase(i,j).getBateau() instanceof Torpilleur)
                    {
                        test=true;
                        break;
                    }
                }
            }
            return test;
        }

        public boolean testCaseCt() {
            boolean test=false;
            for(int i = 0; i<mat.length; i++){
                for(int j = 0; j<mat.length; j++){
                    if(g.getCase(i,j).getBateau() instanceof ContreTorpilleur)
                    {
                        test=true;
                        break;
                    }
                }
            }
            return test;
        }

        public void activeGrille(Grille g) {
            for(int i = 0; i<mat.length; i++){
                for(int j = 0; j<mat.length; j++){
                    if(g.getCase(i, j).getEtat()=="non_touche") {
                        g.getCase(i, j).setEtatCache("active");
                        mat[i][j].setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0),4));
                    }
                }
            }
        }
        public void desactiveGrille(Grille g) {
            for(int i = 0; i<mat.length; i++){
                for(int j = 0; j<mat.length; j++){
                    g.getCase(i, j).setEtatCache("desactive");
                    //String dossierIcone = "Icon/";
                    mat[i][j].setBorder(BorderFactory.createLineBorder(new Color(192, 192, 192),4));
                }
            }
        }
        public void initCase(Grille g) {
            for(int i = 0; i<mat.length; i++){
                //Affiche les chiffres verticale de la matrice
                for(int j = 0; j<mat.length; j++){
                    if(g.getCase(i,j).getEtatCache()=="desactive") {
                        //Charge les img.gif sur les JLabel
                        mat[i][j].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Casebleu.png") ) );
                    }
                }
            }
        }
    }
    public void afficheTouteCaseIcon() {
        //Affiche les icons sur la grille (bateaux...)
        for(int i = 0; i<mat.length; i++){
            //Affiche les chiffres verticale de la matrice
            for(int j = 0; j<mat.length; j++){
                //Charge les img.gif sur les JLabel
                mat[i][j].setIcon(new ImageIcon(this.getClass().getResource("/ressources/Casebleu.png") ) );
            }
        }
    }
}


