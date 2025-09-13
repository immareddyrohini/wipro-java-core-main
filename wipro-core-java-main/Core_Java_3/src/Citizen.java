public class Citizen {
    String name;
    String gender;
    Pan pan;
    Bank[] banks;

    public Citizen(String name, String gender, Pan pan){
        this.name = name;
        this.gender = gender;
        this.pan = pan;

    }
    public Citizen(String name, String gender, Pan pan, Bank[] banks) {
        this.name = name;
        this.gender = gender;
        this.pan = pan;
        this.banks = banks;
    }
 public void citizenDetails(){
        System.out.println("Name: " + this.name);
        System.out.println("Gender: " + this.gender);
        System.out.println("PAN: " + this.pan.panNumber);
        for (Bank bank :this.banks) {
            System.out.println("Bank Name: " + bank.accountName + ", Account Number: " + bank.accountNumber);
        }
    }

    public static void main(String[] args) {
        Bank[] banks = new Bank[2];
        banks[0] = new Bank("123456","union bank");
        banks[1] = new Bank("567894","hdfc bank");

      Citizen citizen = new Citizen("sai teja","male",new Pan("sai teja", "pan12345"),banks);

        citizen.citizenDetails();

        
    }
}
