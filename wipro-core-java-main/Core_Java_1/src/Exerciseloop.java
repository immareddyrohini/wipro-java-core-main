import java.util.Scanner;

public class Exerciseloop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks of subjects: ");
        int sub1 = sc.nextInt();
        int sub2 = sc.nextInt();
        int sub3 = sc.nextInt();
       int total = sub1+sub2+sub3;
        float avg = total/3.0f;
        
        if( sub1 <50 || sub2< 50 || sub3<50){
            System.out.println("failed");
        }

         if(avg < 70){
            System.out.println("1st class");
        }else{
        System.out.println("distinction");

        }
        System.out.println(avg);
    }
    
}
