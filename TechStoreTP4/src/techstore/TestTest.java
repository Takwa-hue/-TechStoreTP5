package techstore;

import java.util.Scanner;

public class TestTest {

    static int lireInt(Scanner sc) {
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { return -1; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stock stock = new Stock();
        stock.ajouterArticle("Micro Casque 588 Filaire", 59.0, 10);
        stock.ajouterArticle("Souris Logitech M185", 35.0, 15);
        stock.ajouterArticle("Clavier Gamer RGB", 120.0, 5);

        Adresse adr = new Adresse("Monastir", 5000);
        Administrateur gerant = new Administrateur("111", "Ben Ali", "Sami", adr, stock);
        Client client = new Client("222", "Trabelsi", "Sara", adr);

        int role;
        do {
            System.out.println("\n0 : Gérant\n1 : Client\n2 : Quitter");
            System.out.print("Votre choix : ");
            role = lireInt(sc);
            if (role == 0) menuGerant(sc, gerant);
            else if (role == 1) menuClient(sc, client, stock);
        } while (role != 2);
        sc.close();
    }

    static void menuGerant(Scanner sc, Administrateur g) {
        int c;
        do {
            System.out.println("\n--- GERANT ---");
            System.out.println("0 - Ajouter un article");
            System.out.println("1 - Augmenter la quantité");
            System.out.println("2 - Modifier un article");
            System.out.println("3 - Supprimer un article");
            System.out.println("4 - Consulter le stock");
            System.out.println("5 - Quitter");
            System.out.print("Votre choix : ");
            c = lireInt(sc);
            try {
                switch (c) {
                case 0:
                    System.out.print("Nom : "); String nom = sc.nextLine();
                    System.out.print("Prix : "); double p = Double.parseDouble(sc.nextLine());
                    System.out.print("Quantité : "); long q = Long.parseLong(sc.nextLine());
                    g.ajouterArticle(nom, p, q);
                    System.out.println("Article ajouté.");
                    break;
                case 1:
                    System.out.print("Référence : "); String r = sc.nextLine().trim();
                    System.out.print("Quantité à ajouter : "); long qa = Long.parseLong(sc.nextLine());
                    System.out.println(g.getStock().incrementerQuantiteArticle(r, qa)
                            ? "Quantité augmentée." : "Référence ou quantité invalide.");
                    break;
                case 2:
                    System.out.print("Référence : "); String rm = sc.nextLine().trim();
                    System.out.print("Nouveau nom : "); String nn = sc.nextLine();
                    System.out.print("Nouveau prix : "); double np = Double.parseDouble(sc.nextLine());
                    System.out.print("Nouvelle quantité : "); long nq = Long.parseLong(sc.nextLine());
                    System.out.println(g.modifierArticle(rm, nn, np, nq)
                            ? "Article modifié." : "Article introuvable.");
                    break;
                case 3:
                    System.out.print("Référence : "); String rs = sc.nextLine().trim();
                    System.out.println(g.supprimerArticle(rs)
                            ? "Article supprimé." : "Article introuvable.");
                    break;
                case 4:
                    g.afficherStock();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Choix invalide.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Saisie numérique invalide.");
            }
        } while (c != 5);
    }

    static void menuClient(Scanner sc, Client cl, Stock stock) {
        System.out.println("Bonjour cher/chère client(e)");
        int c;
        do {
            System.out.println("\n0 : Ajouter un article au panier");
            System.out.println("1 : Consulter mon panier");
            System.out.println("2 : Consulter les articles en stock");
            System.out.println("3 : Mettre à jour la quantité d'un article");
            System.out.println("4 : Supprimer un article du panier");
            System.out.println("5 : Finaliser la commande");
            System.out.println("6 : Annuler la commande");
            System.out.println("7 : Quitter");
            System.out.print("Votre choix : ");
            c = lireInt(sc);
            try {
                switch (c) {
                case 0:
                    System.out.print("Référence : "); String r = sc.nextLine().trim();
                    System.out.print("Quantité : "); long q = Long.parseLong(sc.nextLine());
                    System.out.println(cl.ajouterAuPanier(stock, r, q)
                            ? "Ajouté au panier." : "Référence ou quantité invalide.");
                    break;
                case 1:
                    cl.afficherMonPanier();
                    break;
                case 2:
                    System.out.print("1 : prix croissant, 2 : prix décroissant : ");
                    if (lireInt(sc) == 2) cl.afficherStockDecroissant(stock);
                    else cl.afficherStockCroissant(stock);
                    break;
                case 3:
                    System.out.print("Référence : "); String rm = sc.nextLine().trim();
                    System.out.print("Nouvelle quantité : "); long nq = Long.parseLong(sc.nextLine());
                    System.out.println(cl.mettreAjourQuantite(rm, nq)
                            ? "Quantité mise à jour." : "Référence ou quantité invalide.");
                    break;
                case 4:
                    System.out.print("Référence : "); String rs = sc.nextLine().trim();
                    System.out.println(cl.supprimerArticle(rs)
                            ? "Article supprimé du panier." : "Article introuvable.");
                    break;
                case 5:
                    cl.finaliserCommande(stock);
                    break;
                case 6:
                    cl.annulerCommande();
                    System.out.println("Commande annulée.");
                    break;
                case 7:
                    break;
                default:
                    System.out.println("Choix invalide.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Saisie numérique invalide.");
            }
        } while (c != 7);
    }
}
