import java.util.Scanner;

public class Jco {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("**************ATM SERVICE**************");
        
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        int passwordAttempts = 3;
        
        while (passwordAttempts > 0) {
            System.out.println("Select an option:");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.println("Checking balance...");
                    // Add balance checking logic here
                    break;
                case 2:
                    System.out.println("Withdrawing money...");
                    // Add money withdrawal logic here
                    break;
                case 3:
                    System.out.println("Exiting ATM service. Goodbye, " + name + "!");
                    return; // Exit the program
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        System.out.println("Out of attempts. Access denied.");
    }
}