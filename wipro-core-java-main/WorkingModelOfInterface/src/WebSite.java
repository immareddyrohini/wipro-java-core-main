public class WebSite {

    

    public static void main(String[] args) {
       Payment payment = new Payment();
         Payment paymentMethod = payment.makPayment("CreditCard");

         paymentMethod.pay();

    }

}
