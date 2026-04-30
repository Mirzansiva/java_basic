import java.util.Scanner;

class Grade_Calculator{
	public static void main(String args[]){
		double m1;
		double m2;
		double m3;
		double total;
		double ave;
		String result;
		
		Scanner input = new Scanner(System.in);
		System.out.println("Enter marks for subject 1 :");
		m1 = input.nextDouble();
		System.out.println("Enter marks for subject 2 :");
		m2 = input.nextDouble();
		System.out.println("Enter marks for subject 3 :");
		m3 = input.nextDouble();
		
		total = m1 + m2 + m3;
		
		ave = total / 3;
		
		if (ave >= 75 && ave <= 100){
			result = "A";
		}else if (ave >= 65){
			result = "B";
		}else if (ave >= 55){
			result = "C";
		}else if (ave >= 35){
			result = "S";
		}else if (ave >= 0 && ave <35){
			result = "F";
		}else {
			result = "invalid marks ";
		}
		System.out.println("your result is :"+result);
	}
}
		
		