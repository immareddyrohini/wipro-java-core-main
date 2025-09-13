public class StringTwo {
    public static void main(String[] args) {
        String sentence = "Today is a very nice day for learning java";
        int count =0;
        for(int i=0; i<sentence.length(); i++){
            if(sentence.charAt(i) == 'a'){
                count++;
            }
        }
        System.out.println(count);
    }
    
}
