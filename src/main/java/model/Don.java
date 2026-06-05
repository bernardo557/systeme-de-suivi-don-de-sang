package model;
import java.time.LocalDate;
public class Don {
    private int id;
    private LocalDate date;
    private String typeDon;
    private Donneur donneur;
    private Receveur receveur;
    public Don(int id,
               LocalDate date,
               String typeDon,
               Donneur donneur,
               Receveur receveur) {
        this.id = id;
        this.date = date;
        this.typeDon = typeDon;
        this.donneur = donneur;
        this.receveur = receveur;
    }
    @Override
    public String toString() {
        return "Don : " + typeDon +
                " | Date : " + date +
                " | Donneur : " + donneur.getNom();
    }
}
