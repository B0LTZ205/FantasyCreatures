package fantasyCreatures;
import java.io.Serializable;

public abstract class Creature implements Ability, Serializable {
 private static final long serialVersionUID = 1L;

 private int id;
 private String name;
 private int age;
 private String type;

 public Creature(int id, String name, int age, String type) {
     this.id = id;
     this.name = name;
     this.age = age;
     this.type = type;
 }


 public int getId() {
     return id;
 }

 public void setId(int id) {
     this.id = id;
 }

 public String getName() {
     return name;
 }

 public void setName(String name) {
     this.name = name;
 }

 public int getAge() {
     return age;
 }

 public void setAge(int age) {
     if (age < 0) {
         throw new IllegalArgumentException("Age cannot be negative.");
     }
     this.age = age;
 }

 public String getType() {
     return type;
 }

 protected void setType(String type) {
     this.type = type;
 }


 public String getSummary() {
     return String.format("ID: %d | Type: %s | Name: %s | Age: %d",
             id, type, name, age);
 }

 @Override
 public abstract void useAbility();

 @Override
 public String toString() {
     return getSummary();
 }
}

