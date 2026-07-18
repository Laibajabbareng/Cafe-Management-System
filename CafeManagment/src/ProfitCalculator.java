class ProfitCalculator {
    private double totalSales;
    private double totalOffers;
    private double totalExpenses;
    private double employeeSalaries;

    // Constructor to initialize values
    public ProfitCalculator() {
        totalSales = 0;
        totalOffers = 0;
        totalExpenses = 0;
        employeeSalaries = 0;
    }

    // Add sales for the month
    public void addSales(double sales) {
        totalSales += sales;
    }

    // Add discount/offers for the month
    public void addOffers(double offers) {
        totalOffers += offers;
    }

    // Add expenses for the month (including salaries)
    public void addExpenses(double expenses) {
        totalExpenses += expenses;
    }

    // Add employee salaries for the month
    public void addEmployeeSalaries(double salary) {
        employeeSalaries += salary;
    }

    // Calculate the total remaining profit after expenses and offers (ensuring no negative profit)
    public double calculateRemainingProfit() {
        double expensesWithSalaries = totalExpenses + employeeSalaries;
        double remainingProfit = totalSales - totalOffers - expensesWithSalaries;
        // If profit is negative, return 0
        return Math.max(remainingProfit, 0);  // This ensures profit never goes below 0
    }

    // Display the profit details
    public void displayProfitDetails() {
        System.out.println("\nProfit Details for the Month:");
        System.out.println("Total Sales: Rs" + totalSales);
        System.out.println("Total Offers/Discounts Given: Rs" + totalOffers);
        System.out.println("Total Expenses (Excluding Salaries): Rs" + totalExpenses);
        System.out.println("Total Salaries of Employees: Rs" + employeeSalaries);
        System.out.println("Remaining Profit: Rs" + calculateRemainingProfit());
    }
}
