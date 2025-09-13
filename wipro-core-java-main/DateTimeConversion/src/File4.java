import java.time.LocalDate;

public class File4 {

    public static void main(String[] args) {
        LocalDate date1 = LocalDate.of(2023,10,5);
        LocalDate date2 = LocalDate.of(2023,10,5);


        if(date1.isAfter(date2)){
            System.out.println("Date1 is after Date2");
        } else if(date1.isBefore(date2)) {
            System.out.println("Date1 is before Date2");
        } else {
            System.out.println("Date1 is equal to Date2");
        }
    }

}
