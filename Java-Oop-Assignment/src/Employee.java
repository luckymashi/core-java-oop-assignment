public class Employee {
    int empId;
    String empName;
    double salary;

    static String companyName = "Gn Group Of Institute";

    // Constructor
    Employee(int empId, String empName, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + empName);
        System.out.println("Salary: " + salary);
        System.out.println("Company: " + companyName);
    }
}