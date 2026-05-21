public class Employee {

    private int id;
    private String name;
    private double salary;

    private static int employeeCount = 0;
    private static int nextId = 1000;

    public static String companyName = "TechCorp";

    private static double totalSalary = 0;

    public Employee(String name, double salary) {

        id = nextId;
        nextId++;

        this.name = name;
        this.salary = salary;

        employeeCount++;

        totalSalary += salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {

        totalSalary = totalSalary - this.salary;

        this.salary = salary;

        totalSalary = totalSalary + salary;
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }

    public static double getTotalSalary() {
        return totalSalary;
    }

    public static double getAverageSalary() {

        if (employeeCount == 0) {
            return 0;
        }

        return totalSalary / employeeCount;
    }
}