package techstore;
import java.util.Collections;
import java.util.Arrays;
import java.util.ArrayList;
public class Stock {
    private ArrayList<Element> articleList;
    public Stock() {
        articleList = new ArrayList<>();
    }
    public Stock(ArrayList<Element> articleList) {
        this.articleList = articleList;
    }
    public Stock(ArrayList<String> nom, ArrayList<Double> prix, ArrayList<Long> quantite) {
        articleList = new ArrayList<>();
        int n = Math.min(nom.size(), Math.min(prix.size(), quantite.size()));
        for (int i = 0; i < n; i++) {
            ajouterArticle(nom.get(i), prix.get(i), quantite.get(i));
        }
    }
    public ArrayList<Element> getArticleList() { return articleList; }
    public int getArticleNb() { return articleList.size(); }
    public void setArticleList(ArrayList<Element> articleList) { this.articleList = articleList; }

    public void ajouterArticle(Article article, long quantite) {
        articleList.add(new Element(article, quantite));
    }
    public void ajouterArticle(String nom, double prix, long quantite) {
        ajouterArticle(new Article(nom, prix), quantite);
    }
    public Element trouverArticle(String reference) {
        for (Element e : articleList) {
            if (e.getArticle().getReference().equals(reference)) {
                return e;
            }
        }
        return null;
    }
    public boolean modifierArticle(String reference, String nom, double prix, long quantite) {
        Element e = trouverArticle(reference);
        if (e == null) return false;
        e.getArticle().setNom(nom);
        e.getArticle().setPrix(prix);
        e.setQuantite(quantite);
        return true;
    }

    public boolean supprimerArticle(String reference) {
        Element e = trouverArticle(reference);
        if (e == null) return false;
        articleList.remove(e);
        return true;
    }

    public boolean incrementerQuantiteArticle(String reference, long qa) {
        Element e = trouverArticle(reference);
        if (e == null || qa <= 0) return false;
        e.setQuantite(e.getQuantite() + qa);
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Element e : articleList) {
            sb.append(e).append("\n");
        }
        return sb.toString();
    }
    public String toString(Element[] articleTable) {
        String s = "";
        for (int i = 0; i < articleTable.length; i++)
            s += articleTable[i].toString() + "\n";
        return s;
    }

    public Element[] filtrerPrix() {
        Element[] t = new Element[getArticleNb()];
        for (int i = 0; i < getArticleNb(); i++) t[i] = articleList.get(i);
        Arrays.sort(t, new SortbyPrice());
        return t;
    }

    public void afficherCroissant() {
        System.out.println(toString(filtrerPrix()));
    }

    public void afficherDecroissant() {
        Element[] t = filtrerPrix();
        Arrays.sort(t, Collections.reverseOrder(new SortbyPrice()));
        System.out.println(toString(t));
    }
}
