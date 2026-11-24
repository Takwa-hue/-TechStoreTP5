package heritage;
public class Adult extends Personne {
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
}