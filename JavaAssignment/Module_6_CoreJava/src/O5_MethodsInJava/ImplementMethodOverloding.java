package O5_MethodsInJava;

public class ImplementMethodOverloding {

	    static int add(int a, int b) {
	        return a + b;
	    }
	    static double add(double a, double b) {
	        return a + b;
	    }

	    static String add(String a, String b) {
	        return a + b;
	    }

	    public static void main(String[] args) {

	        System.out.println("Int addition: " + add(10, 20));
	        System.out.println("Double addition: " + add(10.5, 20.5));
	        System.out.println("String addition: " + add("Hello ", "Java"));
	    }
	}



