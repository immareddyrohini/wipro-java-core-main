import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Example8 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/learn_fk";
        String user = "root";
        String password = "Tsaiteja@8919";

        Connection connection = null;

        try{

            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, password);
            connection.setAutoCommit(false);

            System.out.println("Connection established successfully.");

            String insertSql = "insert into course values (?,?,?)";

            PreparedStatement ps = connection.prepareStatement(insertSql);

            ps.setInt(1,5);
            ps.setString(2,"Java");
            ps.setInt(3,60);

            ps.execute();

            System.out.println("course five inserted successfully.");

            ps.setInt(1,6);
            ps.setString(2,"Python");
            ps.setInt(3,70);

            ps.execute();

            System.out.println("course six inserted successfully.");

            ps.setInt(1,7);
            ps.setString(2,"JavaScript");
            ps.setInt(3,80);
            ps.execute();

            System.out.println("course seven inserted successfully.");

            connection.commit();

            ps.close();
            connection.close();

        } catch (Exception e){
            try{
                if(connection != null ){
                    System.out.println("Rolling back changes due to an error.");
                    connection.rollback();
                }
                e.printStackTrace();
            }
             catch (SQLException ex) {
                System.out.println("Error during rollback: " + ex.getMessage());
            }
           
        }finally{
            if(connection != null) {
                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException e) {
                    System.out.println("Error closing connection: " + e.getMessage());
                }
            }
        }

    }

}
