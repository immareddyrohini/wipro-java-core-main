import java.time.LocalDate;
public class File3 {
public static void main(String[] args) {
    LocalDate today = LocalDate.now();

    LocalDate nextDate = today.plusDays(10);
    System.out.println("Today's date: " + today);
    System.out.println("Date after 10 days: " + nextDate);

    LocalDate nextWeek = today.plusWeeks(1);
    System.out.println("Today's date: " + today);
    System.out.println("Date one week from today: " + nextWeek);


    LocalDate nextMonth = today.plusMonths(1);
    System.out.println("Date one month from today: " + nextMonth);

    LocalDate nextYear = today.plusYears(1);
    System.out.println("Date one year from today: " + nextYear);


    LocalDate lastWeek = today.minusWeeks(1);
    System.out.println("Date one week ago: " + lastWeek);

    LocalDate lastMonth = today.minusMonths(1);
    System.out.println("Date one month ago: " + lastMonth);

   LocalDate lastYear = today.minusYears(1);
   System.out.println("Date one year ago: " + lastYear);



}
}
