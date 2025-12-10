package fantasyCreatures;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

 public static void saveCreaturesToFile(List<Creature> creatures, String fileName) {
     try (ObjectOutputStream oos =
                  new ObjectOutputStream(new FileOutputStream(fileName))) {
         oos.writeObject(new ArrayList<>(creatures));
         System.out.println("Creatures saved successfully to " + fileName);
     } catch (IOException e) {
         System.out.println("Error saving creatures: " + e.getMessage());
     }
 }

 @SuppressWarnings("unchecked")
 public static List<Creature> loadCreaturesFromFile(String fileName) {
     File file = new File(fileName);
     if (!file.exists()) {
         System.out.println("No save file found. Starting with an empty list.");
         return new ArrayList<>();
     }

     try (ObjectInputStream ois =
                  new ObjectInputStream(new FileInputStream(fileName))) {
         Object obj = ois.readObject();
         if (obj instanceof List<?>) {
             return (List<Creature>) obj;
         } else {
             System.out.println("Invalid file format.");
             return new ArrayList<>();
         }
     } catch (IOException | ClassNotFoundException e) {
         System.out.println("Error loading creatures: " + e.getMessage());
         return new ArrayList<>();
     }
 }
}

