import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
public class File1 {
    public static void main(String[] args) {
        Date date = new Date();

        System.out.println("Current date and time: " + date.toString());

        LocalDate localDate = LocalDate.now();

        System.out.println("Current date: " + localDate.toString());

        LocalTime localTime = LocalTime.now();
        System.out.println("Current time: " + localTime.toString());
    }

}
