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
            System.out.println("4. Exit");
            System.out.println("Choose option ():");

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your balance is : " + balance);
                    break;
                case 2:
                    System.out.println("Enter your deposit amount : ");
                    int deposit = input.nextInt();
                    if (deposit > 0) {
                        balance += deposit;
                        System.out.println("Updated Balance : " + balance);
                    } else {
                        System.out.println("Invalid deposit amount.");
                    }
                    break;
                case 3:
                    System.out.println("Enter your withdraw amount : ");
                    int withdraw = input.nextInt();
                    if (withdraw > 0 && withdraw <= balance) {
                        balance -= withdraw;
                        System.out.println("Updated Balance : " + balance);
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient funds.");
                    } else {
                        System.out.println("Invalid withdraw amount.");
                    }
                    break;
                /*case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    input.close(); // Close the scanner
                   /*  System.exit(0); // Exit the program 
                    break;*/
                default:
                    System.out.println("Invalid number, please try again!!!");
            }
			
			System.out.println("Do you want another operation (y/n):");
			String yes = input.nextline();
			if (yes == y){
				continue;
			}else {
				break;
			}
            System.out.println();
        }
    }
}
