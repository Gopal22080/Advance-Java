package O4_ClassAndObject;

	class student1{
		String name;
		int age;
		String cource;
		
	//Default Constructor
		student1(){
			name = " Unknown";
			age = 0;
			cource = " Not Selected";
		}
		
		
	// Constructor whith one parameter
		student1(String n){
			name = n;
			age = 18;
			cource = "Not Selected";
		}
		
		//Constructor with two parameter
		
		student1(String n, int a){
			name = n;
			age = a;
			cource = "Not Selected";
		}
		
		// Constructor with 3 parameter
		student1(String n, int a , String cource){
				
			name = n;
			age = a;
			this.cource = cource;

		}
		void display() {
			System.out.println("Name :"+name+", Age :"+age+ ", Cource :"+cource );
		}
	}
	

public class constructorOverloding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		student1 s1 = new student1();
		student1 s2 = new student1("Gopal");
		student1 s3 = new student1("Rahul", 20);
		student1 s4 = new student1("Om", 22,"Java");

		
		s1.display();
		s2.display();
		s3.display();
		s4.display();
	}

	
}
