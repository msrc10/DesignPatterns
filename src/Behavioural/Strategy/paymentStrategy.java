package Behavioural.Strategy;

public class paymentStrategy {
    public Payment strategy;

    paymentStrategy(Payment strategy){
        this.strategy = strategy;
    }

    public void processPay(){
        strategy.pay();
    }
}
