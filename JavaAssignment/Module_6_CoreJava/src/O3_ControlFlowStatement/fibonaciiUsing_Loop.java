package O3_ControlFlowStatement;
import java.util.Scanner;
public class fibonaciiUsing_Loop {
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		        
		        System.out.print("Enter the number : ");
		        int n = sc.nextInt();
		        
		        int a = 0, b = 1;
		        System.out.print("Fibonacci Series is : ");
		        for(int i = 1; i <= n; i++) {
		            System.out.print(a + " ");
		            int c = a + b;
		            a = b;
		            b = c;
		        }
		        
		        sc.close();
		    }
		}

		

