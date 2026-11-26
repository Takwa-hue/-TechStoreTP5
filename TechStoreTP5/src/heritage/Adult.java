package heritage;
public class Adult extends Personne implements Identifiable {
private String profession;
public Adult(String nom, int age, String profession) {
super(nom, age);
this.profession = profession;
}
@Override
public String toString() {
return super.toString()
+ ", profession : " + profession;
}
public String getProfession() {
	return profession;
}
public void setProfession(String profession) {
	this.profession = profession;
}
@Override
public void afficherIdentite() {
System.out.println("Adulte : " + getNom());
}
}