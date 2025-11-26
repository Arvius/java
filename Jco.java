import java.util.Scanner;

public class Jco {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("**************ATM SERVICE**************");

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        char again = 'Y';
        while (again == 'Y' || again == 'y') {
            int passwordAttempts = 3;
            while (passwordAttempts > 0) {
                System.out.print("Enter your password: ");
                int password = scanner.nextInt();

                if (password == 1234) {
                    System.out.println("Welcome " + name + " to the ATM service.");
                    break; // Exit the password entry loop if the password is correct
                } else {
                    passwordAttempts--;
                    System.out.println("Incorrect password. You have " + passwordAttempts + " attempt(s) left.");
                }
            }

            if (passwordAttempts == 0) {
                System.out.println("Out of attempts. Access denied.");
                break; // Exit the program if out of password attempts
            }

            System.out.println("Select an option:");
            System.out.println("1. Deposit Money");
            System.out.println("2. Check Balance");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            double balance = 0.0;
            switch (choice) {
                case 1:
                    System.out.println("Enter the amount to deposit: ");
                    // Add deposit logic here
                    if (scanner.hasNextDouble()) {
                        double depositamount = scanner.nextDouble();
                        if (depositamount > 0){
                            balance += depositamount;
                            System.out.println("Deposited: " + depositamount);

                        }
                    } else {
                        System.out.println("Invalid amount entered.");
                        scanner.next(); // Clear the invalid input
                    }
                    break;
                case 2:
                    System.out.println("Checking balance...");
                    // Add balance checking logic here
                    if (scanner.hasNextDouble()) {
                        balance = scanner.nextDouble();
                        System.out.println("Current Balance: " + balance);
                    } else {
                        System.out.println("Invalid balance entered.");
                        scanner.next(); // Clear the invalid input
                    }
                    break;
                case 3:
                    System.out.println("Withdrawing money...");
                    // Add money withdrawal logic here
                    if (scanner.hasNextDouble()) {
                        double withdrawAmount = scanner.nextDouble();
                        System.out.println("Withdrew: " + withdrawAmount);
                    } else {
                        System.out.println("Invalid amount entered.");
                        scanner.next(); // Clear the invalid input
                    }
                    break;
                case 4:
                    System.out.println("Exiting ATM service. Goodbye, " + name + "!");
                    return; // Exit the program
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            System.out.print("Do you want to perform another transaction? (Y/N): ");
            again = scanner.next().charAt(0);
        }
    }
}