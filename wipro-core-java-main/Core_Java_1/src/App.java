import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the speed to check whether it is fast or slow");
        int speed = sc.nextInt();
        if(speed < 30){
            System.out.println("slow");
        }
        else if( speed <=50){
            System.out.println("good");
        }
        else if(speed <=70){
            System.out.println("speed");
        }
        else{
            System.out.println("fast");
        }
        
    }
}
