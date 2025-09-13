/*Create a class called "Payment"
 Create classes called "CreditCard", "UPI", "Netbanking" = these classes must inherit the "Payment" class
 All must have a function called "pay" and print how the payment is done
 eg: Payment done on UPI/CC/Netbanking
 Create a class called "Website" where we might be able to create all the payment method using only the "payment" class */
public class Payment {
    public void pay() {
        System.out.println("Payment done.");
    }

    public Payment makPayment(String method){
        if(method.equals("CreditCard")) {
            return new CreditCard();
        } else if (method.equals("NetBanking")) {
            return new NetBanking();
        } else if (method.equals("UPI")) {
            return new UPI();
        } else {
            return null;
        }
    }
}
