import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.of("pt", "BR"));
        var scanner = new Scanner(System.in);

        // Display the system name.
        System.out.println("===- FINNANCE -===");

        // Request the user's name.
        System.out.println("Enter your name:");
        String userName = scanner.nextLine();

        // Request the user's monthly salary.
        System.out.println("Enter your salary:");
        double userSalary = scanner.nextDouble();

        // Validate the monthly salary
        if (userSalary < 0) {
            System.out.println("Invalid salary.");
            scanner.close();
            return;
        }

        // Request the user's three expenses.
        System.out.println("Enter your expense 01:");
        double expense1 = scanner.nextDouble();

        // Validate the first expense
        if (expense1 < 0) {
            System.out.println("Invalid expense.");
            scanner.close();
            return;
        }

        System.out.println("Enter your expense 02:");
        double expense2 = scanner.nextDouble();

        // Validate the second expense
        if (expense2 < 0) {
            System.out.println("Invalid expense.");
            scanner.close();
            return;
        }

        System.out.println("Enter your expense 03:");
        double expense3 = scanner.nextDouble();

        // Validate the third expense
        if (expense3 < 0) {
            System.out.println("Invalid expense.");
            scanner.close();
            return;
        }

        // Calculate the total expenses.
        double totalExpenses = expense1 + expense2 + expense3;

        // Calculate the remaining balance.
        double remainingBalance = userSalary - totalExpenses;

        // Display the financial report
        System.out.println("===- FINANCIAL REPORT -===");
        System.out.printf("Name: %s \nIncome: %.2f \nExpenses: %.2f \nBalance: %.2f \n", userName, userSalary, totalExpenses, remainingBalance);

        // Classify the financial balance.
        if (remainingBalance > 0) {
            System.out.println("Positive balance");
        } else if (remainingBalance == 0) {
            System.out.println("Zero balance");
        } else {
            System.out.println("Negative balance");
        }

        scanner.close();





    }
}
