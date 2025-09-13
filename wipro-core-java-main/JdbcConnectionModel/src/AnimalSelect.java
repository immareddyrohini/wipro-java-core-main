import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
public class AnimalSelect {
    public static void main(String[] args) {
         String url = "jdbc:mysql://localhost:3306/learn_fk";
        String user = "root";
        String password = "Tsaiteja@8919";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(url,user,password);

            String selectSql = "select name from animal where food_habit =  ?";
            String selectSql2 = "select name from animal where age >= ?";
            String selectSql3 = "select name, age, weight from animal order by ?";

            PreparedStatement ps = connection.prepareStatement(selectSql);
            PreparedStatement ps2 = connection.prepareStatement(selectSql2);
            PreparedStatement ps3 = connection.prepareStatement(selectSql3);

            ps.setString(1, "Carnivore");
            ps2.setInt(1, 5);
            ps3.setString(1, "weight");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String name = rs.getString("name");
                System.out.println("Carnivore animals: " + name);
            }

            ResultSet rs2 = ps2.executeQuery();
            while (rs2.next()) {
                String name = rs2.getString("name");
                System.out.println("Animal age greater than five: " + name);
            }

            ResultSet rs3 = ps3.executeQuery();
            while (rs3.next()) {
                String name = rs3.getString("name");
                int age = rs3.getInt("age");
                double weight = rs3.getDouble("weight");
                System.out.println("Animal's in order by weight: " + name + ", Age: " + age + ", Weight: " + weight);
            }

        } catch (SQLException e) {
            System.out.println("Error establishing connection: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
        }
    }

}
