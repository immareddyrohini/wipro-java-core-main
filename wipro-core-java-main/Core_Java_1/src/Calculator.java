public class Calculator {
    int num1;
    int num2;

    public Calculator(int num1, int num2){
        this.num1 = num1;
        this.num2 = num2;
    }

    public int add(){
        return num1+num2;
    }

    public int substract(){
        return num1-num2;
    }

   public void largestAmongTwo(){
       if(num1 > num2){
           System.out.println(num1);
       }else{
           System.out.println(num2);
       }
   }
    
    
}
