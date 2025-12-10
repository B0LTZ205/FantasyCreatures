package fantasyCreatures;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
 private static final String DATA_FILE = "creatures.dat";

 public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     CreatureManager manager = new CreatureManager();

     
     List<Creature> loaded = FileHandler.loadCreaturesFromFile(DATA_FILE);
     manager.setCreaturesFromList(loaded);

     boolean exit = false;
     while (!exit) {
         printMainMenu();
         int choice = readInt(scanner, "Enter choice: ");

         switch (choice) {
             case 1 -> addCreatureMenu(scanner, manager);
             case 2 -> removeCreature(scanner, manager);
             case 3 -> displayAll(manager);
             case 4 -> modifyCreatureMenu(scanner, manager);
             case 5 -> filterMenu(scanner, manager);
             case 6 -> statisticsMenu(manager);
             case 7 -> abilitiesMenu(manager);
             case 8 -> saveData(manager);
             case 9 -> loadData(manager);
             case 0 -> {
                 System.out.println("Exiting application...");
                 exit = true;
                 saveData(manager);
             }
             default -> System.out.println("Invalid choice. Try again.");
         }
     }

     scanner.close();
 }

 private static void printMainMenu() {
     System.out.println("\n=== Fantasy Creature Management System ===");
     System.out.println("1. Add Creature");
     System.out.println("2. Remove Creature");
     System.out.println("3. Display All Creatures");
     System.out.println("4. Modify Creature");
     System.out.println("5. Filter & Sort Creatures");
     System.out.println("6. Statistics");
     System.out.println("7. Execute Abilities (Multi-threaded)");
     System.out.println("8. Save to File");
     System.out.println("9. Load from File");
     System.out.println("0. Exit");
 }


 private static int readInt(Scanner scanner, String prompt) {
     while (true) {
         System.out.print(prompt);
         try {
             String line = scanner.nextLine();
             return Integer.parseInt(line.trim());
         } catch (NumberFormatException ex) {
             System.out.println("Invalid number. Try again.");
         }
     }
 }

 private static String readNonEmptyString(Scanner scanner, String prompt) {
     while (true) {
         System.out.print(prompt);
         String input = scanner.nextLine().trim();
         if (!input.isEmpty()) return input;
         System.out.println("Input cannot be empty.");
     }
 }


 private static void addCreatureMenu(Scanner scanner, CreatureManager manager) {
     System.out.println("\nAdd Creature:");
     System.out.println("1. Dragon");
     System.out.println("2. Unicorn");
     System.out.println("3. Phoenix");

     int choice = readInt(scanner, "Choose type: ");
     String name = readNonEmptyString(scanner, "Name: ");
     int age = readInt(scanner, "Age: ");

     switch (choice) {
         case 1 -> {
             int firePower = readInt(scanner, "Fire Power (int): ");
             manager.addDragon(name, age, firePower);
             System.out.println("Dragon added.");
         }
         case 2 -> {
             String hornColor = readNonEmptyString(scanner, "Horn Color: ");
             manager.addUnicorn(name, age, hornColor);
             System.out.println("Unicorn added.");
         }
         case 3 -> {
             int rebirths = readInt(scanner, "Rebirth Count (int): ");
             manager.addPhoenix(name, age, rebirths);
             System.out.println("Phoenix added.");
         }
         default -> System.out.println("Invalid type.");
     }
 }


 private static void removeCreature(Scanner scanner, CreatureManager manager) {
     int id = readInt(scanner, "Enter ID to remove: ");
     boolean removed = manager.removeCreatureById(id);
     System.out.println(removed ? "Creature removed." : "Creature not found.");
 }


 private static void displayAll(CreatureManager manager) {
     List<Creature> list = manager.getAllCreatures();
     if (list.isEmpty()) {
         System.out.println("No creatures available.");
     } else {
         System.out.println("\nAll Creatures:");
         for (Creature c : list) {
             System.out.println(c);
         }
     }
 }


 private static void modifyCreatureMenu(Scanner scanner, CreatureManager manager) {
     int id = readInt(scanner, "Enter creature ID to modify: ");
     Creature c = manager.getCreatureById(id);
     if (c == null) {
         System.out.println("Creature not found.");
         return;
     }

     System.out.println("Selected: " + c);
     System.out.println("1. Change name");
     System.out.println("2. Change age");
     System.out.println("3. Change specific attribute (subclass)");
     int choice = readInt(scanner, "Enter choice: ");

     switch (choice) {
         case 1 -> {
             String newName = readNonEmptyString(scanner, "New name: ");
             manager.updateCreatureName(id, newName);
             System.out.println("Name updated.");
         }
         case 2 -> {
             int newAge = readInt(scanner, "New age: ");
             manager.updateCreatureAge(id, newAge);
             System.out.println("Age updated.");
         }
         case 3 -> modifySubclassAttributes(scanner, c);
         default -> System.out.println("Invalid choice.");
     }
 }

 private static void modifySubclassAttributes(Scanner scanner, Creature c) {
     if (c instanceof Dragon d) {
         int fp = readInt(scanner, "New fire power: ");
         d.setFirePower(fp);
         System.out.println("Fire power updated.");
     } else if (c instanceof Unicorn u) {
         String color = readNonEmptyString(scanner, "New horn color: ");
         u.setHornColor(color);
         System.out.println("Horn color updated.");
     } else if (c instanceof Phoenix p) {
         int rebirths = readInt(scanner, "New rebirth count: ");
         p.setRebirthCount(rebirths);
         System.out.println("Rebirth count updated.");
     } else {
         System.out.println("No specific attributes to modify.");
     }
 }


 private static void filterMenu(Scanner scanner, CreatureManager manager) {
     System.out.println("\nFilter & Sort:");
     System.out.println("1. Filter by type");
     System.out.println("2. Sort by age (ascending)");
     System.out.println("3. Sort by name (A-Z)");
     int choice = readInt(scanner, "Enter choice: ");

     switch (choice) {
         case 1 -> {
             String type = readNonEmptyString(scanner, "Type (Dragon/Unicorn/Phoenix): ");
             List<Creature> filtered = manager.filterByType(type);
             if (filtered.isEmpty()) {
                 System.out.println("No creatures of type " + type);
             } else {
                 System.out.println("Filtered creatures:");
                 filtered.forEach(System.out::println);
             }
         }
         case 2 -> {
             List<Creature> sorted = manager.sortByAgeAscending();
             System.out.println("Creatures sorted by age:");
             sorted.forEach(System.out::println);
         }
         case 3 -> {
             List<Creature> sorted = manager.sortByName();
             System.out.println("Creatures sorted by name:");
             sorted.forEach(System.out::println);
         }
         default -> System.out.println("Invalid choice.");
     }
 }


 private static void statisticsMenu(CreatureManager manager) {
     System.out.println("\nStatistics:");
     double avgAge = manager.getAverageAge();
     System.out.printf("Average Age: %.2f%n", avgAge);

     Map<String, Long> dist = manager.getTypeDistribution();
     System.out.println("Type Distribution:");
     for (Map.Entry<String, Long> entry : dist.entrySet()) {
         System.out.println("  " + entry.getKey() + ": " + entry.getValue());
     }
 }


 private static void abilitiesMenu(CreatureManager manager) {
     System.out.println("\nExecuting abilities in parallel...");
     manager.executeAllAbilitiesInParallel();
 }


 private static void saveData(CreatureManager manager) {
     FileHandler.saveCreaturesToFile(manager.getAllCreatures(), DATA_FILE);
 }

 private static void loadData(CreatureManager manager) {
     List<Creature> loaded = FileHandler.loadCreaturesFromFile(DATA_FILE);
     manager.setCreaturesFromList(loaded);
     System.out.println("Data loaded. Total creatures: " + manager.getAllCreatures().size());
 }
}

