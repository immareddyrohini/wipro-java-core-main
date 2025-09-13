public class StringOne {
    public static void main(String[] args) {
        String str = "I will not Kill you today";
        if(str.contains("Kill") || str.contains("Murder")){
            System.out.println("This sentence is blocked");
        }
        else{
            System.out.println("This sentence is allowed");
        }
    }
    
}
