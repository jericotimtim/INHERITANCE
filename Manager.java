public class Manager extends EmployeeI {
    private int size;

    public Manager(String name, int id, double salary, int size) {
        super(name, id, salary);
        this.size = size;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Team Size: " + size);
    }
}
