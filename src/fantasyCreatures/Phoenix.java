package fantasyCreatures;

public class Phoenix extends Creature {
 private static final long serialVersionUID = 1L;

 private int rebirthCount;

 public Phoenix(int id, String name, int age, int rebirthCount) {
     super(id, name, age, "Phoenix");
     this.rebirthCount = rebirthCount;
 }

 public int getRebirthCount() {
     return rebirthCount;
 }

 public void setRebirthCount(int rebirthCount) {
     this.rebirthCount = rebirthCount;
 }

 @Override
 public void useAbility() {
     System.out.println(getName() + " bursts into flames and is reborn (rebirths: "
             + rebirthCount + ")!");
 }

 @Override
 public String toString() {
     return super.toString() + " | Rebirths: " + rebirthCount;
 }
}

