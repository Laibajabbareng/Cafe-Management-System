import java.util.HashMap;   //use to get quicly find dish
import java.util.InputMismatchException;//use to wrong input exceptons
import java.util.Random;   // use to import random numbers ID for newuser
import java.util.Scanner;  //for user inut

class CafeManagementSystem {


        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in); // Again use to read input
            OrderLinkedList orders = new OrderLinkedList(); // here using linked list to store orders
            StockArray stock = new StockArray(26); // here we Create an array to manage the cafe's stock with a size of 26 or more

            //  here our items are  to the stock
            stock.addItem("Chai (Tea)              ", 30); // Add 'Chai (Tea)' with 30 units to stock
            stock.addItem("Karak Chai              ", 20); // Add 'Karak Chai' with 20 units to stock
            stock.addItem("Cold Coffee             ", 15); // Add 'Cold Coffee' with 15 units to stock
            stock.addItem("Mint Lemonade           ", 10); // Add 'Mint Lemonade' with 10 units to stock
            stock.addItem("Lassi (Sweet)           ", 25); // Add 'Lassi (Sweet)' with 25 units to stock
            stock.addItem("Soda (500ml)            ", 40); // Add 'Soda (500ml)' with 40 units to stock
            stock.addItem("Samosa (Vegetable)      ", 5);  // Add 'Samosa (Vegetable)' with 5 units to stock
            stock.addItem("Samosa (Chicken)         ", 8);  // Add 'Samosa (Chicken)' with 8 units to stock
            stock.addItem("Pakoras (Vegetable)     ", 12); // Add 'Pakoras (Vegetable)' with 12 units to stock
            stock.addItem("Pakoras (Chicken)       ", 18); // Add 'Pakoras (Chicken)' with 18 units to stock
            stock.addItem("Chana Chaat             ", 22); // Add 'Chana Chaat' with 22 units to stock
            stock.addItem("Seekh Kebabs (3 pieces) ", 30); // Add 'Seekh Kebabs (3 pieces)' with 30 units to stock
            stock.addItem("Karachi Special Biryani ", 25); // Add 'Karachi Special Biryani' with 25 units to stock
            stock.addItem("Chicken Karahi          ", 35); // Add 'Chicken Karahi' with 35 units to stock
            stock.addItem("Mutton Korma            ", 20); // Add 'Mutton Korma' with 20 units to stock
            stock.addItem("Chicken Shawarma        ", 15); // Add 'Chicken Shawarma' with 15 units to stock
            stock.addItem("Beef Nihari             ", 10); // til end
            stock.addItem("Chicken Pulao           ", 5);  //
            stock.addItem("Chicken Club Sandwich   ", 30); //
            stock.addItem("Beef Burger             ", 20); //
            stock.addItem("Chicken Burger          ", 25); //
            stock.addItem("Cheese Sandwich         ", 18); //
            stock.addItem("Gulab Jamun (2 pieces)  ", 40); //
            stock.addItem("Kheer                   ", 30); // same
            stock.addItem("Falooda                 ", 25); //same
            stock.addItem("Kulfi                   ", 20);

            ProfitCalculator profitCalculator = new ProfitCalculator(); // Create a new profit calculator instance,and using encapsulationg,means to get all method of this class into main class
            InventoryManager inventoryManager = new InventoryManager(); // Create a new inventory manager instance

            while (true) { // Start an infinite loop to keep the program continue  until user decides to exit
                // Display welcome message for our cafe management
                System.out.println("*******************************************************************************************************************************************************************************");
                System.out.println("=================================================  WELCOME TO CAFE MANAGEMENT ================================================================================================ **");
                System.out.println("*********************************************************************************************************************************************************************************");

                // Ask from the  user if they are an admin or a user??
                System.out.println("Are you an admin or a user?");//trim to use remove extra spaces
                String role = scanner.nextLine().trim().toLowerCase(); //use toLowerCase to remove case sensitivity

                // role is used to detemine user inpput,
                if (role.equals("admin")) {
                    handleAdmin(scanner, inventoryManager, profitCalculator, stock); // Call admin handling method
                } else if (role.equals("user")) {
                    handleUser(scanner, orders); // Call user handling method
                } else {
                    System.out.println("Invalid role. Please enter 'admin' or 'user'."); // Invalid role input
                }

                // Ask if the user wants to perform another action
                System.out.println("Would you like to perform another action? (yes/no)");
                String repeat = scanner.nextLine().trim().toLowerCase(); // Read and process repeat action input

                // If the user doesn't want to repeat, break the loop and end the program
                if (!repeat.equals("yes")) {
                    break; // Exit the while loop
                }
            }

            scanner.close(); // Close the scanner
        }



    // fucntion to handle admin  such as login, menu options, and logout
    private static void handleAdmin(Scanner scanner, InventoryManager inventoryManager, ProfitCalculator profitCalculator, StockArray stock) {
        System.out.print("Enter admin password: ");  // ask  user to enter the admin password
        String password = scanner.nextLine();  // read userpassword
        Admin admin = new Admin();  // encapsulate admin to  validate the login


        if (admin.login(password)) {  // Check if the entered password matches the stored one
            System.out.println("Admin login successful!");  // If login is successful, print message

            while (true) { // Infinite loop to keep showing the menu after each action
                System.out.println("1. Manage Inventory\n2. Refill Stock\n3. Check Profit\n4. Logout");  // Show available options for admin
                System.out.print("Enter your choice: ");  // Prompt admin to enter a choice
                int choice = scanner.nextInt();  // Read the admin's choice
                scanner.nextLine();  // print or go to newline after user input

                // Switch-case to handle admin
                switch (choice) {
                    case 1:
                        inventoryManager.manageInventory();  // Call method to manage inventory
                        break;
                    case 2:
                        stock.refillStock();  // Call method to refill stock
                        break;
                    case 3:
                        admin.checkProfit(profitCalculator);  // Call method to check and display profit
                        break;
                    case 4:
                        System.out.println("Logging out...");  // Print logout message
                        return;  // Exit the method, goodbye to admin
                    default:
                        System.out.println("Invalid choice.");  // If the input doesn't match any of the cases, show errror message
                }
            }
        } else {
            System.out.println("Invalid password. Access denied.");  // If password is incorrect, print error message
        }
    }
    // function handle user actions such as registration or login
    private static void handleUser(Scanner scanner, OrderLinkedList orders) {
        boolean validUserType = false;  // Initialize a flag or boolean  to validate the user type input

        while (!validUserType) {  // Loop until a valid user type is entered
            System.out.println("Are you a registered user or a newcomer?");  // Ask from user if they are registered or a newcomer
            String userType = scanner.nextLine().trim().toLowerCase();  // Get the user input, clean it up and convert it to lowercase or when it need

            if (userType.equals("registered")) {  // If the user is registered
                validUserType = true;  // Mark the user type as valid
                boolean validCredentials = false;  // Initialize a flag or boolean  to check the user credentials

                // Inner loop for validating registered user commnads (name and ID)
                while (!validCredentials) {
                    System.out.print("Enter your name: ");  // Ask the user for their name
                    String name = scanner.nextLine().trim();  // Get the name input and clean it up

                    // Validate that the name contains only letters
                    if (!name.matches("[a-zA-Z]+")) {  // regex(regular expression)use to matches the input with suition that present
                        System.out.println("Error: Name must contain only letters. Please try again.");
                        continue;  // If invalid or not accepted, ask for the name again
                    }

                    System.out.print("Enter your ID: ");  // Ask the user for their ID
                    int id = -1;  // Initialize ID with an invalid value before usser input ,control flow of program
                    boolean validId = false;  // Flag or boolean to validate the ID input

                    // Inner loop for validating the ID input
                    while (!validId) {
                        if (scanner.hasNextInt()) {  // Check if the entered value is an integer
                            id = scanner.nextInt();  // Read the ID
                            scanner.nextLine();  // Consume the newline left by nextInt()
                            validId = true;  // Mark ID as valid
                        } else {
                            System.out.println("Error: ID must be a valid number. Please try again.");
                            scanner.nextLine();  // Consume invalid input
                        }
                    }

                    // Check if the ID is valid based on some predefined valyes that set to 22 or(ID ends with "22")
                    if (validateRegisteredUser(id)) {  // Call method to validate if the ID is in records
                        validCredentials = true;  // Mark credentials as valid
                        System.out.println("Thank you! You are now logged in.");
                        showUserMenu(scanner, orders);  // Show the user menu after successful login
                    } else {
                        System.out.println("Sorry, invalid credentials. Not in Our records!!! Please try again.");
                    }
                }
            } else if (userType.equals("newcomer")) {  // If the user is a newcomer
                validUserType = true;  // Mark the user type as valid
                registerNewUser(scanner);  // Call method to register the newcomer
                showUserMenu(scanner, orders);  // Show the user menu after registration
            } else {  // If the user enters an invalid user type
                System.out.println("Invalid user type. Please enter 'registered' or 'newcomer'.");  // Print an error message
            }
        }
    }

    // This method validates if the ID ends with "22"
    private static boolean validateRegisteredUser(int id) {
        // Convert the ID to a string to check its length and last two digits
        String idStr = String.valueOf(id);

        // Check if the ID is exactly 4 digits long and ends with '22'
        if (idStr.length() == 4 && idStr.endsWith("22")) {
            return true; // Verification successful
        }

        return false; // ID does not meet the condition
    }

    private static void registerNewUser(Scanner scanner) {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim();

        while (!name.matches("[a-zA-Z]+")) {
            System.out.println("Error: Name must contain only letters.");
            System.out.print("Enter your name: ");
            name = scanner.nextLine().trim();
        }

        int age = -1; // Initialize age with an invalid value.
        while (age < 10) {
            System.out.print("Enter your age: ");

            // Check if the input is a number
            if (scanner.hasNextInt()) {
                age = scanner.nextInt();
                scanner.nextLine(); // consume newline

                if (age < 10) {
                    System.out.println("Error: Age must be 10 or older.");
                }
            } else {
                // If input is not a number
                System.out.println("Error: Please enter a valid number for age.");
                scanner.nextLine(); // consume invalid input
            }
        }

        System.out.print("Enter your gender (male/female): ");
        String gender = scanner.nextLine().trim().toLowerCase();

        while (!gender.equals("male") && !gender.equals("female")) {
            System.out.println("Error: Gender must be either male or female.");
            System.out.print("Enter your gender: ");
            gender = scanner.nextLine().trim().toLowerCase();
        }

        // Generate random 4-digit user ID ending with 22
        Random random = new Random();
        int userID = 1000 + random.nextInt(9000); // Random 4-digit number
        userID = (userID / 100) * 100 + 22; // Ensure the last two digits are 22

        System.out.println("Your user ID has been generated: " + userID);

        System.out.print("Enter a password: ");
        String password = scanner.nextLine();

        while (!password.matches(".*[a-zA-Z].*") || !password.matches(".*\\d.*") || !password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) {
            System.out.println("Error: Password atleast  contain one letter, one number, and one special character.");
            System.out.print("Enter a password: ");
            password = scanner.nextLine();
        }

        // Now no file writing, just print the registration details to the console
        System.out.println("Your Registration successful!");
        System.out.println("Name: " + name);
        System.out.println("User ID: " + userID);
        System.out.println("Password: " + password);

        System.out.println("Now Enjoy Our services ");
    }
    private static void showUserMenu(Scanner scanner, OrderLinkedList orders) {
        while (true) {
            System.out.println("\n********************************************");
            System.out.println("**                USER MENU              **");
            System.out.println("********************************************");
            System.out.println("1. Order Food\n2. See Menu\n3. Give Feedback\n4. Calculate Bill\n5. View Special Offers\n6. End");

            int choice = -1;
            boolean validChoice = false;

            // Loop until valid number input
            while (!validChoice) {
                System.out.print("Enter your choice: ");
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    if (choice >= 1 && choice <= 6) {//condition for switch
                        validChoice = true;
                    } else {
                        System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.nextLine(); // Consume invalid input
                }
            }

            switch (choice) {
                case 1:
                    handleOrderFood(scanner, orders);
                    break;
                case 2:
                    showMenu();
                    break;
                case 3:
                    // Get and validate user's name (only letters allowed)
                    String userName = "";
                    boolean validName = false;
                    while (!validName) {
                        System.out.print("Enter your name (only letters allowed): ");
                        userName = scanner.nextLine().trim(); // Trim to remove leading/trailing spaces
                        if (userName.matches("[a-zA-Z]+")) {  // Name should only contain letters
                            validName = true;
                        } else {
                            System.out.println("Invalid name. Only letters (no spaces or numbers) are allowed.");
                        }
                    }

                    // Get and validate user's ID (it should be exactly 4 digits and end with '22')
                    String userId = "";
                    boolean validId = false;
                    while (!validId) {
                        System.out.print("Enter your ID (4 digits only): ");
                        userId = scanner.nextLine();

                        // Check if the ID is exactly 4 digits and ends with '22'
                        if (userId.matches("\\d{4}") && userId.endsWith("22")) {
                            validId = true;
                        } else {
                            System.out.println("Invalid ID. Does not match our records.");
                        }
                    }

                    // Ask the user whether they want to give a comment or asterisks as feedback
                    String feedbackType = "";
                    boolean validFeedbackType = false;
                    while (!validFeedbackType) {
                        System.out.println("Do you want to give a comment or asterisks for feedback? (Enter 'comment' or 'asterisks'): ");
                        feedbackType = scanner.nextLine().toLowerCase();

                        if (feedbackType.equals("comment") || feedbackType.equals("asterisks")) {
                            validFeedbackType = true;
                        } else {
                            System.out.println("Invalid choice. Please enter 'comment' or 'asterisks'.");
                        }
                    }

                    // Handle feedback based on the user's choice (comment or asterisks)
                    String feedback = "";
                    if (feedbackType.equals("asterisks")) {
                        // Validate that the feedback contains only asterisks
                        boolean validAsterisks = false;
                        while (!validAsterisks) {
                            System.out.println("Please enter your feedback (only '*' allowed):");
                            feedback = scanner.nextLine();
                            if (feedback.matches("[*]+")) {  // Feedback should only contain '*' characters
                                validAsterisks = true;
                            } else {
                                System.out.println("Invalid feedback. Only '*' characters are allowed.");
                            }
                        }
                    } else if (feedbackType.equals("comment")) {
                        // Validate that feedback is a normal comment (only letters and spaces allowed, no numbers or special characters)
                        boolean validComment = false;
                        while (!validComment) {
                            System.out.println("Please enter your feedback (letters and spaces only, no numbers or special characters):");
                            feedback = scanner.nextLine();
                            if (feedback.matches("[a-zA-Z ]+")) {  // Only letters and spaces allowed
                                validComment = true;
                            } else {
                                System.out.println("Invalid feedback. Only letters and spaces are allowed, no numbers or special characters.");
                            }
                        }
                    }

                    // Display the feedback
                    System.out.println("\nFeedback received:");
                    System.out.println("Name: " + userName);
                    System.out.println("ID: " + userId);
                    System.out.println("Thank you " + userName + " for your Feedback: " + feedback);

                    break;

                case 4:
                    calculateBill(scanner);
                    break;
                case 5:
                    showSpecialOffers(scanner);
                    break;
                case 6:
                    System.out.println("Thank you for using Our Cafe Management System. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }



//hasmap is used to store availbe dishes in cafe and there price
    private static void handleOrderFood(Scanner scanner, OrderLinkedList orders) {
        HashMap<String, Integer> menuPrices = new HashMap<>();
        menuPrices.put("Chai (Tea)", 150);
        menuPrices.put("Karak Chai", 180);
        menuPrices.put("Cold Coffee", 250);
        menuPrices.put("Mint Lemonade", 200);
        menuPrices.put("Lassi (Sweet)", 180);
        menuPrices.put("Soda (500ml)", 120);
        menuPrices.put("Samosa (Vegetable)", 80);
        menuPrices.put("Samosa (Chicken)", 90);
        menuPrices.put("Pakoras (Vegetable)", 200);
        menuPrices.put("Pakoras (Chicken)", 250);
        menuPrices.put("Chana Chaat", 250);
        menuPrices.put("Seekh Kebabs (3 pieces)", 600);
        menuPrices.put("Karachi Special Biryani", 650);
        menuPrices.put("Chicken Karahi", 850);
        menuPrices.put("Mutton Korma", 1100);
        menuPrices.put("Chicken Shawarma", 550);
        menuPrices.put("Beef Nihari", 1200);
        menuPrices.put("Chicken Pulao", 750);
        menuPrices.put("Chicken Club Sandwich", 450);
        menuPrices.put("Beef Burger", 500);
        menuPrices.put("Chicken Burger", 450);
        menuPrices.put("Cheese Sandwich", 400);
        menuPrices.put("Gulab Jamun (2 pieces)", 150);
        menuPrices.put("Kheer", 250);
        menuPrices.put("Falooda", 350);
        menuPrices.put("Kulfi", 250);

        // Validate dish input
        String dish = "";
        boolean validDish = false;

        // Loop until a valid dish is provided
        while (!validDish) {
            System.out.print("Enter dish name: ");
            dish = scanner.nextLine().trim();

            // Check if the dish is in the menu
            if (!menuPrices.containsKey(dish)) {
                System.out.println("Error: " + dish + " is not on the menu. Please select a valid dish.");
            } else {
                validDish = true; // Dish is valid
            }
        }

        // Validate quantity input
        int quantity = -1;
        boolean validQuantity = false;

        // Loop until a valid quantity is entered
        while (!validQuantity) {
            System.out.print("Enter quantity: ");
            if (scanner.hasNextInt()) {
                quantity = scanner.nextInt();
                scanner.nextLine(); // consume newline
                if (quantity <= 0) {
                    System.out.println("Error: Quantity must be a positive number.");
                } else {
                    validQuantity = true; // Quantity is valid
                }
            } else {
                System.out.println("Error: Quantity must be a valid number.");
                scanner.nextLine(); // consume invalid input
            }
        }

        // Validate phone number input
        String phoneNumber = "";
        boolean validPhoneNumber = false;

        // Loop until a valid phone number is entered
        while (!validPhoneNumber) {
            System.out.print("Enter your 11-digit phone number: ");
            phoneNumber = scanner.nextLine().trim();

            if (!phoneNumber.matches("\\d{11}")) {
                System.out.println("Error: Phone number must be 11 digits.");
            } else {
                validPhoneNumber = true; // Phone number is valid
            }
        }

        // Validate address input (House number, street, area)
        String address = "";
        boolean validAddress = false;

        while (!validAddress) {
            System.out.print("Enter your complete address (House number, street, area): ");
            address = scanner.nextLine().trim();

            // Ensure address contains house number, street, and area
            if (address.isEmpty()) {
                System.out.println("Error: Address cannot be empty.");
            } else {
                String[] addressParts = address.split(",");
                if (addressParts.length < 3) {
                    System.out.println("Error: Address must include house number, street, and area.");
                } else {
                    String houseNumber = addressParts[0].trim();
                    String street = addressParts[1].trim();
                    String area = addressParts[2].trim();

                    // Ensure house number is numeric and valid
                    if (houseNumber.isEmpty() || !houseNumber.matches("\\d+")) {
                        System.out.println("Error: House number must be numeric.");
                    } else if (street.isEmpty()) {
                        System.out.println("Error: Street name cannot be empty.");
                    } else if (area.isEmpty()) {
                        System.out.println("Error: Area name cannot be empty.");
                    } else {
                        validAddress = true; // Address is valid
                    }
                }
            }
        }

        // Calculate total price
        int price = menuPrices.get(dish); // Get the price from the menu
        int totalPrice = price * quantity;

        // Ask user for payment method (cash on delivery or online card)
        int paymentMethod = -1;
        boolean validPayment = false;

        while (!validPayment) {
            System.out.println("\nSelect payment method:");
            System.out.println("1. Online Card Payment");
            System.out.println("2. Cash on Delivery");

            System.out.print("Enter your choice (1 or 2): ");
            if (scanner.hasNextInt()) {
                paymentMethod = scanner.nextInt();
                scanner.nextLine(); // consume newline

                if (paymentMethod == 1 || paymentMethod == 2) {
                    validPayment = true; // Valid payment method
                } else {
                    System.out.println("Error: Please select either 1 (Online Card Payment) or 2 (Cash on Delivery).");
                }
            } else {
                System.out.println("Error: Invalid input. Please enter either 1 or 2.");
                scanner.nextLine(); // consume invalid input
            }
        }

        // Add order details to the linked list
        orders.addOrder(dish, quantity, phoneNumber, totalPrice, address, paymentMethod);

        // Display order confirmation with all details including address and payment method
        System.out.println("\nThank you for placing your order:");
        System.out.println("Dish: " + dish);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: ₹" + totalPrice);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Address: " + address);

        // Display payment method
        if (paymentMethod == 1) {
            System.out.println("Payment Method: Online Card Payment");
        } else if (paymentMethod == 2) {
            System.out.println("Payment Method: Cash on Delivery");
        }
    }
    private static void calculateBill(Scanner scanner) {
        // Updated HashMap with your provided menu items and prices
        HashMap<String, Integer> menuPrices = new HashMap<>();
        menuPrices.put("Chai (Tea)", 150);
        menuPrices.put("Karak Chai", 180);
        menuPrices.put("Cold Coffee", 250);
        menuPrices.put("Mint Lemonade", 200);
        menuPrices.put("Lassi (Sweet)", 180);
        menuPrices.put("Soda (500ml)", 120);
        menuPrices.put("Samosa (Vegetable)", 80);
        menuPrices.put("Samosa (Chicken)", 90);
        menuPrices.put("Pakoras (Vegetable)", 200);
        menuPrices.put("Pakoras (Chicken)", 250);
        menuPrices.put("Chana Chaat", 250);
        menuPrices.put("Seekh Kebabs (3 pieces)", 600);
        menuPrices.put("Karachi Special Biryani", 650);
        menuPrices.put("Chicken Karahi", 850);
        menuPrices.put("Mutton Korma", 1100);
        menuPrices.put("Chicken Shawarma", 550);
        menuPrices.put("Beef Nihari", 1200);
        menuPrices.put("Chicken Pulao", 750);
        menuPrices.put("Chicken Club Sandwich", 450);
        menuPrices.put("Beef Burger", 500);
        menuPrices.put("Chicken Burger", 450);
        menuPrices.put("Cheese Sandwich", 400);
        menuPrices.put("Gulab Jamun (2 pieces)", 150);
        menuPrices.put("Kheer", 250);
        menuPrices.put("Falooda", 350);
        menuPrices.put("Kulfi", 250);

        int totalBill = 0;
        String itemName;
        int itemQuantity;

        // Ask the user to input items they want to order
        System.out.println("Please enter the items you want to order. Type 'done' when finished.");
        while (true) {
            System.out.print("Enter item name: ");
            itemName = scanner.nextLine();

            if (itemName.equalsIgnoreCase("done")) {
                break;
            }

            // Check if the item is valid
            if (menuPrices.containsKey(itemName)) {
                System.out.print("Enter quantity for " + itemName + ": ");
                itemQuantity = scanner.nextInt();
                scanner.nextLine();  // consume newline

                // Calculate total bill
                totalBill += menuPrices.get(itemName) * itemQuantity;
            } else {
                System.out.println("Item not found in the menu. Please try again.");
            }
        }

        // Ask the user how they want to pay
        System.out.println("\nHow would you like to pay for your order?");
        System.out.println("1. Cash");
        System.out.println("2. Online");

        int paymentChoice = 0;
        boolean validChoice = false;
        while (!validChoice) {
            System.out.print("Enter your choice (1/2): ");
            paymentChoice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (paymentChoice == 1 || paymentChoice == 2) {
                validChoice = true; // valid input
            } else {
                System.out.println("Invalid choice. Please select either 1 or 2.");
            }
        }

        if (paymentChoice == 2) {
            boolean validOnlinePayment = false;
            int onlinePaymentChoice = 0;
            while (!validOnlinePayment) {
                System.out.println("You can pay via:");
                System.out.println("1. JazzCash");
                System.out.println("2. EasyPaisa");
                System.out.print("Choose your online payment option (1/2): ");
                onlinePaymentChoice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                if (onlinePaymentChoice == 1) {
                    System.out.println("Bill Paid via JazzCash.");
                    validOnlinePayment = true; // valid choice
                } else if (onlinePaymentChoice == 2) {
                    System.out.println("Bill Paid via EasyPaisa.");
                    validOnlinePayment = true; // valid choice
                } else {
                    System.out.println("Invalid payment option. Please select either 1 or 2.");
                }
            }
        } else if (paymentChoice == 1) {
            System.out.println("Please pay in cash at the counter.");
        }

        // Display the total bill
        System.out.println("\nYour total bill is: ₹" + totalBill);
    }

    private static void showMenu() {
        System.out.println("+-----------------------------------------------------------------++");
        System.out.println("|                    CAFE MENU                         |");
        System.out.println("+--------------------------------------------------------------------+");
        System.out.println("| Item                                                   | Price  |");
        System.out.println("+-----------------------------------------------------------------+");
        System.out.println("| Chai (Tea)                                             | ₹150   |");
        System.out.println("| Karak Chai                                             | ₹180   |");
        System.out.println("| Cold Coffee                                            | ₹250   |");
        System.out.println("| Mint Lemonade                                          | ₹200   |");
        System.out.println("| Lassi (Sweet)                                          | ₹180   |");
        System.out.println("| Soda (500ml)                                           | ₹120   |");
        System.out.println("| Samosa (Vegetable)                                     | ₹80    |");
        System.out.println("| Samosa (Chicken)                                       | ₹90    |");
        System.out.println("| Pakoras (Vegetable)                                    | ₹200   |");
        System.out.println("| Pakoras (Chicken)                                      | ₹250   |");
        System.out.println("| Chana Chaat                                            | ₹250   |");
        System.out.println("| Seekh Kebabs (3 pieces)                                | ₹600   |");
        System.out.println("| Karachi Special Biryani                                | ₹650   |");
        System.out.println("| Chicken Karahi                                         | ₹850   |");
        System.out.println("| Mutton Korma                                           | ₹1100  |");
        System.out.println("| Chicken Shawarma                                       | ₹550   |");
        System.out.println("| Beef Nihari                                            | ₹1200  |");
        System.out.println("| Chicken Pulao                                          | ₹750   |");
        System.out.println("| Chicken Club Sandwich                                  | ₹450   |");
        System.out.println("| Beef Burger                                            | ₹500   |");
        System.out.println("| Chicken Burger                                         | ₹450   |");
        System.out.println("| Cheese Sandwich                                        | ₹400   |");
        System.out.println("| Gulab Jamun (2 pieces)                                 | ₹150   |");
        System.out.println("| Kheer                                                  | ₹250   |");
        System.out.println("| Falooda                                                | ₹350   |");
        System.out.println("| Kulfi                                                  | ₹250   |");
        System.out.println("+-----------------------------------------------------------------+");
    }
    private static void showSpecialOffers(Scanner scanner) {
        // Display heading
        System.out.println("==================================================================");
        System.out.println("    \\\\\\\\\\\\\\\\\\ January 2025 Special Offers ////////////////////");
        System.out.println("==================================================================");

        // Display the special offers in a tabular format
        System.out.println("Offer No | Description                                            | Discount / Benefit");
        System.out.println("---------------------------------------------------------------");
        System.out.println("   1     | Get 2 or more plates of Chana Chaat with Free Cold Drinks|");
        System.out.println("   2     | 20% off on Seekh Kebabs                                 | 20% Discount");
        System.out.println("   3     | Free dessert with Mutton Korma                         | Free Dessert");
        System.out.println("---------------------------------------------------------------");

        // Ask the user if they are interested in the special offers
        String userInterest = "";
        while (!userInterest.equals("yes") && !userInterest.equals("no")) {
            System.out.print("Are you interested in any of these offers? (yes/no): ");
            userInterest = scanner.nextLine().toLowerCase();

            if (!userInterest.equals("yes") && !userInterest.equals("no")) {
                System.out.println("Error: Please enter 'yes' or 'no' only.");
            }
        }

        if (userInterest.equals("yes")) {
            int selectedOffer = 0;
            boolean validChoice = false;

            // Loop until a valid choice is selected
            while (!validChoice) {
                try {
                    System.out.print("Which offer would you like to choose? (1/2/3): ");
                    selectedOffer = scanner.nextInt();
                    scanner.nextLine(); // consume newline

                    // Validate input
                    if (selectedOffer >= 1 && selectedOffer <= 3) {
                        validChoice = true;
                    } else {
                        System.out.println("Error: Please choose a valid option between 1 and 3.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Error: Please enter a number (1, 2, or 3).");
                    scanner.nextLine(); // clear the invalid input
                }
            }

            // Process the selected offer
            double discount = 0.0;
            String offerMessage = "";

            switch (selectedOffer) {
                case 1:
                    offerMessage = "Get 2 or more plates of Chana Chaat with Free Cold Drinks!";
                    break;
                case 2:
                    offerMessage = "20% off on Seekh Kebabs!";
                    discount = 0.20; // 20% discount
                    break;
                case 3:
                    offerMessage = "Free dessert with Mutton Korma!";
                    break;
                default:
                    offerMessage = "Invalid offer selection!";
                    break;
            }

            System.out.println("Thank you for choosing: " + offerMessage);

            // Ask for quantity and calculate the final bill
            System.out.print("Please enter the quantity of items you would like to order: ");
            int quantity = scanner.nextInt();
            scanner.nextLine(); // consume newline

            int pricePerItem = 0;
            // Let's assume the price for the items selected is fixed for simplicity
            if (selectedOffer == 2) {
                pricePerItem = 750; // Seekh Kebabs price
            } else if (selectedOffer == 3) {
                pricePerItem = 1000; // Mutton Korma price with dessert
            } else {
                pricePerItem = 500; // Default price for hot drinks or generic offer
            }

            double totalBill = pricePerItem * quantity;

            // Apply discount if any
            if (discount > 0) {
                totalBill -= totalBill * discount; // Apply discount
            }

            System.out.println("Total Bill: ₹" + totalBill);

            // Ask user for payment method
            int paymentChoice = 0;
            while (paymentChoice != 1 && paymentChoice != 2) {
                System.out.print("How would you like to pay for your order? (1. Cash / 2. Online): ");
                try {
                    paymentChoice = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    if (paymentChoice != 1 && paymentChoice != 2) {
                        System.out.println("Error: Please enter a valid choice (1 or 2).");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Error: Please enter a valid number (1 or 2).");
                    scanner.nextLine();
                }
            }

            if (paymentChoice == 1) {
                System.out.println("Please pay in cash at the counter.");
            } else if (paymentChoice == 2) {
                System.out.println("You can pay online via:");
                System.out.println("1. JazzCash");
                System.out.println("2. EasyPaisa");
                int onlinePaymentChoice = 0;
                while (onlinePaymentChoice != 1 && onlinePaymentChoice != 2) {
                    System.out.print("Choose your online payment option (1/2): ");
                    try {
                        onlinePaymentChoice = scanner.nextInt();
                        scanner.nextLine(); // consume newline
                        if (onlinePaymentChoice == 1) {
                            System.out.println("Bill Paid via JazzCash.");
                        } else if (onlinePaymentChoice == 2) {
                            System.out.println("Bill Paid via EasyPaisa.");
                        } else {
                            System.out.println("Error: Please enter a valid option (1 or 2).");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Error: Please enter a valid number (1 or 2).");
                        scanner.nextLine(); // clear the invalid input
                    }
                }
            }

            // Delivery confirmation message
            System.out.println("Thank you for your order! Your parcel will be delivered soon.");
        } else {
            // If user is not interested
            System.out.println("Thank you for visiting! Keep enjoying our services.");
        }
    }


}





