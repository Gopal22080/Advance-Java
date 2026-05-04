package O5_MethodsInJava;

public class maximumOfThree {
	
	static int findMax(int a, int b , int c) {
		int max = 0 ;
		
		if(a>b && a>c) {
			max=a;
		}
		else if(b>c) {
			max=b;
		}
		else {
			max = c;
		}
		
		return max;
	}

	
	public static void main(String[] args) {
		
		int a = 10;
		int b = 25;
		int c = 20;
		
		int result = findMax(a, b, c);
		System.out.println("Maxmimum Number is "+ result);
		
	}

}
