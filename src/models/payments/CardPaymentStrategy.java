package models.payments;

public class CardPaymentStrategy implements PaymentStrategy {

    @Override
    public void pay(float amount) {
        // TODO Auto-generated method stub
        System.out.println("Payment done using card"  + amount);
    }
    
}
