import java.util.Scanner;

class Employee {
    int empId;
    String empName;
    double basicSalary, hra, da, grossSalary;

    // Constructor
    Employee(int id, String name, double salary) {
        empId = id;
        empName = name;
        basicSalary = salary;
    }

    // Method to calculate salary
    void calculateSalary() {
        hra = 0.20 * basicSalary;
        da = 0.10 * basicSalary;
        grossSalary = basicSalary + hra + da;
    }

    // Method to display details
    void display() {
        System.out.println("Employee ID      : " + empId);
        System.out.println("Employee Name    : " + empName);
        System.out.println("Basic Salary     : " + basicSalary);
        System.out.println("HRA              : " + hra);
        System.out.println("DA               : " + da);
        System.out.println("Gross Salary     : " + grossSalary);
        System.out.println("--------------------------------");
    }
}

public class SalaryCalculation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nEnter details of Employee " + i);

            System.out.print("Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Employee Name: ");
            String name = sc.next();   // OK for single-word names

            System.out.print("Basic Salary: ");
            double salary = sc.nextDouble();

            Employee emp = new Employee(id, name, salary);
            emp.calculateSalary();
            emp.display();
        }

        sc.close();
    }
}
