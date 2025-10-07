package classes;

import graphiques.Plateau;
public class Joueur {
    private String nom;
    private String etat;// etat=soit debut ou fini
    public Joueur(String name,String et){
        nom=name;
        etat=et;
    }
    public String getNom() {
        return this.nom;
    }
    public String setNom(String n) {
        return nom=n;
    }

    public String getEtat() {
        return this.etat;
    }
    public String setEtat(String e) {
        return etat=e;
    }

    public int charToInt(char c) {
        int valeur=0;
        switch(c)
        {
            case 'A'|'a':
                valeur = 0;
                break;
            case 'B'|'b':
                valeur = 1;
                break;
            case 'C'|'c':
                valeur = 2;
                break;
            case 'D'|'d':
                valeur = 3;
                break;
            case 'E'|'e':
                valeur = 4;
                break;
            case 'F'|'f':
                valeur = 5;
                break;
            case 'G'|'g':
                valeur = 6;
                break;
            case 'H'|'h':
                valeur = 7;
                break;
            case 'I'|'i':
                valeur = 8;
                break;
            case 'J'|'j':
                valeur = 9;
                break;
        }
        return valeur;
    }
    public char intToChar(int nombre) {
        char valeur='A';
        switch(nombre)
        {
            case 0:
                valeur = 'A';
                break;
            case 1:
                valeur = 'B';
                break;
            case 2:
                valeur = 'C';
                break;
            case 3:
                valeur = 'D';
                break;
            case 4:
                valeur = 'E';
                break;
            case 5:
                valeur = 'F';
                break;
            case 6:
                valeur = 'G';
                break;
            case 7:
                valeur = 'H';
                break;
            case 8:
                valeur = 'I';
                break;
            case 9:
                valeur = 'J';
                break;
        }
        return valeur;
    }
    public void placeBateau(Grille g) {
        /*Place les bateaux sur la grille
         *  testCr si les cases propos�es sont vides sinon...
         */
        /*
         * -------------------------Place le bateau Croiseur---------------------------
         */
        if(g.testCr(g.getXcr(), g.getYcr(), g.getRepereCr())==true)
        {
            g.placeCroiseur(g.getXcr(),g.getYcr(), g.getRepereCr());
        }
        else
        {
            g.hasardCr();
            if(g.testCr(g.getXcr(), g.getYcr(), g.getRepereCr())==true)
                g.placeCroiseur(g.getXcr(),g.getYcr(), g.getRepereCr());
            else
            {
                g.hasardCr();
                if(g.testCr(g.getXcr(), g.getYcr(), g.getRepereCr())==true)
                    g.placeCroiseur(g.getXcr(),g.getYcr(), g.getRepereCr());
                else
                {
                    g.hasardCr();
                    g.placeCroiseur(g.getXcr(),g.getYcr(), g.getRepereCr());
                }
            }
        }
        /*
         * -------------------------Place le bateau ContreTorpilleur---------------------------
         */
        if(g.testCt(g.getXct(), g.getYct(), g.getRepereCt())==true)
        {
            g.placeContreTorpilleur(g.getXct(),g.getYct(), g.getRepereCt());
        }
        else
        {
            g.hasardCt();
            if(g.testCt(g.getXct(), g.getYct(), g.getRepereCt())==true)
                g.placeContreTorpilleur(g.getXct(),g.getYct(), g.getRepereCt());
            else
            {
                g.hasardCt();
                if(g.testCt(g.getXct(), g.getYct(), g.getRepereCt())==true)
                    g.placeContreTorpilleur(g.getXct(),g.getYct(), g.getRepereCt());
                else
                {
                    g.hasardCt();
                    g.placeContreTorpilleur(g.getXct(),g.getYct(), g.getRepereCt());
                }
            }
        }
        /*
         * -------------------------Place le bateau Sous Marin---------------------------
         */
        if(g.testSm(g.getXsm(), g.getYsm(), g.getRepereSm())==true)
        {
            g.placeSousMarin(g.getXsm(),g.getYsm(), g.getRepereSm());
        }
        else
        {
            g.hasardSm();
            if(g.testSm(g.getXsm(), g.getYsm(), g.getRepereSm())==true)
                g.placeSousMarin(g.getXsm(),g.getYsm(), g.getRepereSm());
            else
            {
                g.hasardSm();
                if(g.testSm(g.getXsm(), g.getYsm(), g.getRepereSm())==true)
                    g.placeSousMarin(g.getXsm(),g.getYsm(), g.getRepereSm());
                else
                {
                    g.hasardSm();
                    if(g.testSm(g.getXsm(), g.getYsm(), g.getRepereSm())==true)
                        g.placeSousMarin(g.getXsm(),g.getYsm(), g.getRepereSm());
                    else
                    {
                        g.hasardSm();
                        g.placeSousMarin(g.getXsm(),g.getYsm(), g.getRepereSm());
                    }
                }
            }
        }
        /*
         * -------------------------Place le bateau Torpilleur---------------------------
         */
        if(g.testTp(g.getXtp(), g.getYtp(), g.getRepereTp())==true)
        {
            g.placeTorpilleur(g.getXtp(),g.getYtp(), g.getRepereTp());
        }
        else
        {
            g.hasardTp();
            if(g.testTp(g.getXtp(), g.getYtp(), g.getRepereTp())==true)
                g.placeTorpilleur(g.getXtp(),g.getYtp(), g.getRepereTp());
            else
            {
                g.hasardTp();
                if(g.testTp(g.getXtp(), g.getYtp(), g.getRepereTp())==true)
                    g.placeTorpilleur(g.getXtp(),g.getYtp(), g.getRepereTp());
                else
                {
                    g.hasardTp();
                    if(g.testTp(g.getXtp(), g.getYtp(), g.getRepereTp())==true)
                        g.placeTorpilleur(g.getXtp(),g.getYtp(), g.getRepereTp());
                    else
                    {
                        g.hasardTp();
                        if(g.testTp(g.getXtp(), g.getYtp(), g.getRepereTp())==true)
                            g.placeTorpilleur(g.getXtp(),g.getYtp(), g.getRepereTp());
                        else
                        {
                            g.hasardTp();
                            g.placeTorpilleur(g.getXtp(),g.getYtp(), g.getRepereTp());
                        }
                    }
                }
            }
        }
    }
    public void creerPartie(Grille g,Position pPa,Position pCr,Position pCt,Position pSm,Position pTp) {
        g.initMat();
        //met au hasard les bateaux sur la grille
        g.hasard();
        //------------je place le porte_avions sur la grille en premier lieu---------------

        g.placePorteAvions(g.getXpa(),g.getYpa(), g.getReperePa());
        // je r�cupere les donn�es au hasard et je les place dans la classe position(setPosition()...)
        pPa.setColonne(g.getXpa());
        pPa.setLigne(g.getYpa());
        pPa.setRepere(g.getReperePa());
        //---------------------------les autres apr�s...----------------------------
        placeBateau(g);
        //r�cupere les variables donn�es au hasard et affecter � la classe position
        pCr.setColonne(g.getXcr());
        pCr.setLigne(g.getYcr());
        pCr.setRepere(g.getRepereCr());

        pCt.setColonne(g.getXct());
        pCt.setLigne(g.getYct());
        pCt.setRepere(g.getRepereCt());

        pSm.setColonne(g.getXsm());
        pSm.setLigne(g.getYsm());
        pSm.setRepere(g.getRepereSm());

        pTp.setColonne(g.getXtp());
        pTp.setLigne(g.getYtp());
        pTp.setRepere(g.getRepereTp());
    }
    public void creer(Grille g) {
        g.initMat();
        //met au hasard les bateaux sur la grille
        g.hasard();
        //------------je place le porte_avions sur la grille en premier lieu---------------
        g.placePorteAvions(g.getXpa(),g.getYpa(), g.getReperePa());
        // je r�cupere les donn�es au hasard et je les place dans la classe position(setPosition()...)
        //---------------------------les autres apr�s...----------------------------
        placeBateau(g);
    }
    public void ajoutPorteAvions(Grille g,int X,int Y,int repere) {
        g.initMat();
        //------------le joueur place manuellement le le porte_avions sur la grille en premier lieu---------------
        g.placePorteAvions(X,Y,repere);
        //---------------------------les autres apr�s...----------------------------
        //placeBateau(g);
    }
    public void ajoutCroiseur(Grille g,int X,int Y,int repere) {
        g.initMat();
        //------------le joueur place manuellement le Croiseur sur la grille ---------------
        g.placeCroiseur(X, Y, repere);
    }
    public void ajoutContreTorpilleur(Grille g,int X,int Y,int repere) {
        g.initMat();
        //------------le joueur place manuellement le Contre_torpilleur sur la grille ---------------
        g.placeContreTorpilleur(X, Y, repere);
    }
    public void ajoutSousMarin(Grille g,int X,int Y,int repere) {
        g.initMat();
        //------------le joueur place manuellement le Sous_Marin sur la grille ---------------
        g.placeSousMarin(X, Y, repere);
    }
    public void ajoutTorpilleur(Grille g,int X,int Y,int repere) {
        g.initMat();
        //------------le joueur place manuellement le Torpilleur sur la grille ---------------
        g.placeTorpilleur(X, Y, repere);
    }
    public void tireSurGrille(Grille g,int x, int y) {
        g.tire(x, y);
    }
}

