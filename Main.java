
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeService();

        int choice = 0;

        do {

            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee Details");
            System.out.println("5. Update Employee Salary");
            System.out.println("6. Delete Employee");
            System.out.println("7. Display Employees by Department");
            System.out.println("8. Display Highest Paid Employee");
            System.out.println("9. Display Average Salary");
            System.out.println("10. Exit");

            System.out.print("Enter Your Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = Double.parseDouble(sc.nextLine());

                        if (salary < 0) {
                            System.out.println("Salary cannot be negative.");
                            break;
                        }

                        Employee e = new Employee(
                            name, email, department, salary
                        );

                        service.addEmployee(e);
                        break;


                    case 2:

                        service.viewAllEmployees();
                        break;


                    case 3:

                        System.out.print("Enter Employee ID: ");
                        int searchId = Integer.parseInt(sc.nextLine());

                        if (searchId <= 0) {
                            System.out.println("Invalid employee ID.");
                            break;
                        }

                        service.searchEmployee(searchId);
                        break;


                    case 4:

                        System.out.print("Enter Employee ID: ");
                        int updateId = Integer.parseInt(sc.nextLine());

                        if (updateId <= 0) {
                            System.out.println("Invalid employee ID.");
                            break;
                        }

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Email: ");
                        String newEmail = sc.nextLine();

                        System.out.print("Enter New Department: ");
                        String newDepartment = sc.nextLine();

                        Employee emp = new Employee(
                            updateId,
                            newName,
                            newEmail,
                            newDepartment,
                            0
                        );

                        service.updateEmployee(emp);
                        break;


                    case 5:

                        System.out.print("Enter Employee ID: ");
                        int salaryId = Integer.parseInt(sc.nextLine());

                        if (salaryId <= 0) {
                            System.out.println("Invalid employee ID.");
                            break;
                        }

                        System.out.print("Enter New Salary: ");
                        double newSalary =
                            Double.parseDouble(sc.nextLine());

                        service.updateSalary(salaryId, newSalary);
                        break;


                    case 6:

                        System.out.print("Enter Employee ID: ");
                        int deleteId = Integer.parseInt(sc.nextLine());

                        if (deleteId <= 0) {
                            System.out.println("Invalid employee ID.");
                            break;
                        }

                        service.deleteEmployee(deleteId);
                        break;


                    case 7:

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        service.displayByDepartment(dept);
                        break;


                    case 8:

                        service.highestPaidEmployee();
                        break;


                    case 9:

                        service.averageSalary();
                        break;


                    case 10:

                        System.out.println("Thank you! Application closed.");
                        break;


                    default:

                        System.out.println("Invalid choice! Enter 1 to 10.");
                }

            } catch (NumberFormatException ex) {

                System.out.println("Invalid input! Please enter valid numbers.");

            }

        } while (choice != 10);

        sc.close();
    }
}