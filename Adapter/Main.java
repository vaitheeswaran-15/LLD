package Adapter;

// import java.util.*;

interface PaymentGateway {
    void pay(String orderId, double amount);
}

class PayUGateway implements PaymentGateway{
    @Override 
    public void pay(String orderId, double amount){
        System.out.println("Paid $" + amount + "For" + orderId);
    }
} 

class RazorpayAPI{
    public void makePayment(String invoiceId, double amountInRupees){
        System.out.println("Paid $" + amountInRupees + "For" + invoiceId);
    }
}

class RazorpayAdapter implements PaymentGateway {
    private RazorpayAPI razorpayAPI;

    public RazorpayAdapter(){
        this.razorpayAPI = new RazorpayAPI();
    }

    @Override
    public void pay(String orderId, double amount){
        razorpayAPI.makePayment(orderId, amount);
    }
}

class CheckoutService {
    private PaymentGateway paymentGateway;
    
    public CheckoutService(PaymentGateway paymentGateway){
        this.paymentGateway = paymentGateway;
    }

    public void checkout(String orderId, double amount){
        paymentGateway.pay(orderId,amount);
    }
}


public class Main {
    public static void main(String[] args) {
        CheckoutService checkoutService = new CheckoutService(new PayUGateway());
        checkoutService.checkout("123", 600);
    }
}

