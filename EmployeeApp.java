import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeApp {

    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

    System.out.println("\n===== Employee Management System =====");
    System.out.println("1. Add Employee");
    System.out.println("2. View All Employees");
    System.out.println("3. Search Employee by ID");
    System.out.println("4. Update Employee Department");
    System.out.println("5. Exit");

    System.out.print("Enter your choice: ");
    int choice = sc.nextInt();

    switch (choice) {
       case 1:
    System.out.print("Enter Employee ID: ");
    int id = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter Employee Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Department: ");
    String department = sc.nextLine();

    System.out.print("Enter Salary: ");
    double salary = sc.nextDouble();

    Employee emp = new Employee(id, name, department, salary);
    employees.add(emp);

    System.out.println("Employee added successfully!");
    break;

    case 2:
    if (employees.isEmpty()) {
        System.out.println("No employees found!");
    } else {
        for (Employee e : employees) {
            System.out.println("ID: " + e.id);
            System.out.println("Name: " + e.name);
            System.out.println("Department: " + e.department);
            System.out.println("Salary: " + e.salary);
        }
    }
    break;
    
        case 3:
    System.out.print("Enter Employee ID to search: ");
    int searchId = sc.nextInt();

    boolean found = false;

    for (Employee e : employees) {
        if (e.id == searchId) {
            System.out.println("Employee Found!");
            System.out.println("ID: " + e.id);
            System.out.println("Name: " + e.name);
            System.out.println("Department: " + e.department);
            System.out.println("Salary: " + e.salary);
            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Employee not found!");
    }
    break;

case 4:
    System.out.print("Enter Employee ID: ");
    int updateId = sc.nextInt();
    sc.nextLine();

    boolean updated = false;

    for (Employee e : employees) {
        if (e.id == updateId) {
            System.out.print("Enter New Department: ");
            e.department = sc.nextLine();

            System.out.println("Department updated successfully!");
            updated = true;
            break;
        }
    }

    if (!updated) {
        System.out.println("Employee not found!");
    }
    break;

case 5:
    System.out.println("Thank you for using Employee Management System!");
    sc.close();
    return;

default:
    System.out.println("Invalid choice! Please try again.");

    }
}
    }
}