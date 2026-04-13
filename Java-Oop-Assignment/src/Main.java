public class Main {
    public static void main(String[] args) {

        // US-01 & US-02: Student
        Student s1 = new Student();
        s1.rollNo = 1;
        s1.name = "Lucky";
        s1.marks = 85.5;

        s1.displayStudent();
        s1.formatName();

        System.out.println("----------------------");

        // US-03: Array of marks
        int marks[] = {80, 75, 90, 85, 88};
        System.out.println("Marks of 5 Students:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println(marks[i]);
        }

        System.out.println("----------------------");

        // US-05 & US-06: Employee
        Employee e1 = new Employee(101, "Rahul", 30000);
        Employee e2 = new Employee(102, "Amit", 35000);

        e1.displayEmployee();
        e2.displayEmployee();

        System.out.println("----------------------");

        // US-07: Product (Encapsulation)
        Product p = new Product();
        p.setProductDetails(1, "Laptop");
        p.setPrice(50000);

        p.displayProduct();

        System.out.println("----------------------");

        // US-08: Inheritance
        CollegeStudent cs = new CollegeStudent();
        cs.rollNo = 25;
        cs.name = "Lucky";
        cs.marks = 92;
        cs.collegeName = "Gn Group Of Institue";

        cs.displayCollegeStudent();

        System.out.println("----------------------");

        // US-04: Method Overloading
        ProductBilling billing = new ProductBilling();

        System.out.println("Bill for 1 product: " + billing.calculateBill(100));
        System.out.println("Bill for 2 products: " + billing.calculateBill(100, 200));
        System.out.println("Bill for 3 products: " + billing.calculateBill(100, 200, 300));
    }
}