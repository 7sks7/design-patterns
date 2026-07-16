package com.practice.design_pattern.solid.LSP;

//A child class should be replaceable with its parent class without breaking the application.
class Bird {
    void fly(){
        System.out.println("Flying");
    }

    public static void main(String[] args) {
        //Wrong
        Bird bird = new Penguin();
        bird.fly();
    }
}

//Fails
class Penguin extends Bird {
    void fly(){
        throw new RuntimeException(
                "Penguins cannot fly"
        );
    }
}

//FIX

class BirdNew{

}

interface Flyable {
    void fly();
}

class Eagle extends Bird implements Flyable {
    public void fly(){
        System.out.println("Flying");
    }
}

class PenguinNew extends Bird {

}

