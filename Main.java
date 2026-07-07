public class Main {
    public static void main(String[] args) {
        EmployeeI employee = new EmployeeI("Abraham Jerico Timtim", 101, 25000.00);
        System.out.println("--- Employee Details ---");
        employee.display();

        System.out.println();

        Manager manager = new Manager("Marivic Prades", 102, 45000.00, 8);
        System.out.println("--- Manager Details ---");
        manager.display();
    }
}
