package Entity;

import java.time.LocalDate;

public class Etudiant {
    private String nom;
    private String prenom;
    private int age;
    private LocalDate dateNaissance;

    public String getNom() {
        return this.nom;
    }

    public int getAge() {
        return this.age;
    }

    public LocalDate getdateNaissance() {
        return this.dateNaissance;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setdateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Etudiant(String nom, String prenom, int age, LocalDate dateNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.dateNaissance = dateNaissance;
    }
}
