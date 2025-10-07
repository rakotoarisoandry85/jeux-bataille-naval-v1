package classes;

import graphiques.Plateau;

public class Grille {
    /*
     * MATRICE DE LA GRILLE
     */
    private Case [][]mat;
    private int Xpa,Ypa,Xcr,Ycr,Xct,Yct,Xsm,Ysm,Xtp,Ytp,reperePa,repereCr,repereCt,repereSm,repereTp;
    private String []enteteHorizontale ={"A","B","C","D","E","F","G","H","I","J"};
    private String []enteteVerticale={" 1"," 2"," 3"," 4"," 5"," 6"," 7"," 8"," 9","10"};
    private  int compteur;//compteur de tous les bateaux
    private  int cptPa; //cptPa:compteur de la longueur du Porte avions
    private  int cptCr;  //cptPa:compteur de la longueur du Croiseur
    private  int cptCt;	//cptPa:compteur de la longueur du Contre torpilleur
    private  int cptSm; //cptPa:compteur de la longueur du Sous marin
    private  int cptTo; //cptPa:compteur de la longueur du Torpilleur
    /*
     * Constructeur
     */
    public Grille() {
        mat=new Case[10][10];
        enteteHorizontale=new String[10];
        for(int i=0;i<mat.length;i++)
            for(int j=0;j<mat.length;j++)
                mat[i][j]=new Case();
    }
    // M�thodes set
    public int setXpa(int x) {
        Xpa=x;
        return Xpa;
    }
    public int setYpa(int y) {
        Ypa=y;
        return Ypa;
    }
    public int setXcr(int x) {
        Xcr=x;
        return Xcr;
    }
    public int setYcr(int y) {
        Ycr=y;
        return Ycr;
    }
    public int setXct(int x) {
        Xct=x;
        return Xct;
    }
    public int setYct(int y) {
        Yct=y;
        return Yct;
    }
    public int setXsm(int x) {
        Xsm=x;
        return Xsm;
    }
    public int setYsm(int y) {
        Ysm=y;
        return Ysm;
    }
    public int setXtp(int x) {
        Xtp=x;
        return Xtp;
    }
    public int setYtp(int y) {
        Ytp=y;
        return Ytp;
    }
    public int setReperePa(int rp) {
        reperePa=rp;
        return reperePa;
    }
    public int setRepereCr(int cr) {
        repereCr=cr;
        return repereCr;
    }
    public int setRepereCt(int ct) {
        repereCt=ct;
        return repereCt;
    }
    public int setRepereSm(int sm) {
        repereSm=sm;
        return repereSm;
    }
    public int setRepereTp(int tp) {
        repereTp=tp;
        return repereTp;
    }
    /*
     * 			M�thodes get
     */
    public int getXpa() {
        return Xpa;
    }
    public int getYpa() {
        return Ypa;
    }
    public int getXcr() {
        return Xcr;
    }
    public int getYcr() {
        return Ycr;
    }
    public int getXct() {
        return Xct;
    }
    public int getYct() {
        return Yct;
    }
    public int getXsm() {
        return Xsm;
    }
    public int getYsm() {
        return Ysm;
    }
    public int getXtp() {
        return Xtp;
    }
    public int getYtp() {
        return Ytp;
    }
    public int getReperePa() {
        return reperePa;
    }
    public int getRepereCr() {
        return repereCr;
    }
    public int getRepereCt() {
        return repereCt;
    }
    public int getRepereSm() {
        return repereSm;
    }
    public int getRepereTp() {
        return repereTp;
    }
    public int getCompteur() {
        return compteur;
    }
    public void compteurRAZ() {
        compteur=0;
        cptPa=0;
        cptCr=0;
        cptSm=0;
        cptCt=0;
        cptTo=0;
    }
    public Case getCase(int x,int y) {
        return mat[x][y];
    }
    //Met au hasard les coordon�es des bateaux (x,y)
    public void hasardPa() {
        setReperePa((int)(Math.random() * (2) + 1));
        /*pour horizontale pas plus de 9 la valeur de X pour le Porte_avions
         * Horizontale: X={0-9}
         * pour Verticale pas plus de 5 la valeur de Y pour le Porte_avions
         * Verticale:Y={0-5}
         */

        /*pour horizontale pas plus de 5 la valeur de X pour le Porte_avions
         * Horizontale: X={0-5}
         * pour verticale pas plus de 9 la valeur de Y pour le Porte_avions
         * Verticale:Y={0-9}
         */
        if (getReperePa()==1) {
            setXpa( (int)(Math.random() * (10) + 0) ) ;
            setYpa( (int)(Math.random() * (6) + 0) );
        }
        else if(getReperePa()==2) {
            setXpa ( (int)(Math.random() * (6) + 0) );
            setYpa ( (int)(Math.random() * (10) + 0) );
        }
    }
    public void hasardCr() {
        setRepereCr((int)(Math.random() * (2) + 1));
        if (getRepereCr()==1) {
            setXcr( (int)(Math.random() * (10) + 0) );
            setYcr( (int)(Math.random() * (7) + 0) );
        }
        else if(getRepereCr()==2) {
            setXcr( (int)(Math.random() * (7) + 0) );
            setYcr( (int)(Math.random() * (10) + 0) );
        }
    }
    public void hasardCt() {
        setRepereCt((int)(Math.random() * (2) + 1));
        if (getRepereCt()==1) {
            setXct( (int)(Math.random() * (10) + 0) );
            setYct( (int)(Math.random() * (7) + 0) );
        }
        else if(getRepereCt()==2) {
            setXct( (int)(Math.random() * (7) + 0) );
            setYct( (int)(Math.random() * (10) + 0) );
        }
    }
    public void hasardSm() {
        setRepereSm((int)(Math.random() * (2) + 1));
        if (getRepereSm()==1) {
            setXsm( (int)(Math.random() * (10) + 0) );
            setYsm( (int)(Math.random() * (7) + 0) );
        }
        else if(getRepereSm()==2) {
            setXsm( (int)(Math.random() * (7) + 0) );
            setYsm( (int)(Math.random() * (10) + 0) );
        }
    }
    public void hasardTp() {
        setRepereTp((int)(Math.random() * (2) + 1));
        if (getRepereTp()==1) {
            setXtp( (int)(Math.random() * (10) + 0) );
            setYtp( (int)(Math.random() * (8) + 0) );
        }
        else if(getRepereSm()==2) {
            setXtp( (int)(Math.random() * (8) + 0) );
            setYtp( (int)(Math.random() * (10) + 0) );
        }
    }
    public void hasard() {
        hasardPa();
        hasardCr();
        hasardCt();
        hasardSm();
        hasardTp();
    }
    //Ajout des bateaux sur la grille dont les coordonn�es donn�es
    public void addPorteAvions(int x,int y) {
        getCase(x,y).setBateau(new PorteAvions(5));
    }
    public void addCroiseur(int x,int y) {
        getCase(x,y).setBateau(new Croiseur(4));
    }
    public void addContreTorpilleur(int x,int y) {
        getCase(x,y).setBateau(new ContreTorpilleur(3));
    }
    public void addSousMarin(int x,int y) {
        getCase(x,y).setBateau(new SousMarin(3));
    }
    public void addTorpilleur(int x,int y) {
        getCase(x,y).setBateau(new Torpilleur(2));
    }
    /*test toutes les cases avant d'ajouter le bateau
     * 			testCr:teste pour le bateau Croiseur
     */
    public boolean testCr(int x,int y,int repere) {
        //si
        boolean t=true;
        if(repere==1) {
            for(int i=y;i<(y+4);i++) {
                if(getCase(x,i).estOccupe())
                {
                    t=false;
                    break;
                }
                else
                    t=true;
            }
        }
        else if(repere==2){

            for(int i=x;i<(x+4);i++) {
                if(getCase(i,y).estOccupe())
                {
                    t=false;
                    break;
                }
                else
                    t=true;
            }
        }
        return t;
    }
    //testCt:teste pour le bateau Contre_Torpilleur
    public boolean testCt(int x,int y,int repere) {
        boolean t=true;
        if(repere==1) {
            for(int i=y;i<(y+3);i++) {
                if(getCase(x,i).estOccupe())
                {
                    t=false;
                    break;
                }
                else
                    t=true;
            }
        }
        else if(repere==2){
            for(int i=x;i<(x+3);i++) {
                if(getCase(i,y).estOccupe())
                {
                    t=false;
                    break;
                }
                else
                    t=true;
            }
        }
        return t;
    }
    //testSm:teste pour le Sous marin
    public boolean testSm(int x,int y,int repere) {
        boolean t=true;
        if(repere==1) {
            for(int i=y;i<(y+3);i++) {
                if(getCase(x,i).estOccupe())
                {
                    t=false;
                    break;
                }
                else
                    t=true;
            }
        }
        else if(repere==2){
            for(int i=x;i<(x+3);i++) {
                if(getCase(i,y).estOccupe())
                {
                    t=false;
                    break;
                }
                else
                    t=true;
            }
        }
        return t;
    }
    //testTp:teste pour le bateau Torpilleur
    public boolean testTp(int x,int y,int repere) {
        boolean t=true;
        if(repere==1) {
            for(int i=y;i<(y+2);i++) {
                if(getCase(x,i).estOccupe())
                {
                    t=false;
                    break;
                }
                else
                    t=true;
            }
        }
        else if(repere==2){
            for(int i=x;i<(x+2);i++) {
                if(getCase(i,y).estOccupe())
                {
                    t=false;
                    break;
                }
                else
                    t=true;
            }
        }
        return t;
    }
    //place les bateaux sur la grille verticale ou horizontale
    public void placePorteAvions(int x,int y,int repere ) {
        if (getCase(x,y).getBateau()==null)
        {
            //horizontale
            if(repere==1){
                for(int i=y;i<(y+5);i++) {
                    addPorteAvions(x,i);
                    //getCase(x,i).setEtatCase("prise");
                }
            }
            //verticale
            else if(repere==2){
                for(int i=x;i<(x+5);i++) {
                    addPorteAvions(i,y);
                    //getCase(x,i).setEtatCase("prise");
                }
            }
        }
    }
    //place les bateaux sur la grille verticale ou horizontale
    public void placeCroiseur(int x,int y,int repere ) {
        if (getCase(x,y).getBateau()==null)
        {
            //horizontale
            if(repere==1){
                if(getCase(x,y).getBateau()==null)
                    for(int i=y;i<(y+4);i++) {
                        addCroiseur(x,i);

                    }
            }
            //verticale
            else if(repere==2){
                if(getCase(x,y).getBateau()==null)
                    for(int i=x;i<(x+4);i++)
                    {
                        addCroiseur(i,y);
                    }
            }
        }
    }
    //place les bateaux sur la grille verticale ou horizontale
    public void placeContreTorpilleur(int x,int y,int repere ) {
        //if (!getCase(x,y).equals(null))
        if (getCase(x,y).getBateau()==null)
        {
            //horizontale
            if(repere==1){
                for(int i=y;i<(y+3);i++) {
                    addContreTorpilleur(x,i);
                }
            }
            //verticale
            else if(repere==2){
                for(int i=x;i<(x+3);i++) {
                    addContreTorpilleur(i,y);
                }
            }
        }
    }
    //place les bateaux sur la grille verticale ou horizontale
    public void placeSousMarin(int x,int y,int repere ) {
        if (getCase(x,y).getBateau()==null)
        {
            //horizontale
            if(repere==1){
                for(int i=y;i<(y+3);i++) {
                    addSousMarin(x,i);
                }
            }
            //verticale
            else if(repere==2){
                for(int i=x;i<(x+3);i++) {
                    addSousMarin(i,y);
                }
            }
        }
    }
    //place les bateaux sur la grille verticale ou horizontale
    public void placeTorpilleur(int x,int y,int repere ) {
        //horizontale
        if(repere==1){
            for(int i=y;i<(y+2);i++) {
                addTorpilleur(x,i);
            }
        }
        //verticale
        else if(repere==2){
            for(int i=x;i<(x+2);i++) {
                addTorpilleur(i,y);
            }
        }
    }
    public void tire(int x,int y) {
        if( (getCase(x,y).getBateau() instanceof PorteAvions ) | (getCase(x,y).getBateau() instanceof Croiseur ) | (getCase(x,y).getBateau() instanceof SousMarin ) |(getCase(x,y).getBateau() instanceof ContreTorpilleur ) | (getCase(x,y).getBateau() instanceof Torpilleur ) && (getCase(x, y).getEtat()=="non_touche")  ){

            //Navale.champTexte.setText("Un bateau touch�");
            //Navale.optionPane.showMessageDialog(null, "Un Bateau touch�... "," ",Navale.optionPane.INFORMATION_MESSAGE);
            compteur++;
            //Navale.champTexte.setText("Un bateau touch�... compteur="+compteur);
            //---------------------------------------------------------------
            if (getCase(x,y).getBateau().getNom().equals("Porte_avions")) {
                int taille=getCase(x,y).getBateau().getTaille();
                String nom=getCase(x,y).getBateau().getNom();
                cptPa++;
                if(cptPa==taille) {
                    Plateau.optionPane.showMessageDialog(null," "+nom+" touché coulé"  ,"Information Bateau!!! ",Plateau.optionPane.INFORMATION_MESSAGE);
                }
            }
            //---------------------------------------------------------------
            if (getCase(x,y).getBateau().getNom().equals("Croiseur")) {
                int taille=getCase(x,y).getBateau().getTaille();
                String nom=getCase(x,y).getBateau().getNom();
                cptCr++;
                if(cptCr==taille) {
                    Plateau.optionPane.showMessageDialog(null," "+nom+" touch� coul�"  ,"Information Bateau!!! ",Plateau.optionPane.INFORMATION_MESSAGE);
                }
            }
            //---------------------------------------------------------------
            if (getCase(x,y).getBateau().getNom().equals("Contre_torpilleur")) {
                int taille=getCase(x,y).getBateau().getTaille();
                String nom=getCase(x,y).getBateau().getNom();
                cptCt++;
                if(cptCt==taille) {
                    Plateau.optionPane.showMessageDialog(null," "+nom+" touch� coul�"  ,"Information Bateau!!! ",Plateau.optionPane.INFORMATION_MESSAGE);
                }
            }
            //---------------------------------------------------------------
            if (getCase(x,y).getBateau().getNom().equals("Sous_marin")) {
                int taille=getCase(x,y).getBateau().getTaille();
                String nom=getCase(x,y).getBateau().getNom();
                cptSm++;
                if(cptSm==taille) {
                    Plateau.optionPane.showMessageDialog(null," "+nom+" touch� coul�"  ,"Information Bateau!!! ",Plateau.optionPane.INFORMATION_MESSAGE);
                }
            }
            //---------------------------------------------------------------
            if (getCase(x,y).getBateau().getNom().equals("Torpilleur")) {
                int taille=getCase(x,y).getBateau().getTaille();
                String nom=getCase(x,y).getBateau().getNom();
                cptTo++;
                if(cptTo==taille) {
                    Plateau.optionPane.showMessageDialog(null," "+nom+" touch� coul�"  ,"Information Bateau!!! ",Plateau.optionPane.INFORMATION_MESSAGE);
                }
            }
        }
    }
    public void initMat() {
        for(int i = 0; i<mat.length; i++){
            for(int j = 0; j<mat.length; j++){
                getCase(i,j).setEtat("non_touche");
                getCase(i,j).setEtatCache("desactive");
                getCase(i,j).setEtatCase("non_prise");
            }
        }
    }
    public String getEnteteHorizontale(int x) {
        String []tab ={"   A","B","C","D","E","F","G","H","I","J"};
        for(int i=0;i<tab.length;i++)
        {
            enteteHorizontale[i]=tab[i];
        }
        return enteteHorizontale[x];
    }
}

