package model;
public class Receveur {
    private int id;
    private String nom;
    private String besoin;
    private String detailsMedicaux;
    private boolean urgence;
    public Receveur(int id, String nom,
                    String besoin,
                    String detailsMedicaux,
                    boolean urgence) {
        this.id = id;
        this.nom = nom;
        this.besoin = besoin;
        this.detailsMedicaux = detailsMedicaux;
        this.urgence = urgence;
    }
    @Override
    public String toString() {
        return nom + " besoin : " + besoin;
    }
}
