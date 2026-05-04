package O4_ClassAndObject;		
		class Student {
		    // Attributes
		    String name;
		    int age;

		    // Constructor to initialize attributes
		    Student(String n, int a) {
		        name = n;
		        age = a;
		    }

		    // Method to display student details
		    void displayDetails() {
		        System.out.println("Name: " + name);
		        System.out.println("Age: " + age);
		    }
		}
		
		public class classStudentWhithAttribute {

			public static void main(String[] args) {

		        // Create a Student object
		        Student s1 = new Student("Gopal", 21);

		        // Display student details
		        s1.displayDetails();
		    }
		}

		
