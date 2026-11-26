package techstore;
import java.util.Scanner;
public class Adresse {
    private String gouvernorat;
    private int codePostal;

    public Adresse(String gouvernorat, int codePostal) {
        this.gouvernorat = gouvernorat;
        this.codePostal = codePostal;
    }

    public String getGouvernorat() { return gouvernorat; }
    public int getCodePostal() { return codePostal; }
    public void setGouvernorat(String gouvernorat) { this.gouvernorat = gouvernorat; }
    public void setCodePostal(int codePostal) { this.codePostal = codePostal; }

    @Override
    public String toString() {
        return "Adresse [gouvernorat=" + gouvernorat + ", codePostal=" + codePostal + "]";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Gouvernorat : ");
        String gouv = sc.nextLine();
        System.out.print("Code postal : ");
        int cp = Integer.parseInt(sc.nextLine());

        Adresse a = new Adresse(gouv, cp);
        System.out.println("Adresse créée : " + a);

        System.out.print("Nouveau gouvernorat : ");
        a.setGouvernorat(sc.nextLine());
        System.out.print("Nouveau code postal : ");
        a.setCodePostal(Integer.parseInt(sc.nextLine()));

        System.out.println("Après modification : " + a);

        sc.close();
    }

}
