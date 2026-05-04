package O2_DataTypesVariablesAndOperators;

import java.util.Scanner;

public class CalcUsingArithemeticAndRelational {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner (System.in);
		
		System.out.println("Enter First Number: ");
		double num1 = sc.nextDouble();
		
		System.out.println("Enter the Second Number: ");
		double num2 = sc.nextDouble();
		
		//Arithemetic Operatore
		System.out.println("**********Arithemetic Operatore*********");
		System.out.println("Addition :" + (num1+num2));
		System.out.println("Sub :" + (num1-num2));
		System.out.println("Multi :" + (num1*num2));
		System.out.println("Div :" + (num1/num2));
		System.out.println("Reminder :"+ (num1%num2));
		
		//Relational OPerator:
		System.out.println("*********Relational Operator***************");
		System.out.println("num1 == num1 is :"+(num1==num2));
		System.out.println("num1 != num1 is :"+(num1!=num2));
		System.out.println("num1 > num1 is :"+(num1 > num2));
		System.out.println("num1 < num1 is :"+(num1 < num2));
		System.out.println("num1 >= num1 is :"+(num1>=num2));
		System.out.println("num1 <= num1 is :"+(num1<=num2));
		
		
		
		sc.close();
	}
}
