package fantasyCreatures;

public class Dragon extends Creature {
 private static final long serialVersionUID = 1L;

 private int firePower; // extra attribute

 public Dragon(int id, String name, int age, int firePower) {
     super(id, name, age, "Dragon");
     this.firePower = firePower;
 }

 public int getFirePower() {
     return firePower;
 }

 public void setFirePower(int firePower) {
     this.firePower = firePower;
 }

 @Override
 public void useAbility() {
     System.out.println(getName() + " breathes fire with power " + firePower + "!");
 }

 @Override
 public String toString() {
     return super.toString() + " | FirePower: " + firePower;
 }
}

