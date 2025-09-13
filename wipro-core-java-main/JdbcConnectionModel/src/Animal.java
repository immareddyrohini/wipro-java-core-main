import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class Animal {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/learn_fk";
        String user = "root";
        String password = "Tsaiteja@8919";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connection established successfully.");

            String insertSql = "insert into animal (name, food_habit, age , color,height, weight) values (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(insertSql);
            ps.setString(1, "zebra");
            ps.setString(2, "Herbivore");
            ps.setInt(3, 10);
            ps.setString(4, "striped");
            ps.setInt(5, 3);
            ps.setInt(6, 80);

            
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
