import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.of("pt", "BR"));
        var scanner = new Scanner(System.in);

        // Apresentacao do nome do sistema
        System.out.println("===- FINNANCE -===");

        // Solicitacao do nome do usuario
        System.out.println("Enter your name:");
        String userName = scanner.nextLine();

        //Solicitacao do salario mensal do usuario
        System.out.println("Enter your salary:");
        double userSalary = scanner.nextDouble();

        // Solicitacao de 3 despesas do Usuario
        System.out.println("Enter your expense 01:");
        double expense1 = scanner.nextDouble();

        System.out.println("Enter your expense 02:");
        double expense2 = scanner.nextDouble();

        System.out.println("Enter your expense 03:");
        double expense3 = scanner.nextDouble();

        // Soma de todas despesas do usuario
        double totalExpenses = expense1 + expense2 + expense3;

        // Restante do salario do usuario
        double remainingBalance = userSalary - totalExpenses;

        // Relatorio ao usuario de gastos
        System.out.println("===- FINANCIAL REPORT -===");
        System.out.printf("Name: %s \nIncome: %.2f \nExpenses: %.2f \nBalance: %.2f \n", userName, userSalary, totalExpenses, remainingBalance);

        scanner.close();





    }
}
