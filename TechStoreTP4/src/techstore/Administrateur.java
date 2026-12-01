package techstore;

public class Administrateur extends Personne {
    private Stock stock;

    public Administrateur(String cin, String nom, String prenom, Adresse adresse) {
        super(cin, nom, prenom, adresse);
        this.stock = new Stock();
    }

    public Administrateur(String cin, String nom, String prenom, Adresse adresse, Stock stock) {
        super(cin, nom, prenom, adresse);
        this.stock = stock;
    }

    public Stock getStock() { return stock; }
    public void setStock(Stock stock) { this.stock = stock; }

    public void ajouterArticle(Article article, long quantite) {
        stock.ajouterArticle(article, quantite);
    }

    public void ajouterArticle(String nom, double prix, long quantite) {
        stock.ajouterArticle(nom, prix, quantite);
    }

    public boolean modifierArticle(String reference, String nom, double prix, long quantite) {
        return stock.modifierArticle(reference, nom, prix, quantite);
    }

    public boolean supprimerArticle(String reference) {
        return stock.supprimerArticle(reference);
    }

    public void afficherStock() {
        System.out.println(stock);
    }

    @Override
    public String toString() {
        return "Administrateur " + getNom() + "\nStock :\n" + stock;
    }
}

