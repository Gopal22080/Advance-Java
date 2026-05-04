package O3_ControlFlowStatement;

import java.util.Scanner;

public class EvenOrOdd {
	public static void main(String[] args) {
		
		
		Scanner sc= new Scanner (System.in);
		
		System.out.println("Enter First Number: ");
		int number=sc.nextInt();
		
		if(number%2==0) {
			System.out.println(number+ ": Is Even!");
		}else {
			System.out.println(number+ ": Is Odd!");
		}
		sc.close();
	}
}
