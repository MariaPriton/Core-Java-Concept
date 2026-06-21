package Abstract;


abstract class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public abstract double calculateSalary();

    public void showDetails() {
        System.out.println("Employee: " + name + ", ID: " + id);
    }
}

class FullTimeEmployee extends Employee {
    double monthlySalary;

    FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;

    PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

public class AbstractWithConstructorExample {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee("Alice", 101, 50000);
        e1.showDetails();
        System.out.println("Salary: " + e1.calculateSalary());

        Employee e2 = new PartTimeEmployee("Bob", 102, 200, 80);
        e2.showDetails();
        System.out.println("Salary: " + e2.calculateSalary());
    }
}
