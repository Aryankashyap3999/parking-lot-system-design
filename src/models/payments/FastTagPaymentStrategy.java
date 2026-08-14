package models.payments;

public class FastTagPaymentStrategy implements PaymentStrategy {

    @Override
    public void pay(float amount) {
        // TODO Auto-generated method stub
        System.out.println("Payment using fasttag " + amount);
    }
    
}
