import java.util.Scanner;
public class ArrayExample1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i=0; i<size; i++){
            arr[i] = sc.nextInt();
        }
        int total = 0;
        for(int i : arr){
            total = total +i;
        }
        int average = total/size;
        System.out.println("Total: " + total );
        System.out.println("Average: " + average);
  
    }
    
}
