import java.util.Scanner;

public class EmployeeTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee emp = new Employee();

        System.out.print("Enter Employee ID: ");
        emp.setId(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        emp.setName(sc.nextLine());

        System.out.print("Enter Department: ");
        emp.setDepartment(sc.nextLine());

        System.out.print("Enter Monthly Salary: ");
        emp.setSalary(sc.nextDouble());

        System.out.println("\nEmployee Details");
        emp.displayDetails(true);

        sc.close();
    }
}