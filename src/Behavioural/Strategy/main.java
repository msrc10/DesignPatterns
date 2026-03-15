package Behavioural.Strategy;

public class main {
    public static void main(String Args[]){

        Payment creditCard = new creditcardPayment();

        paymentStrategy p1 = new paymentStrategy(creditCard);

        p1.processPay();
    }
}
