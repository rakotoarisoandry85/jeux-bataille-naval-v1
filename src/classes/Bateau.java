package classes;

public abstract class Bateau {
    private String nom; /*  la taille du bateau */
    private int taille;
    public Bateau(String n,int t) {
        setNom(n);
        setTaille(t);
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getTaille() {
        return taille;
    }

    public void setTaille(int taille) {
        this.taille = taille;
    }
}
