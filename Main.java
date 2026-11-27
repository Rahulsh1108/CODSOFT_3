import java.util.Scanner;

public class Main {
    private static final String CORRECT_PIN = "1234";
    private static final double DAILY_WITHDRAWAL_LIMIT = 20000.0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 10000.0;
        double withdrawnToday = 0.0;
        int attempts = 0;
        boolean authenticated = false;

        System.out.println("=================================");
        System.out.println("           WELCOME TO ATM");
        System.out.println("=================================");

        while (attempts < 3) {
            System.out.print("Enter your 4-digit PIN: ");
            String pin = sc.next();

            if (pin.equals(CORRECT_PIN)) {
                authenticated = true;
                break;
            }

            attempts++;
            System.out.println("Incorrect PIN. Attempts left: " + (3 - attempts));
        }

        if (!authenticated) {
            System.out.println("Too many incorrect attempts. Your session is locked.");
            sc.close();
            return;
        }

        int choice;

        do {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid menu number.");
                sc.next();
                choice = 0;
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.printf("Available balance: Rs. %.2f%n", balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: Rs. ");
                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount.");
                        sc.next();
                        break;
                    }

                    double deposit = sc.nextDouble();
                    if (deposit <= 0) {
                        System.out.println("Deposit amount must be greater than zero.");
                    } else {
                        balance += deposit;
                        System.out.printf("Deposit successful. New balance: Rs. %.2f%n", balance);
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: Rs. ");
                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount.");
                        sc.next();
                        break;
                    }

                    double withdrawal = sc.nextDouble();

                    if (withdrawal <= 0) {
                        System.out.println("Withdrawal amount must be greater than zero.");
                    } else if (withdrawal > balance) {
                        System.out.println("Insufficient balance.");
                    } else if (withdrawnToday + withdrawal > DAILY_WITHDRAWAL_LIMIT) {
                        System.out.printf("Daily withdrawal limit is Rs. %.2f.%n",
                                DAILY_WITHDRAWAL_LIMIT);
                    } else {
                        balance -= withdrawal;
                        withdrawnToday += withdrawal;
                        System.out.printf("Please collect your cash. Remaining balance: Rs. %.2f%n",
                                balance);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using our ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1 to 4.");
            }

        } while (choice != 4);

        sc.close();
    }
}
