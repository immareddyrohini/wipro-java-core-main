import java.util.Scanner;
public class ArraysExample3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int  size = sc.nextInt();
        int[] arr = new int[size];
        for(int i=0; i<size; i++){
            arr[i] = sc.nextInt();
        }

        int i = 0;
        while( i < arr.length ){
            if(arr[i] % 2 == 0){
                System.out.println(arr[i]);
            }
            i++;
        }
    }
    
}
