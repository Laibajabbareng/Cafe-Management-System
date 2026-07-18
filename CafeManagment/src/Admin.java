import java.util.Scanner;

class Admin {
    private final String password = "admin123"; // Hardcoded admin password in string by keyword that means when it done it cannot chnages
    private Scanner scanner; // Scanner object for inputs

    // Constructor for scanner
    public Admin() {
        scanner = new Scanner(System.in); // Initialize scanner for reading inputs
    }

    // Validate entered password
    public boolean login(String enteredPassword) {
        return enteredPassword.equals(password); // Compare entered password with the hardcoded password
    }

    // Display admin menu with options
    public void showAdminMenu() {
        System.out.println("\nChoose an option:");
        System.out.println("1. Check Profit");
        System.out.println("2. Exit");
    }

    // Method to check profit
    public void checkProfit(ProfitCalculator profitCalculator) {
        // Get sales, offers, expenses, and salaries data for the month with user validation
        double sales = getPositiveDoubleInput("Enter total sales for the month: Rs");//getpositibedoubee input use to check that user cannot enter wrong values
        double offers = getPositiveDoubleInput("Enter total offers/discounts given this month: Rs");
        double expenses = getPositiveDoubleInput("Enter total expenses (excluding salaries) for the month: Rs");
        double salaries = getPositiveDoubleInput("Enter total employee salaries for the month: Rs");

        // Adding the values to the profitCalculator object for calculation
        profitCalculator.addSales(sales);//thsi are function addsales in profit calacultor class ,so that they can call simply
        profitCalculator.addOffers(offers);
        profitCalculator.addExpenses(expenses);
        profitCalculator.addEmployeeSalaries(salaries);

        // Display profit details after calculation
        profitCalculator.displayProfitDetails();
    }

    // Method that ensures only positive values are entered for profit calculations
    private double getPositiveDoubleInput(String prompt) {
        double value = -1; // Initialize value with an invalid number
        while (value <= 0) { // Repeat until the value is positive
            System.out.print(prompt); // Show the prompt message
            if (scanner.hasNextDouble()) { // Check if the input is a valid double
                value = scanner.nextDouble();
                if (value <= 0) { // Check if the value is positive
                    System.out.println("Error: The value must be a positive number. Please try again.");
                }
            } else {
                System.out.println("Error: Invalid input. Please enter a valid number.");
                scanner.next(); // Consume the invalid input to avoid infinite loop
            }
        }
        return value; // Return the valid positive value
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner for reading admin input
        Admin admin = new Admin(); // Create an Admin object
        ProfitCalculator profitCalculator = new ProfitCalculator(); // Create an instance of ProfitCalculator

        // Admin login process
        System.out.print("Enter admin password: ");
        String enteredPassword = scanner.nextLine(); // Read entered password

        if (admin.login(enteredPassword)) {
            System.out.println("Admin login successful!"); // If user entered password is correct

            boolean exit = false; // Variable to control the exit condition of the menu loop
            while (!exit) {
                admin.showAdminMenu(); // Show the admin menu with options

                int choice = scanner.nextInt(); // Read the user input
                scanner.nextLine();  // Consume the newline character left by nextInt()

                switch (choice) {
                    case 1:
                        admin.checkProfit(profitCalculator); // Call the mmethod to check profit
                        break;
                    case 2:
                        exit = true; // Exit the menu loop
                        System.out.println("Exiting...");
                        break;
                    default:
                        // If the choice is invalid
                        System.out.println("Invalid choice, please try again.");
                        break;
                }
            }
        } else {
            // If the entered password is incorrect then denies
            System.out.println("Invalid password. Access denied.");
        }

        scanner.close(); // Close the scanner
    }
}
