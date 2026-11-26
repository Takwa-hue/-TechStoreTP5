package techstore;
public class Main1 {
    public static void main(String[] args) {
        Mobile m = new Mobile("iPhone 15", 3000, 6.1, "A16", 8, SystemeExploitation.IOS, 48, 12, 2, 4000);
        System.out.println(m);
        System.out.println("Garantie : " + m.garantirAppareil() + " ans");
    }
}
