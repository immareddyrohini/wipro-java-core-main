import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class Example4 {

    public static void main(String[] args) {
         String url = "jdbc:mysql://localhost:3306/learn_fk";
        String user = "root";
        String password = "Tsaiteja@8919";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connection established successfully.");

            String insertSql = " insert into planet(id,name, color) values(?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(insertSql);
            ps.setInt(1, 2);
            ps.setString(2, "Earth");
            ps.setString(3, "Blue");
            ps.execute();
            ps.close();
            connection.close();
        } catch (SQLException e) {
            System.out.println("Error establishing connection: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
        }
    }

}
