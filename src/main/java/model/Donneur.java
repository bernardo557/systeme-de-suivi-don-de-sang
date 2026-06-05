package model;

import java.util.ArrayList;
import java.util.List;



public class Donneur {

    private static int compteur = 1;

    private int id;
    private String nom;
    private String sexe;
    private int age;
    private String profession;
    private String email;
    private String telephone;
    private TypeDeSang groupeSanguin;
    private List<Don> historiqueDons;

    private String dateEnregistrement;

    public String getDateEnregistrement() {
        return dateEnregistrement;
    }

    public void setDateEnregistrement(String dateEnregistrement) {
        this.dateEnregistrement = dateEnregistrement;
    }

    public Donneur(String nom,
                   String email,
                   String telephone,
                   TypeDeSang groupeSanguin) {

        this.id = compteur++;
        this.nom = nom;
        this.email = email;
        this.telephone = telephone;
        this.groupeSanguin = groupeSanguin;

        historiqueDons = new ArrayList<>();
    }
    public Donneur(int id,
                   String nom,
                   String email,
                   String telephone,
                   TypeDeSang groupeSanguin) {

        this.id = id;
        this.nom = nom;
        this.email = email;
        this.telephone = telephone;
        this.groupeSanguin = groupeSanguin;

        historiqueDons = new ArrayList<>();
    }
    public Donneur(int id,
                   String nom,
                   String sexe,
                   int age,
                   String profession,
                   String email,
                   String telephone,
                   TypeDeSang groupeSanguin) {

        this.id = id;
        this.nom = nom;
        this.sexe = sexe;
        this.age = age;
        this.profession = profession;
        this.email = email;
        this.telephone = telephone;
        this.groupeSanguin = groupeSanguin;

        historiqueDons = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getSexe() {
        return sexe;
    }
    public int getAge() {
        return age;
    }
    public String getProfession() {
        return profession;
    }
    public void setSexe(String sexe) {
        this.sexe = sexe;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setProfession(String profession) {
        this.profession = profession;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setGroupeSanguin(TypeDeSang groupeSanguin) {
        this.groupeSanguin = groupeSanguin;
    }

    public TypeDeSang getGroupeSanguin() {
        return groupeSanguin;
    }

    public void ajouterDon(Don don) {
        historiqueDons.add(don);
    }

    @Override
    public String toString() {
        return "ID : " + id +
                " | Nom : " + nom +
                " | Groupe : " + groupeSanguin;
    }

}