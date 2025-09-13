import java.time.LocalDate;
import java.time.Period;
public class File5 {


    public static void main(String[] args) {
        
        LocalDate today = LocalDate.now();

        LocalDate birthDate = LocalDate.of(2002, 11, 23);

        Period age = Period.between(birthDate, today);

        System.out.println(" years:" + age.getYears() + "  months:" + age.getMonths() + "  days:" + age.getDays());


    }

}
