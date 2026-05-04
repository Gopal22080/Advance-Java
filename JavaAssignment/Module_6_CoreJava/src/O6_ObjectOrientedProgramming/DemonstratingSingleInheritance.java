package O6_ObjectOrientedProgramming;

class Vehicle {
    void run() {
        System.out.println("Vehicle is running");
    }
}

class Bike extends Vehicle {
    void speed() {
        System.out.println("Bike speed is 60 km/hr");
    }
}

public class DemonstratingSingleInheritance {
	public static void main(String[] args) {

        Bike b = new Bike();

        b.run();   
        b.speed(); 
     }
	}

