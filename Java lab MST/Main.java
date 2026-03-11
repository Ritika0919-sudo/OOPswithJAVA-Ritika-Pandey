import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(123456, "Ritika", 1000.0);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Initial balance: " + account.getBalance());
        boolean running = true;

        while (running) {
            System.out.println("Choose operation: 1=deposit 2=withdraw 3=exit");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dep = scanner.nextDouble();
                    try {
                        account.deposit(dep);
                        System.out.println("New balance: " + account.getBalance());
                    } catch (IOException e) {
                        System.err.println("Error logging transaction: " + e.getMessage());
                    } catch (IllegalArgumentException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double w = scanner.nextDouble();
                    try {
                        account.withdraw(w);
                        System.out.println("New balance: " + account.getBalance());
                    } catch (IOException e) {
                        System.err.println("Error logging transaction: " + e.getMessage());
                    } catch (InsufficientBalanceException e) {
                        System.err.println("Withdrawal failed: " + e.getMessage());
                    } catch (IllegalArgumentException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }

        scanner.close();
        System.out.println("Exiting program.");
    }
}