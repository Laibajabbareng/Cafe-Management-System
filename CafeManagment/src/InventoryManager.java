import java.util.*;
import java.text.*;

public class InventoryManager {



    public void refillStock(String item, int quantity) {
        System.out.println("" +item+"refilled with quantity:"+quantity+"");

    }
    // Custom class to store an item and its details
    class InventoryItem {
        String name;
        String category;
        String quantity;
        String purchaseDate;
        String expirationDate;
        String supplier;
        double costPerUnit;
        String parLevel;

        InventoryItem(String name, String category, String quantity, String purchaseDate,
                      String expirationDate, String supplier, double costPerUnit, String parLevel) {
            this.name = name;
            this.category = category;
            this.quantity = quantity;
            this.purchaseDate = purchaseDate;
            this.expirationDate = expirationDate;
            this.supplier = supplier;
            this.costPerUnit = costPerUnit;
            this.parLevel = parLevel;
        }
    }

    private List<InventoryItem> stock = new ArrayList<>();

    // Constructor - Initializing with some sample items for testing
    public InventoryManager() {
        //here stock use as a array list jo ky dnamic inveetory ko control krygalike mazedd item add hongay
        stock.add(new InventoryItem("Chai (Tea)", "Beverage", "50 units", "2024-12-01", "2025-03-01", "ABC Suppliers", 10.0, "20 units"));
        stock.add(new InventoryItem("Karak Chai", "Beverage", "100 units", "2024-12-01", "2025-03-01", "ABC Suppliers", 15.0, "30 units"));
        stock.add(new InventoryItem("Cold Coffee", "Beverage", "200 units", "2024-12-10", "2025-05-01", "Café Beans", 25.0, "50 units"));
        stock.add(new InventoryItem("Mint Lemonade", "Beverage", "150 units", "2024-12-15", "2025-06-01", "Fruits & Co.", 20.0, "40 units"));
        stock.add(new InventoryItem("Lassi (Sweet)", "Beverage", "100 units", "2024-12-18", "2025-01-15", "Dairy Farm", 18.0, "30 units"));
        stock.add(new InventoryItem("Soda (500ml)", "Beverage", "300 units", "2024-12-15", "2025-01-01", "Fizzy Drinks", 10.0, "80 units"));

        // Snacks
        stock.add(new InventoryItem("Samosa (Vegetable)", "Snack", "500 units", "2024-12-01", "2025-03-01", "Snack Lovers", 2.0, "100 units"));
        stock.add(new InventoryItem("Samosa (Chicken)", "Snack", "300 units", "2024-12-05", "2025-02-28", "Snack Lovers", 2.5, "80 units"));
        stock.add(new InventoryItem("Pakoras (Vegetable)", "Snack", "200 units", "2024-12-10", "2025-01-15", "Snack Factory", 5.0, "100 units"));
        stock.add(new InventoryItem("Pakoras (Chicken)", "Snack", "150 units", "2024-12-12", "2025-01-15", "Snack Factory", 6.0, "70 units"));
        stock.add(new InventoryItem("Chana Chaat", "Snack", "200 units", "2024-12-10", "2025-01-10", "Street Foods", 4.0, "80 units"));

        // Main Course
        stock.add(new InventoryItem("Seekh Kebabs", "Main Course", "150 units", "2024-12-05", "2025-02-01", "Kebab Masters", 12.0, "50 units"));
        stock.add(new InventoryItem("Khi Special Biryani", "Main Course", "100 units", "2024-12-10", "2025-01-15", "Biryani Hub", 20.0, "40 units"));
        stock.add(new InventoryItem("Chicken Karahi", "Main Course", "80 units", "2024-12-15", "2025-02-15", "Karahi Kingdom", 30.0, "20 units"));
        stock.add(new InventoryItem("Mutton Korma", "Main Course", "70 units", "2024-12-05", "2025-02-01", "Royal Cooks", 35.0, "25 units"));
        stock.add(new InventoryItem("Chicken Shawarma", "Main Course", "200 units", "2024-12-10", "2025-02-15", "Shawarma Street", 15.0, "60 units"));
        stock.add(new InventoryItem("Beef Nihari", "Main Course", "60 units", "2024-12-15", "2025-02-15", "Nihari House", 40.0, "20 units"));
        stock.add(new InventoryItem("Chicken Pulao", "Main Course", "150 units", "2024-12-10", "2025-01-20", "Pulao Paradise", 20.0, "50 units"));
        stock.add(new InventoryItem("Club Sandwich", "Main Course", "200 units", "2024-12-10", "2025-01-20", "Sandwich Corner", 10.0, "80 units"));
        stock.add(new InventoryItem("Beef Burger", "Main Course", "150 units", "2024-12-12", "2025-01-10", "Burger Shack", 25.0, "60 units"));
        stock.add(new InventoryItem("Chicken Burger", "Main Course", "180 units", "2024-12-12", "2025-01-10", "Burger Shack", 20.0, "70 units"));
        stock.add(new InventoryItem("Cheese Sandwich", "Main Course", "250 units", "2024-12-10", "2025-01-10", "Sandwich Corner", 8.0, "100 units"));

        // Desserts
        stock.add(new InventoryItem("Gulab Jamun", "Dessert", "200 units", "2024-12-10", "2025-01-15", "Sweet Treats", 3.0, "80 units"));
        stock.add(new InventoryItem("Kheer", "Dessert", "150 units", "2024-12-12", "2025-01-20", "Sweet Delights", 5.0, "60 units"));
        stock.add(new InventoryItem("Falooda", "Dessert", "100 units", "2024-12-15", "2025-01-25", "Frozen Desserts", 6.0, "40 units"));
        stock.add(new InventoryItem("Kulfi", "Dessert", "120 units", "2024-12-20", "2025-01-30", "Ice Cream World", 8.0, "50 units"));
    }

    // Method to manage inventory and display in a table format
    public void manageInventory() {
        if (stock.isEmpty()) {
            System.out.println("No items in inventory.");
        } else {
            // Print header for the table
            System.out.printf("%-20s %-15s %-10s %-15s %-15s %-20s %-15s %-15s\n",
                    "Item Name", "Category", "Quantity", "Purchase Date", "Expiration Date", "Supplier", "Cost per Unit", "Par Level");
            System.out.println("--------------------------------------------------------------------------------------------------------------------------");

            // Print each item in the inventory
            for (InventoryItem item : stock) {
                System.out.printf("%-20s %-15s %-10s %-15s %-15s %-20s $%-14.2f %-15s\n",
                        item.name, item.category, item.quantity, item.purchaseDate, item.expirationDate,
                        item.supplier, item.costPerUnit, item.parLevel);
            }
        }

        // Ask user if they want to add more items
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nDo you want to add a new item to the inventory? (yes/no): ");
        String response = scanner.nextLine().toLowerCase();

        if (response.equals("yes")) {
            addNewItem();
        }
    }

    public void addNewItem() {
        Scanner scanner = new Scanner(System.in);
        boolean validInput = false;
        String name = "", category = "", quantity = "", purchaseDate = "", expirationDate = "", supplier = "", parLevel = "";
        double costPerUnit = 0.0;

        try {
            // Input for Item Name (No numbers or asterisks allowed)
            while (true) {
                System.out.print("Enter item name: ");
                name = scanner.nextLine();
                if (name.matches("[a-zA-Z\\s]+")) {  // Allow only alphabets and spaces
                    break;
                } else {
                    System.out.println("Invalid input! Item name should not contain numbers or asterisks.");
                }
            }

            // Validate Category Input
            while (!validInput) {
                System.out.print("Enter category (Beverage/Snack/Main Course/Dessert): ");
                category = scanner.nextLine();
                if (category.equalsIgnoreCase("Beverage") || category.equalsIgnoreCase("Snack") ||
                        category.equalsIgnoreCase("Main Course") || category.equalsIgnoreCase("Dessert")) {
                    validInput = true;
                } else {
                    System.out.println("Invalid category. Please enter a valid category.");
                }
            }

            // Input for Quantity (only digits allowed)
            while (true) {
                System.out.print("Enter quantity (e.g., 50 units): ");
                quantity = scanner.nextLine();
                if (quantity.matches("\\d+ units")) {  // Regex to allow only digits followed by ' units'
                    break;
                } else {
                    System.out.println("Invalid input! Please enter quantity in digits followed by ' units'.");
                }
            }

            // Input for Purchase Date (yyyy-mm-d format, single digit day allowed)
            while (true) {
                System.out.print("Enter purchase date (yyyy-mm-d): ");
                purchaseDate = scanner.nextLine();
                if (purchaseDate.matches("\\d{4}-\\d{1,2}-\\d{1,2}")) {  // Regex to allow date format yyyy-mm-d
                    break;
                } else {
                    System.out.println("Invalid input! Please enter date in yyyy-mm-d format.");
                }
            }

            // Input for Expiration Date (yyyy-mm-d format or N/A)
            while (true) {
                System.out.print("Enter expiration date (yyyy-mm-d or N/A): ");
                expirationDate = scanner.nextLine();
                if (expirationDate.matches("\\d{4}-\\d{1,2}-\\d{1,2}") || expirationDate.equalsIgnoreCase("N/A")) {  // Regex for valid date or N/A
                    break;
                } else {
                    System.out.println("Invalid input! Please enter expiration date in yyyy-mm-d format or 'N/A'.");
                }
            }

            // Input for Supplier Name (No numbers or asterisks allowed)
            while (true) {
                System.out.print("Enter supplier name: ");
                supplier = scanner.nextLine();
                if (supplier.matches("[a-zA-Z\\s]+")) {  // Allow only alphabets and spaces
                    break;
                } else {
                    System.out.println("Invalid input! Supplier name should not contain numbers or asterisks.");
                }
            }

            // Input for Cost per Unit (only digits allowed)
            while (true) {
                System.out.print("Enter cost per unit: ");
                try {
                    costPerUnit = Double.parseDouble(scanner.nextLine());//parseDouble its converts string into double type
                    if (costPerUnit <= 0) {
                        System.out.println("Cost per unit must be greater than zero.");
                    } else {
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input for cost. Please enter a valid number.");
                }
            }

            // Input for Par Level (only digits allowed)
            while (true) {
                System.out.print("Enter par level (e.g., 20 units): ");
                parLevel = scanner.nextLine();
                if (parLevel.matches("\\d+ units")) {  // Regex to allow only digits followed by ' units'
                    break;
                } else {
                    System.out.println("Invalid input! Please enter par level in digits followed by ' units'.");
                }
            }

            // Add the new item to the inventory
            stock.add(new InventoryItem(name, category, quantity, purchaseDate, expirationDate, supplier, costPerUnit, parLevel));

            // Display updated inventory
            System.out.println("\nItem added successfully. Updated inventory:");
            manageInventory();

        } catch (Exception e) {
            System.out.println("An error occurred. Please try again.");
        }
    }


    // Main method to run the inventory manager
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventoryManager admin = new InventoryManager();

        // Main menu loop
        while (true) {
            System.out.println("\n1. Manage Inventory");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  // consume newline after int input

            switch (choice) {
                case 1:
                    admin.manageInventory();  // Display inventory and possibly add a new item
                    break;

                case 2:
                    System.out.println("Exiting...");
                    scanner.close();
                    return; // Exit the program

                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }
}
