package O6_ObjectOrientedProgramming;

class Person {
    String name;

    void displayName() {
        System.out.println("Name: " + name);
    }
}

class Employee extends Person {
    int empId;

    void displayId() {
        System.out.println("Employee ID: " + empId);
    }
}

class Manager extends Employee {
    String department;

    void displayDepartment() {
        System.out.println("Department: " + department);
    }
}


public class MultilevelInheritence {
public static void main(String[] args) {
	
	 Manager m = new Manager();

     m.name = "Rahul";
     m.empId = 101;
     m.department = "IT";

     m.displayName();        // from Person
     m.displayId();          // from Employee
     m.displayDepartment();  // from Manager
  }
	
}
