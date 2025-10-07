package classes;

public class Position {
    /**
     * Numero de la ligne
     */
    private int ligne;
    /**
     * Numero de la colonne
     */
    private int colonne;
    /**
     * repere=1 pour verticale et repere=2 pour horizontale
     */
    private int repere;

    /*
     * Le numero de colonne corrspondant ˆ la coordonnŽes X et le numero de
     * ligne ˆ la coordonnŽes Y, je trouve plus naturel d'inscrire les positions
     * avec une notation X,Y. J'ai donc inverser ces deux param�tres.
     */
    /**
     * Constructeur de la classe position, sert a initialiser les deux parametre
     * d'une position, sa ligne et sa colonne
     *
     * @param prend
     *            en parametre le numero de colonne de la position
     * @param prend
     *            en parametre le numero de ligne de la position
     *
     */
    public Position(int colonne, int ligne,int repere) {
        this.ligne = ligne;
        this.colonne = colonne;
        this.repere =repere;
    }
    public int getLigne() {
        return ligne;
    }
    public int getColonne() {
        return colonne;
    }
    public int getRepere() {
        return repere;
    }
    public void setLigne(int ligne) {
        this.ligne = ligne;
    }
    public void setColonne(int colonne) {
        this.colonne = colonne;
    }
    public void setRepere(int repere) {
        this.repere = repere;
    }
    public boolean equals(Position position) {
        return position.getColonne() == this.getColonne()
                && position.ligne == this.ligne && position.repere == this.repere;
    }
}