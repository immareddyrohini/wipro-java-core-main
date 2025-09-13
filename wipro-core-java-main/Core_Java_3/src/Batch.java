public class Batch {

    String name;
    Subject[] subject;
    Trainer trainer;

    public Batch(String name, Subject[] subject, Trainer trainer) {
        this.name = name;
        this.subject = subject;
        this.trainer = trainer;
    }


    public void printDetails(){
      System.out.println("Batch Name: " +this.name);
        System.out.println("Trainer: " + this.trainer.trainerName);
        for(Subject sub : this.subject){
            System.out.println("subject:" + sub.subjectName);
        }
    }

    public static void main(String[] args) {
        Subject[] subjects = new Subject[3];
        subjects[0] = new Subject("java");
        subjects[1] = new Subject("mern stack");
        subjects[2] = new Subject("python");
        Trainer trainer = new Trainer("Ashok raj");
        Batch batch = new Batch("Batch 1", subjects, trainer);
        batch.printDetails();
    }
    
}
