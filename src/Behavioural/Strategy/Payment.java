package Behavioural.Strategy;


public interface Payment{
    void pay();
}

class  creditcardPayment implements Payment{
    @Override
    public void pay() {
        System.out.println("credit card");
    }
}

class upiPayment implements Payment{
    @Override
    public void pay() {
    }
}

class cashPayment implements Payment{
    @Override
    public void pay() {
    }
}