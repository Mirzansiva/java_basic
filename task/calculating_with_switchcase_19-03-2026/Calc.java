import java.util.Scanner;
class Calc{
	public static void main(String args[]){
		Scanner input = new Scanner (System.in);
		
		
		System.out.print("Enter the first number :");
		double num1 = input.nextDouble();
		
		
		System.out.println("Enter the second number :");
		double num2 = input.nextDouble();
		
		System.out.println("Choose operators :");
		
		System.out.println("1. Addition (+)");
		System.out.println("2. Subsraction (-)");
		System.out.println("3. Multiplication (*)");
		System.out.println("4. Division (/)");
		
		System.out.println("Choose your operators :");
		int choice = input.nextInt();
		System.out.print("you can only enter 1 to 4 numbers ");
			
				
		 switch (choice){
			 
			case 1:
				System.out.println("Result is :" + (num1 + num2));
				break;
				
				
			case 2:
				 System.out.println("Result is :" + (num1 - num2));
				break;
				
				
			case 3:
				System.out.println("Result is :" + (num1 * num2));
				break;
				
				
			case 4:
				if (num2 != 0) {
					System.out.println("Result is :" + (num1 / num2));
				} else {
					System.out.println("Error : In here we can't divide by zero");
				}
				break;

			default:
				System.out.println("Invalid number can't accept here");
		 }
	}
}

											
		
			
			
		
		
		