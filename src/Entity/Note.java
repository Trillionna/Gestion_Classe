package Entity;

public class Note {
    private String matiere;
    private int valeur;

    public String getMatiere() {
        return this.matiere;
    }

    public int getValeur() {
        return this.valeur;
    }

    public void setMatiere(String matiere) {
        this.matiere = matiere;
    }

    public void setValeur(int valeur) {
        this.valeur = valeur;
    }

    public Note() {

    }

    public Note(String matiere, int valeur) {
        this.matiere = matiere;
        this.valeur = valeur;
    }

}
