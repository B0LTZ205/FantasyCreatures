package fantasyCreatures;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CreatureManager {
 private final List<Creature> creatures = new ArrayList<>();
 private int nextId = 1;

 
 public Creature addDragon(String name, int age, int firePower) {
     Dragon d = new Dragon(nextId++, name, age, firePower);
     creatures.add(d);
     return d;
 }

 public Creature addUnicorn(String name, int age, String hornColor) {
     Unicorn u = new Unicorn(nextId++, name, age, hornColor);
     creatures.add(u);
     return u;
 }

 public Creature addPhoenix(String name, int age, int rebirthCount) {
     Phoenix p = new Phoenix(nextId++, name, age, rebirthCount);
     creatures.add(p);
     return p;
 }

 public boolean removeCreatureById(int id) {
     return creatures.removeIf(c -> c.getId() == id);
 }

 public Creature getCreatureById(int id) {
     for (Creature c : creatures) {
         if (c.getId() == id) {
             return c;
         }
     }
     return null;
 }

 public List<Creature> getAllCreatures() {
     return new ArrayList<>(creatures);
 }


 public boolean updateCreatureName(int id, String newName) {
     Creature c = getCreatureById(id);
     if (c == null) return false;
     c.setName(newName);
     return true;
 }

 public boolean updateCreatureAge(int id, int newAge) {
     Creature c = getCreatureById(id);
     if (c == null) return false;
     c.setAge(newAge);
     return true;
 }


 public List<Creature> filterByType(String type) {
     List<Creature> result = new ArrayList<>();
     for (Creature c : creatures) {
         if (c.getType().equalsIgnoreCase(type)) {
             result.add(c);
         }
     }
     return result;
 }


 public List<Creature> sortByAgeAscending() {
     List<Creature> copy = new ArrayList<>(creatures);
     copy.sort(Comparator.comparingInt(Creature::getAge));
     return copy;
 }

 public List<Creature> sortByName() {
     List<Creature> copy = new ArrayList<>(creatures);
     copy.sort(Comparator.comparing(Creature::getName, String.CASE_INSENSITIVE_ORDER));
     return copy;
 }


 public double getAverageAge() {
     if (creatures.isEmpty()) return 0.0;
     int sum = 0;
     for (Creature c : creatures) {
         sum += c.getAge();
     }
     return sum / (double) creatures.size();
 }

 public Map<String, Long> getTypeDistribution() {
     Map<String, Long> map = new HashMap<>();
     for (Creature c : creatures) {
         map.put(c.getType(), map.getOrDefault(c.getType(), 0L) + 1);
     }
     return map;
 }


 public void executeAllAbilitiesInParallel() {
     if (creatures.isEmpty()) {
         System.out.println("No creatures to execute abilities.");
         return;
     }

     ExecutorService executor = Executors.newFixedThreadPool(
             Math.min(creatures.size(), 4)
     );

     for (Creature c : creatures) {
         executor.submit(() -> {
             System.out.println("Running ability for: " + c.getName()
                     + " on thread " + Thread.currentThread().getName());
             c.useAbility();
         });
     }
     executor.shutdown();
     
 }


 public void setCreaturesFromList(List<Creature> loadedCreatures) {
     creatures.clear();
     creatures.addAll(loadedCreatures);
     int maxId = 0;
     for (Creature c : creatures) {
         if (c.getId() > maxId) {
             maxId = c.getId();
         }
     }
     nextId = maxId + 1;
 }
}

