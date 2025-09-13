import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class File2 {

    public static void main(String[] args) {

        LocalDateTime localDate = LocalDateTime.now();
        System.out.println("Current date and time: " + localDate.toString());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        
        String formattedDate = localDate.format(formatter);
        System.out.println("Formatted date and time: " + formattedDate);
    }

}
