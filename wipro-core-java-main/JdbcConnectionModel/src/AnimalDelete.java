import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class AnimalDelete {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/learn_fk";
        String user = "root";
        String password = "Tsaiteja@8919";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connection established successfully.");

            String deleteSql = "delete from animal where age >= ?";
            PreparedStatement ps = connection.prepareStatement(deleteSql);
            ps.setInt(1, 10);

            ps.executeUpdate();

            ps.close();
            connection.close();
        } catch (SQLException e) {
            System.out.println("Error establishing connection: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
        }
    }

}
