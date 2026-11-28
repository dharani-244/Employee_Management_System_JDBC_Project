
public class EmployeeService {

    private EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(Employee e) {
        if (dao.addEmployee(e)) {
            System.out.println("Employee added successfully!");
        } else {
            System.out.println("Failed to add employee.");
        }
    }

    public void viewAllEmployees() {
        dao.viewAllEmployees();
    }

    public void searchEmployee(int id) {
        dao.searchEmployee(id);
    }

    public void updateEmployee(Employee e) {
        if (dao.updateEmployee(e)) {
            System.out.println("Employee details updated!");
        } else {
            System.out.println("Employee not found or update failed.");
        }
    }

    public void updateSalary(int id, double salary) {

        if (salary < 0) {
            System.out.println("Salary cannot be negative.");
            return;
        }

        if (dao.updateSalary(id, salary)) {
            System.out.println("Salary updated successfully!");
        } else {
            System.out.println("Employee not found or update failed.");
        }
    }

    public void deleteEmployee(int id) {
        if (dao.deleteEmployee(id)) {
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void displayByDepartment(String department) {
        dao.displayByDepartment(department);
    }

    public void highestPaidEmployee() {
        dao.highestPaidEmployee();
    }

    public void averageSalary() {
        dao.averageSalary();
    }
}