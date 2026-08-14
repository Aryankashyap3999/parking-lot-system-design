package models.payments;

public class CashPaymentStrategy implements PaymentStrategy {

    @Override
    public void pay(float amount) {
        // TODO Auto-generated method stub
        System.out.println("Payment using cash"  + amount);
    }
    
}
