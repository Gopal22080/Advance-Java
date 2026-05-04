package Projects;

import java.util.Scanner;

public class libraryManagementSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int choice = 0;
		do {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Operations...");
		System.out.println("1 : Add Book");
		System.out.println("2 : View Book");
		System.out.println("3 : Delete Book");
		System.out.println("4 : Issue Book");
		System.out.println("0 : Exit");
		choice = sc.nextInt();
		
		libraryOperationSystem lp = new libraryOperationSystem();
		if(choice == 1) {
			System.out.println("**********ADD BOOK********");
			 	lp.addBook();
		}
		else if(choice == 2) {
			System.out.println("**********VIEW BOOK******");
			lp.viewBook();
		}
		else if(choice == 3) {
			System.out.println("*********DELETE BOOK*******");
			//FunctionCall
			lp.deleteBook();
			
		}
		else if (choice == 4) {
			System.out.println("**********ISSUE BOOK*******");
			lp.issueBook();
			
		}
		
		else if (choice == 0) {
			System.out.println("********THANK YOUH********");
		}
		else {
			System.out.println("****INVALID CHOICE*********");
		}
		}while(choice != 0);
	}

	
}
