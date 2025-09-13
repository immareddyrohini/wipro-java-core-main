public class Student {
    
    public String name;
    public int[] marks;
    public String[] mobileNumber = new String[2];

    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }




    public Student(String name, int[] marks, String[] mobileNumber) {
        this.name = name;
        this.marks = marks;
        this.mobileNumber = mobileNumber;
    }

    public int getTotal(){
        int total =0;
        for(int i : marks){
            total+=i;
        }
        return total;
    }


    public void studentDetails(){
      
        System.out.println("Name: "+ name);
        System.out.println("marks: ");
        for(int i : marks){
            System.out.print(i + " ");
        }


    }
}
