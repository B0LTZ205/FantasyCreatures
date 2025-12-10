package fantasyCreatures;


public class Unicorn extends Creature {
 private static final long serialVersionUID = 1L;

 private String hornColor;

 public Unicorn(int id, String name, int age, String hornColor) {
     super(id, name, age, "Unicorn");
     this.hornColor = hornColor;
 }

 public String getHornColor() {
     return hornColor;
 }

 public void setHornColor(String hornColor) {
     this.hornColor = hornColor;
 }

 @Override
 public void useAbility() {
     System.out.println(getName() + " heals with a shimmering " + hornColor + " horn!");
 }

 @Override
 public String toString() {
     return super.toString() + " | HornColor: " + hornColor;
 }
}
