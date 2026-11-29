import java.sql.*;

public class EmployeeDAO {

    public void insertEmployee(Employee e) {

        String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDesignation());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getDepartment());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee inserted successfully");
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void searchEmployee(int employeeId) {

        String query = "SELECT * FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Employee ID: " + rs.getInt("employee_id"));
                System.out.println("Employee Name: " + rs.getString("employee_name"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Department: " + rs.getString("department"));

            } else {
                System.out.println("Employee not found");
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void updateSalary(int employeeId, double newSalary) {

        String query = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, newSalary);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary updated successfully");
            } else {
                System.out.println("Employee not found");
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void updateSalary(int employeeId, double percentage, boolean increment) {

        String query = "UPDATE employees SET salary = salary + (salary * ? / 100) WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, percentage);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary incremented successfully");
            } else {
                System.out.println("Employee not found");
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }
}