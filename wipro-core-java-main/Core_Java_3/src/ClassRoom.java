public class ClassRoom {
    

    public static void main(String[] args) {
        int[] m1 = {10,20,30,40,50};
    
        Student student = new Student("sai teja", m1  );

        Student student2 = new Student("sai teja", m1, new String[]{"1234567890", "0987654321"});

       System.out.println(student.getTotal());

       student2.studentDetails();
       
    }
}
