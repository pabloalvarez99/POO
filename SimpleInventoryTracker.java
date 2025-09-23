import java.io.File;
import java.util.HashMap;
import java.util.Scanner;

public class SimpleInventoryTracker {
    public static void main(String[] args) {
        try {
            File inventory = new File("inventory.txt");
            Scanner scanner = new Scanner(inventory);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                HashMap<String, Integer> inventoryMap = new HashMap<>();
                inventoryMap.put(parts[0], Integer.parseInt(parts[1]));
                System.out.println(inventoryMap);
            }

            scanner.close();
        } catch (Exception e) {
            System.out.println("Error reading the file: " + e.getMessage());
        }

    }
    
}
