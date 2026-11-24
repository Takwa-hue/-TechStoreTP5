package heritage;
public class bebe extends Personne {
private boolean porteCouche;
public bebe(String nom, int age, boolean porteCouche) {
super(nom, age);
this.porteCouche = porteCouche;
}
@Override
public String toString() {
return super.toString()
+ ", porte une couche : " + porteCouche;
}
}