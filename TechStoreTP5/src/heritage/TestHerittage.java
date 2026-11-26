package heritage;
public class TestHerittage {
public static void main(String[] args) {
Adult a1 = new Adult("Amine", 35, "Ingénieur");
Enfant e1 = new Enfant("Sami", 10, "École primaire");
bebe b1 = new bebe("Lina", 1, true);
System.out.println(a1);
a1.afficherIdentite();
System.out.println(e1);
System.out.println(b1);
System.out.println(a1.getNom());
System.out.println(e1.getNom());
System.out.println(b1.getNom());
TypePersonne type = TypePersonne.ADULTE;
System.out.println(type);
for (TypePersonne t : TypePersonne.values()) {
System.out.println(t);
}
}
}
