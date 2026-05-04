package O4_ClassAndObject;

class Employee {
    private String name;
    private int salary;

    		public void setName(String name) {
        this.name = name;
    		}

    public String getName() {
        return name;
    }

    public void setSalary(int salary) {
        this.salary = salary;
 }


    	public int getSalary() {
        return salary;
    }
}


public class EncapsulationUsingGetterSetter {
    public static void main(String[] args) {

        Employee emp = new Employee();

      emp.setName("Rahul");
        emp.setSalary(30000);

        System.out.println(emp.getName());
        System.out.println(emp.getSalary());
    }
}
