import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Example2 {

    public static void main(String[] args) {
         String url = "jdbc:mysql://localhost:3306/learn_fk";
        String user = "root";
        String password = "Tsaiteja@8919";

        try{

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(url,user,password);
             System.out.println("Connection established successfully.");
            String insertSql = "update course set duration = ? where id = ?";

            PreparedStatement ps = connection.prepareStatement(insertSql);

            ps.setInt(1, 45);
            ps.setInt(2, 4);

            ps.execute();
            ps.close();
            connection.close();


        }catch (SQLException e) {
            System.out.println("Error establishing connection: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
        }
    }

}
