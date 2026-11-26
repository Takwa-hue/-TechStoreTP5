package techstore;
public class Test {
    public static void main(String[] args) {
        System.out.println("La création des personnes commence :");
        Adresse a1 = new Adresse("Monastir", 5000);
        Adresse a2 = new Adresse("Ben Arous", 1133);
        Adresse a3 = new Adresse("Ben Arous", 1145);
        System.out.println("L'adresse a1 : " + a1);
        System.out.println("L'adresse a2 : " + a2);
        System.out.println("L'adresse a3 : " + a3);
        Personne p1 = new Personne("01111111", "Kbayer", "Jasser", "Jendouba", 8160);
        Personne p2 = new Personne("02222222", "Smida", "Ghayth", a1);
        System.out.println("La personne p1 : " + p1);
        System.out.println("La personne p2 : " + p2);
        p1.setNom("Ben Ali");
        p2.setPrenom("Ahmed");
        p1.setAdresse(a3);
        System.out.println("Après modifications :");
        System.out.println("La personne p1 : " + p1);
        System.out.println("La personne p2 : " + p2);
    }
}
