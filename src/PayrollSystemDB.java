import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PayrollSystemDB {

    public void addEmployeeToDB(Employee e) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO Employee (id, name, type, monthlySalary, hoursWorked, hourlyRate) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, e.getId());
            ps.setString(2, e.getName());
            ps.setString(3, (e instanceof FullTimeEmployee) ? "FullTime" : "PartTime");

            if (e instanceof FullTimeEmployee) {
                ps.setDouble(4, ((FullTimeEmployee) e).calculateSalary());
                ps.setNull(5, java.sql.Types.INTEGER);
                ps.setNull(6, java.sql.Types.DOUBLE);
            } else {
                ps.setNull(4, java.sql.Types.DOUBLE);
                ps.setInt(5, ((PartTimeEmployee) e).getHoursWorked());
                ps.setDouble(6, ((PartTimeEmployee) e).getHourlyRate());
            }

            ps.executeUpdate();
            System.out.println("Employee added to DB!");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void displayEmployeesFromDB() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM Employee");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getString("type") + " " +
                                rs.getDouble("monthlySalary") + " " +
                                rs.getInt("hoursWorked") + " " +
                                rs.getDouble("hourlyRate")
                );
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
