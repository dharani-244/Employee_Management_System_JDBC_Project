
import java.sql.*;

public class EmployeeDAO {

    // 1. ADD EMPLOYEE
    public boolean addEmployee(Employee e) {

        String sql = "INSERT INTO employees " +
            "(name,email,department,salary) VALUES (?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
            return false;
        }
    }


    // 2. VIEW ALL EMPLOYEES
    public void viewAllEmployees() {

        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                displayEmployee(rs);
            }

            if (!found) {
                System.out.println("No employees found.");
            }

        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }


    // 3. SEARCH EMPLOYEE
    public void searchEmployee(int id) {

        String sql = "SELECT * FROM employees WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    displayEmployee(rs);
                } else {
                    System.out.println("Employee not found.");
                }
            }

        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }


    // 4. UPDATE EMPLOYEE DETAILS
    public boolean updateEmployee(Employee e) {

        String sql = "UPDATE employees SET name=?, " +
            "email=?, department=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getDepartment());
            ps.setInt(4, e.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
            return false;
        }
    }


    // 5. UPDATE EMPLOYEE SALARY
    public boolean updateSalary(int id, double salary) {

        String sql = "UPDATE employees SET salary=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
            return false;
        }
    }


    // 6. DELETE EMPLOYEE
    public boolean deleteEmployee(int id) {

        String sql = "DELETE FROM employees WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
            return false;
        }
    }


    // 7. DISPLAY EMPLOYEES BY DEPARTMENT
    public void displayByDepartment(String department) {

        String sql = "SELECT * FROM employees WHERE department=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {
                    found = true;
                    displayEmployee(rs);
                }

                if (!found) {
                    System.out.println("No employees in this department.");
                }
            }

        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }


    // 8. HIGHEST PAID EMPLOYEE
    public void highestPaidEmployee() {

        String sql = "SELECT * FROM employees " +
                     "ORDER BY salary DESC LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("Highest Paid Employee:");
                displayEmployee(rs);
            } else {
                System.out.println("No employee records found.");
            }

        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }


    // 9. AVERAGE SALARY
    public void averageSalary() {

        String sql = "SELECT AVG(salary) AS avgSalary FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                if (rs.getObject("avgSalary") == null) {
                    System.out.println("No salary records found.");
                } else {
                    System.out.println("Average Salary: " +
                        rs.getDouble("avgSalary"));
                }
            }

        } catch (SQLException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }


    // COMMON DISPLAY METHOD
    private void displayEmployee(ResultSet rs)
            throws SQLException {

        System.out.println("--------------------------------");
        System.out.println("ID         : " + rs.getInt("id"));
        System.out.println("Name       : " + rs.getString("name"));
        System.out.println("Email      : " + rs.getString("email"));
        System.out.println("Department : " + rs.getString("department"));
        System.out.println("Salary     : " + rs.getDouble("salary"));
        System.out.println("--------------------------------");
    }
}