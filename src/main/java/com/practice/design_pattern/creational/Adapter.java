package com.practice.design_pattern.creational;

public class Adapter {
    public static void main(String[] args) {
        //Payment payment = new Razorpay(); // Compilation error
        //We can't modify Razorpay code as it's a third party app
    }
}

//Target interface
interface Payments {
    void pay(double amount);
}

class CheckoutService {
    public void makePayment(Payments payment, double amount) {
        payment.pay(amount);
    }
}

//Existing Third-party class
class Razorpay {
    public void makePayment(int amountInRupees) {
        System.out.println("Razorpay payment: " + amountInRupees);
    }
}

//Adapter patterns
class RazorpayAdapter implements Payments {
    private Razorpay razorpay;
    public RazorpayAdapter(Razorpay razorpay) {
        this.razorpay = razorpay;
    }

    @Override
    public void pay(double amount) {
        int rupees = (int) amount;
        razorpay.makePayment(rupees);
    }
}