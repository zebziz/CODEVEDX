public class Employee {

    // Private fields (Encapsulation)
    private int id;
    private String name;
    private String department;
    private double salary;

    // Default constructor
    public Employee() {
    }

    // Parameterized constructor
    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary cannot be negative.");
        }
    }

    // Method to calculate annual salary
    public double calculateAnnualSalary() {
        return salary * 12;
    }

    // Method Overloading
    public void displayDetails() {
        System.out.println(this);
    }

    public void displayDetails(boolean showAnnualSalary) {
        System.out.println(this);

        if (showAnnualSalary) {
            System.out.println("Annual Salary: " + calculateAnnualSalary());
        }
    }

    // Override toString()
    @Override
    public String toString() {
        return "Employee ID: " + id +
                "\nName: " + name +
                "\nDepartment: " + department +
                "\nMonthly Salary: " + salary;
    }
}