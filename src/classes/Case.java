package classes;
public class Case {
    private String etat;// touche ou non_touche
    private String etatCache;//active ou desactive
    private String etatCase;//prise ou non_prise
    private Bateau bateau;
    //private Position position;
    public String []enteteHorizontale;
    Case(){
    }
    public Bateau getBateau() {
        return bateau;
    }
    public void setBateau(Bateau b) {
        this.bateau = b;
    }
    public void setEtat(String e) {
        this.etat = e;
    }
    public void setEtatCase(String e) {
        this.etatCase = e;
    }
    public String getEtat() {
        return this.etat;
    }
    public String getEtatCache() {
        return this.etatCache;
    }
    public String getEtatCase() {
        return this.etatCase;
    }
    public void setEtatCache(String ec) {
        this.etatCache = ec;
    }
    public boolean estOccupe()
    {
        return (bateau != null);
    }
}

