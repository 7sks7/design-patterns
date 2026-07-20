package com.practice.design_pattern.creational;

//BAD DESIGN
//Client code knows all concrete classes
//Violates Open/Closed Principle (OCP)
//Object creation logic is scattered

//Imagine your application has:

//OrderService
//CheckoutService
//RefundService
//SubscriptionService

//Now payment creation logic is duplicated everywhere
public class Factory {
    public static Payment process(String paymentType, Payment payment){
        if(paymentType.equals("UPI"))
            payment = new UpiPayment();
        else if(paymentType.equals("CARD"))
            payment = new CardPayment();
        else
            payment = new PaypalPayment();

        return payment;
    }
}

interface Payment{
    void pay(double amount);
}

class UpiPayment implements Payment{

    @Override
    public void pay(double amount) {
        System.out.println("Paid using UPI : " + amount);
    }
}

class CardPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using Card : " + amount);
    }
}

class PaypalPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using PayPal : " + amount);
    }
}


//FACTORY DESIGN
class PaymentFactory{
    public static Payment getPayment(String paymentType){
        switch (paymentType.toUpperCase()){
            case "UPI":
                return new UpiPayment();

            case "CARD":
                return new CardPayment();

            case "PAYPAL":
                return new PaypalPayment();

            default:
                throw new IllegalArgumentException("Invalid Payment");
        }
    }

    public static void main(String[] args) {
        Payment payment = PaymentFactory.getPayment("UPI");
        payment.pay(5000);
    }
}