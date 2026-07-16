package com.practice.design_pattern.solid.OCP;

//Software entities should be open for extension but closed for modification.
public class PaymentProcessor {
    void pay(String type, double amount) {

        if(type.equals("CARD")) {
            System.out.println("Pay using card");
        }

        else if(type.equals("UPI")) {
            System.out.println("Pay using UPI");
        }

        else if(type.equals("PAYPAL")) {
            System.out.println("Pay using Paypal");
        }
    }
}


//FIX
interface Payment {
    void pay(double amount);
}

class CardPayment implements Payment {
    public void pay(double amount){
        System.out.println("Card payment");
    }
}

class UpiPayment implements Payment {
    public void pay(double amount){
        System.out.println("UPI payment");
    }
}

class BitcoinPayment implements Payment {
    public void pay(double amount){
        System.out.println("Bitcoin payment");
    }
}

class PaymentProcessorNew {
    void process(Payment payment, double amount){
        payment.pay(amount);
    }
}