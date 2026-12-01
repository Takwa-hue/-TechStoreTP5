package techstore;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
public class Client extends Personne {
    private ArrayList<Element> panier;
    private static int idFacture = 0;

    public Client(String cin, String nom, String prenom, Adresse adresse,
            ArrayList<Element> panier) {
        super(cin, nom, prenom, adresse);
        this.panier = panier;
    }

    public Client(String cin, String nom, String prenom, Adresse adresse) {
        this(cin, nom, prenom, adresse, new ArrayList<>());
    }

    public ArrayList<Element> getPanier() { return panier; }
    public void setPanier(ArrayList<Element> panier) { this.panier = panier; }

    public Element trouverArticle(String reference) {
        for (Element e : panier) {
            if (e.getReferenceArticle().equals(reference)) return e;
        }
        return null;
    }

    public boolean ajouterAuPanier(Stock stock, String reference, long quantite) {
        Element enStock = stock.trouverArticle(reference);
        if (enStock == null || quantite <= 0 || quantite > enStock.getQuantite())
            return false;
        Element dansPanier = trouverArticle(reference);
        if (dansPanier != null) {
            if (dansPanier.getQuantite() + quantite > enStock.getQuantite()) return false;
            dansPanier.incrementerQuantite(quantite);
        } else {
            panier.add(new Element(enStock.getArticle(), quantite));
        }
        return true;
    }

    public boolean mettreAjourQuantite(String reference, long nouvelleQuantite) {
        Element e = trouverArticle(reference);
        if (e == null || nouvelleQuantite <= 0) return false;
        e.setQuantite(nouvelleQuantite);
        return true;
    }

    public boolean supprimerArticle(String reference) {
        Element e = trouverArticle(reference);
        if (e == null) return false;
        panier.remove(e);
        return true;
    }

    public void annulerCommande() {
        panier.clear();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Client " + super.toString() + "\nPanier :\n");
        for (Element e : panier) sb.append(e).append("\n");
        return sb.toString();
    }

    public void afficherMonPanier() {
        System.out.println(this);
    }

    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    double genererFacture() {
        double total = 0;
        String facture = "Article\tQuantite\tPrix unitaire\n";
        String path = "C:/Users/HP/factures/";
        new File(path).mkdirs();
        String file = path + "Facture_" + idFacture + ".txt";
        for (Element e : getPanier()) {
            total += e.getPrixArticle() * e.getQuantite();
            facture += e.getReferenceArticle() + "\t\t\t" + e.getQuantite()
                    + "\t\t\t" + e.getPrixArticle() + "\n";
        }
        facture += "\n------------------------------\n\t\tTotal:\t" + total;
        try {
            BufferedWriter br = new BufferedWriter(new FileWriter(file));
            br.write(facture + "\n\n");
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        idFacture++;
        return total;
    }

    public double finaliserCommande(Stock stock) {
        if (panier.isEmpty()) {
            System.out.println("Panier vide.");
            return 0;
        }
        double total = genererFacture();
        System.out.println("Total de l'achat : " + total + " TND");
        for (Element e : panier) {
            Element enStock = stock.trouverArticle(e.getReferenceArticle());
            if (enStock != null) enStock.decrementerQuantite(e.getQuantite());
        }
        panier.clear();
        return total;
    }
}