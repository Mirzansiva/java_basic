import java.util.Scanner;

class ATM {
    public static void main(String args[]) {
        int balance = 10000;
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.print("Choose option: ");

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your balance is : " + balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    int deposit = input.nextInt();
                    if (deposit > 0) {
                        balance = balance + deposit;
                        System.out.println("Updated Balance: " + balance);
                    } else {
                        System.out.println("Invalid deposit amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdraw amount: ");
                    int withdraw = input.nextInt();
                    if (withdraw > 0 && withdraw <= balance) {
                        balance = balance - withdraw;
                        System.out.println("Updated Balance: " + balance);
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient funds.");
                    } else {
                        System.out.println("Invalid withdraw amount.");
                    }
                    break;


                default:
                    System.out.println("Invalid choice!");
            }

           
            input.nextLine(); 

            System.out.print("Do you want another operation (y/n): ");
            String yes = input.nextLine();

            if (yes.equals("y")) {
                continue;
            } else {
                System.out.println("Thank you!");
                break;
            }

        }
    }
}