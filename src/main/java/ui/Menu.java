package ui;

import model.Donneur;
import model.TypeDeSang;
import service.GestionDonneur;
import data.DonneurDAO;

import java.util.Scanner;

public class Menu {

    private GestionDonneur gestion = new GestionDonneur();

    public void afficherMenu() {

        Scanner sc = new Scanner(System.in);
        int choix = 0;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Ajouter donneur");
            System.out.println("2. Afficher donneurs");
            System.out.println("3. Rechercher donneur");
            System.out.println("4. Supprimer donneur");
            System.out.println("5. Modifier téléphone");
            System.out.println("6. Quitter");

            boolean saisieValide = false;

            while (!saisieValide) {

                try {

                    System.out.print("Choix : ");
                    choix = sc.nextInt();
                    sc.nextLine();

                    saisieValide = true;

                } catch (java.util.InputMismatchException e) {

                    System.out.println("Erreur : veuillez saisir un entier.");

                    sc.nextLine(); // supprimer la valeur incorrecte
                }
            }

            switch (choix) {

                case 1:

                    System.out.print("Nom & Prenom: ");
                    String nom = sc.nextLine();

                    String email = "";
                    boolean emailValide = false;

                    while (!emailValide) {

                        System.out.print("Email (laisser vide si aucun) : ");
                        email = sc.nextLine().trim();

                        // Cas où l'utilisateur ne saisit rien
                        if (email.isEmpty()) {

                            System.out.print("Voulez-vous passer sans renseigner le mail ? (oui/non) : ");
                            String reponse = sc.nextLine();

                            if (reponse.equalsIgnoreCase("oui")) {
                                email = "Non renseigné";
                                emailValide = true;
                            }

                        }
                        // Cas où l'email est valide
                        else if (email.matches("^[A-Za-z0-9._%+-]+@gmail\\.com$")) {

                            emailValide = true;

                        }
                        // Cas où l'email est incorrect
                        else {

                            System.out.println("Erreur : veuillez entrer une adresse Gmail valide.");
                        }
                    }

                    System.out.print("Téléphone : ");
                    String tel = sc.nextLine();

                    TypeDeSang type = null;
                    boolean groupeValide = false;

                    while (!groupeValide) {

                        System.out.print("Groupe sanguin : ");
                        String gs = sc.nextLine().trim().toUpperCase();

                        try {

                            switch (gs) {

                                case "A+":
                                    type = TypeDeSang.A_POSITIF;
                                    break;
                                case "A-":
                                    type = TypeDeSang.A_NEGATIF;
                                    break;
                                case "B+":
                                    type = TypeDeSang.B_POSITIF;
                                    break;
                                case "B-":
                                    type = TypeDeSang.B_NEGATIF;
                                    break;
                                case "AB+":
                                    type = TypeDeSang.AB_POSITIF;
                                    break;
                                case "AB-":
                                    type = TypeDeSang.AB_NEGATIF;
                                    break;
                                case "O+":
                                    type = TypeDeSang.O_POSITIF;
                                    break;
                                case "O-":
                                    type = TypeDeSang.O_NEGATIF;
                                    break;

                                default:
                                    type = TypeDeSang.valueOf(gs);
                            }

                            groupeValide = true;

                        } catch (IllegalArgumentException e) {

                            System.out.println("Groupe sanguin invalide !");
                            System.out.println("Valeurs acceptées :");
                            System.out.println("A+, A-, B+, B-, AB+, AB-, O+, O-");
                            System.out.println("ou");
                            System.out.println("A_POSITIF, A_NEGATIF, B_POSITIF, B_NEGATIF, AB_POSITIF, AB_NEGATIF, O_POSITIF, O_NEGATIF");
                        }
                    }

                    Donneur d = new Donneur(nom, email, tel, type);

                    DonneurDAO dao = new DonneurDAO();

                    if (dao.ajouterDonneur(d)) {
                        System.out.println("Donneur enregistré dans MySQL !");
                    } else {
                        System.out.println("Erreur lors de l'enregistrement.");
                    }

                    gestion.ajouterDonneur(d);
                    gestion.sauvegarderDansBaseDeDonnees(d);

                    System.out.println("Donneur ajouté !");
                    break;

                case 2:
                    gestion.afficherDonneurs();
                    break;

                case 3:
                    System.out.print("ID : ");
                    int idR = sc.nextInt();

                    Donneur dR = gestion.rechercherParId(idR);

                    if (dR != null) {
                        System.out.println(dR);
                    } else {
                        System.out.println("Donneur introuvable");
                    }
                    break;

                case 4:
                    System.out.print("ID : ");
                    int idS = sc.nextInt();

                    if (gestion.supprimerDonneur(idS)) {
                        System.out.println("Donneur supprimé");
                    } else {
                        System.out.println("Donneur introuvable");
                    }
                    break;

                case 5:
                    System.out.print("ID : ");
                    int idM = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nouveau téléphone : ");
                    String tel2 = sc.nextLine();

                    if (gestion.modifierTelephone(idM, tel2)) {
                        System.out.println("Téléphone modifié");
                    } else {
                        System.out.println("Donneur introuvable");
                    }
                    break;
                case 6:
                    System.out.println("Au revoir");
                    break;

                default:
                    System.out.println("Choix invalide");
            }

        } while (choix != 3);
    }
}