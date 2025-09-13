class Calculator{

    int a;
    int b;
    int c;

   


    public int add(int a,int b){
        System.out.println("this is parent class");
        return a+b;
        
    }

    public int add(int a, int b, int c){
        System.out.println("this is parent class");
        return a+b+c;
    }

}