import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import java.sql.SQLException;
public class Example5 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/learn_fk";
        String user = "root";
        String password = "Tsaiteja@8919";

        try{

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connection established successfully.");

            String updateSql = " update planet set name=?, color=? where id=?";
            PreparedStatement ps = connection.prepareStatement(updateSql);
            ps.setString(1, "mars");
            ps.setString(2, "Red");
            ps.setInt(3, 1);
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
