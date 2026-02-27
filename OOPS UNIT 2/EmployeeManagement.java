class Employee {

   
    private int empId;
    private String name;
    private double salary;

    
    public Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    
    public int getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    
    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary amount");
        }
    }

    
    public void displayDetails() {
        System.out.println("Employee ID : " + empId);
        System.out.println("Name        : " + name);
        System.out.println("Salary      : " + salary);
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {

        Employee emp1 = new Employee(101, "Ravi", 25000);
        Employee emp2 = new Employee(102, "Anu", 30000);

        System.out.println("Employee 1 Details");
        emp1.displayDetails();

        System.out.println("\nEmployee 2 Details");
        emp2.displayDetails();

        System.out.println("\nUpdating salary of Employee 1");
        emp1.setSalary(28000);

        System.out.println("\nEmployee 1 Updated Details");
        emp1.displayDetails();
    }
}
