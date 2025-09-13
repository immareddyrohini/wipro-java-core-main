public class Assignment {
    int q1;
    int q2;
    int q3;


    public Assignment(int q1, int q2, int q3){
        this.q1 = q1;
        this.q2 = q2;
        this.q3 = q3;
    }
    

    int totalMarks(){
        return q1 + q2 + q3;
    }
    int averageMarks(){
        return (q1 + q2 + q3) / 3;
    }

    void getGrad(){
        int avg = averageMarks();

        if(avg <= 70){
            System.out.println("Pass");
        }
        else if( avg <= 100 && avg >= 71){
            System.out.println("Distinction");
        }
        else{
            System.out.println("Fail");
        }
        


    }
}
