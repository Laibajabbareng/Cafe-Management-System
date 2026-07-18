// Importing Scanner for taking user inputs
import java.util.Scanner;

public class StockArray {
    // using  arrays to hold items and their quantities
    private String[] items;
    private int[] quantities;
    private int size; // Maximum number of items that can be added to the stock
    private int count; // Current count of items in the stock

    // Constructor for StockArray, initializes arrays based on the size parameter
    public StockArray(int size) {
        this.size = size; // Set the large size for stock
        items = new String[size]; // Initialize the items array with given size
        quantities = new int[size]; // Initialize the quantities array with given size
        count = 0; // Set initial count to 0
    }

    // Method to refill stock add quantities in existing stock
    public void refillStock() {
        Scanner scanner = new Scanner(System.in);

        // Display current stock
        System.out.println("\nCurrent Stock:");
        showStock(); // Call showStock method to display the stock

        // Ask user if they want to add quantities to any item
        System.out.print("Do you want to add quantities to any item? (yes/no): ");
        String response = scanner.nextLine().trim().toLowerCase();

        if (response.equals("yes")) {
            // Variable to store the item name the user wants to refill
            String selectedItem = "";
            boolean itemFound = false; // Boolean to check if item exists

            // Loop until valid item name is entered
            while (!itemFound) {
                System.out.print("Enter the name of the item you want to refill: ");
                selectedItem = scanner.nextLine().trim(); // Trim any extra spaces

                // Search for the item in the stock
                for (int i = 0; i < count; i++) {
                    if (items[i].trim().equalsIgnoreCase(selectedItem)) { // Case-insensitivity  check
                        itemFound = true; // Item found, exit the loop
                        break;
                    }
                }

                // If item is not found, ask user to enter a valid item from stockkk only
                if (!itemFound) {
                    System.out.println("Item not found in stock. Please enter a valid item name.");
                }
            }

            // Ask user for the quantity to refill
            int refillQuantity = 0;
            while (true) {
                System.out.print("Enter the quantity to add for " + selectedItem + ": ");
                try {
                    refillQuantity = Integer.parseInt(scanner.nextLine()); // Convert input to integer
                    if (refillQuantity <= 0) {
                        System.out.println("Quantity must be greater than 0. Please enter a valid number.");
                    } else {
                        break; // Exit loop when valid input is entered
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid quantity! Please enter a valid number for quantity.");
                }
            }

            // Loop to update the quantity of the item in stock
            for (int i = 0; i < count; i++) {
                if (items[i].trim().equalsIgnoreCase(selectedItem)) { // Case-insensitive check
                    quantities[i] += refillQuantity; // Increase the quantity
                    System.out.println("Stock for " + selectedItem + " has been increased by " + refillQuantity + " units.");
                    break; // Exit loop after updating the stock
                }
            }

            // Display updated stock
            showStock();
        } else {
            System.out.println("Error !!!!!!!Select only (yes) and (No).");
        }
        return;
    }

    // Method to display the current stock or updated stock
    public void showStock() {
        // If stock is empty, print a message
        if (count == 0) {
            System.out.println("Stock is empty.");
        } else {
            // Print column headers for stock table
            System.out.println(String.format("%-20.5s %s", "Item", "Quantity"));//it is a mthod print values in formated way
            System.out.println("---------------------------------------");
            // Loop through the items and display each item and its quantity
            for (int i = 0; i < count; i++) {
                System.out.println(String.format("%-10s %d", items[i], quantities[i]));
                // If the quantity is less than 20, give warning  to user about low stock
                if (quantities[i] < 20) {
                    System.out.println("WARNING: Low stock for " + items[i] + ". Consider refilling!");
                }
            }
        }
        System.out.println();
    }

    // Method to add a new item to the stock
    public void addItem(String item, int quantity) {
        // Check if there's space to add a new item
        if (count < size) {
            items[count] = item; // Add item name
            quantities[count] = quantity; // Add item quantity
            count++; // Increment the count of items
        } else {
            System.out.println("Stock is full. Cannot add more items.");
        }
    }

    // Main method to run the Stock Management system
    public static void main(String[] args) {
        // Initialize the stock system with a size of 26 items
        StockArray stock = new StockArray(26);
        stock.addItem("Chai (Tea)              ", 30);
        stock.addItem("Karak Chai              ", 20);
        stock.addItem("Cold Coffee             ", 15);
        stock.addItem("Mint Lemonade           ", 10);
        stock.addItem("Lassi (Sweet)           ", 25);
        stock.addItem("Soda (500ml)            ", 40);
        stock.addItem("Samosa (Vegetable)      ", 5);
        stock.addItem("Samosa (Chicken)         ", 8);
        stock.addItem("Pakoras (Vegetable)     ", 12);
        stock.addItem("Pakoras (Chicken)       ", 18);
        stock.addItem("Chana Chaat             ", 22);
        stock.addItem("Seekh Kebabs (3 pieces) ", 30);
        stock.addItem("Karachi Special Biryani ", 25);
        stock.addItem("Chicken Karahi          ", 35);
        stock.addItem("Mutton Korma            ", 20);
        stock.addItem("Chicken Shawarma        ", 15);
        stock.addItem("Beef Nihari             ", 10);
        stock.addItem("Chicken Pulao           ", 5);
        stock.addItem("Chicken Club Sandwich   ", 30);
        stock.addItem("Beef Burger             ", 20);
        stock.addItem("Chicken Burger          ", 25);
        stock.addItem("Cheese Sandwich         ", 18);
        stock.addItem("Gulab Jamun (2 pieces)  ", 40);
        stock.addItem("Kheer                   ", 30);
        stock.addItem("Falooda                 ", 25);
        stock.addItem("Kulfi                   ", 20);

        // Initialize scanner for user input
        Scanner scanner = new Scanner(System.in);
        // Loop to display menu and handle user choices
        while (true) {
            System.out.println("\nStock Management System");
            System.out.println("1. Show Stock");
            System.out.println("2. Refill Stock");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = 0;
            try {
                choice = Integer.parseInt(scanner.nextLine()); // convert string into integer
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid option.");
                continue;
            }

            switch (choice) {
                case 1:
                    stock.showStock(); // Show current stock
                    break;
                case 2:
                    stock.refillStock(); // Refill stock
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return; // Exit the program
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }
}
