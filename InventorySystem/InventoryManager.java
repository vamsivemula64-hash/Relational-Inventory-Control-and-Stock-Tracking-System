import java.io.*;
import java.util.*;

public class InventoryManager {

    private static final String FILE_NAME = "inventory.txt";

    public void addProduct(Product product) {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            fw.write(product.toFileString() + "\n");
            fw.close();
            System.out.println("Product Added Successfully!");
        } catch (IOException e) {
            System.out.println("Error saving product.");
        }
    }

    public void viewProducts() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No products found.");
                return;
            }

            Scanner scanner = new Scanner(file);
            System.out.println("ID | Name | Quantity | Price");

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println(line.replace(",", " | "));
            }

            scanner.close();
        } catch (Exception e) {
            System.out.println("Error reading file.");
        }
    }
}
