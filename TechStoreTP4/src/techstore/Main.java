package techstore;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> noms = new ArrayList<>();
        ArrayList<Double> prix = new ArrayList<>();
        ArrayList<Long> quantites = new ArrayList<>();
        noms.add("Micro Casque 588 Filaire"); prix.add(59.0); quantites.add(10L);
        noms.add("Souris Logitech M185"); prix.add(35.0); quantites.add(15L);
        noms.add("Clavier Gamer RGB"); prix.add(120.0); quantites.add(5L);
        Stock stock = new Stock(noms, prix, quantites);

        int choix;
        do {
            System.out.println("\nGESTION DU STOCK TECHSTORE");
            System.out.println("0 - Ajouter un article");
            System.out.println("1 - Augmenter la quantité d'un article");
            System.out.println("2 - Modifier un article");
            System.out.println("3 - Supprimer un article");
            System.out.println("4 - Consulter le stock");
            System.out.println("5 - Quitter");
            System.out.print("Votre choix : ");
            try {
                choix = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException ex) {
                choix = -1;
            }
            try {
                switch (choix) {
                    case 0:
                        System.out.print("Nom : ");
                        String nom = sc.nextLine();
                        System.out.print("Prix (TND) : ");
                        double p = Double.parseDouble(sc.nextLine());
                        System.out.print("Quantité : ");
                        long q = Long.parseLong(sc.nextLine());
                        if (q < 0 || p < 0) {
                            System.out.println("Prix ou quantité invalide.");
                        } else {
                            stock.ajouterArticle(nom, p, q);
                            System.out.println("Article ajouté avec succès.");
                        }
                        break;
                    case 1:
                        System.out.print("Référence de l'article : ");
                        String ref = sc.nextLine().trim();
                        System.out.print("Quantité à ajouter : ");
                        long qa = Long.parseLong(sc.nextLine());
                        if (stock.trouverArticle(ref) == null) {
                            System.out.println("Article introuvable.");
                        } else if (stock.incrementerQuantiteArticle(ref, qa)) {
                            System.out.println("Quantité augmentée avec succès.");
                        } else {
                            System.out.println("Quantité invalide (doit être > 0).");
                        }
                        break;
                    case 2:
                        System.out.print("Référence de l'article à modifier : ");
                        String r = sc.nextLine().trim();
                        if (stock.trouverArticle(r) == null) {
                            System.out.println("Article introuvable.");
                            break;
                        }
                        System.out.print("Nouveau nom : ");
                        String nn = sc.nextLine();
                        System.out.print("Nouveau prix : ");
                        double np = Double.parseDouble(sc.nextLine());
                        System.out.print("Nouvelle quantité : ");
                        long nq = Long.parseLong(sc.nextLine());
                        if (np < 0 || nq < 0) {
                            System.out.println("Prix ou quantité invalide.");
                        } else {
                            stock.modifierArticle(r, nn, np, nq);
                            System.out.println("Article modifié avec succès.");
                        }
                        break;
                    case 3:
                        System.out.print("Référence de l'article à supprimer : ");
                        String rs = sc.nextLine().trim();
                        if (stock.supprimerArticle(rs)) {
                            System.out.println("Article supprimé avec succès.");
                        } else {
                            System.out.println("Article introuvable.");
                        }
                        break;
                    case 4:
                        if (stock.getArticleNb() == 0) {
                            System.out.println("Le stock est vide.");
                        } else {
                            System.out.println("Stock (" + stock.getArticleNb() + " articles) :");
                            System.out.print(stock);
                        }
                        break;
                    case 5:
                        System.out.println("Au revoir !");
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Saisie numérique invalide.");
            }
        } while (choix != 5);
        sc.close();
    }
}