package O3_ControlFlowStatement;

import java.util.Scanner;

public class menuUsingSwitch_Case {

	public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);
		        int choice;

		        do {
		            // Display menu
		            System.out.println("\n--- Menu ---");
		            System.out.println("1. Say Hello");
		            System.out.println("2. Display Current Year");
		            System.out.println("3. Exit");
		            System.out.print("Enter your choice: ");
		            choice = sc.nextInt();

		            // Switch-case to handle choices
		            switch(choice) {
		                case 1:
		                    System.out.println("Hello, Gopu!");
		                    break;
		                case 2:
		                    System.out.println("Current Year: 2025");
		                    break;
		                case 3:
		                    System.out.println("Exiting program...");
		                    break;
		                default:
		                    System.out.println("Invalid choice! Try again.");
		            }
		        } while(choice != 3);

		        sc.close();
		    }
		}

