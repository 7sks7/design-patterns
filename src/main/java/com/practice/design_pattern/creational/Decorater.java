package com.practice.design_pattern.creational;

public class Decorater {
    public static void main(String[] args) {
        Coffe coffee = new SimpleCoffee();

        coffee = new MilkDecorator(coffee);

        coffee = new SugarDecorator(coffee);

        coffee = new WhippedCreamDecorator(coffee);


        System.out.println(coffee.getDescription());

        System.out.println("Cost: " + coffee.cost());
    }
}

//Component Interface
interface Coffe {
    String getDescription();
    double cost();
}

//Concrete Component
class SimpleCoffee implements Coffe {
    public String getDescription() {
        return "Simple Coffee";
    }
    public double cost() {
        return 50;
    }
}

//Abstract Decorator
//This holds a Coffee object.
abstract class CoffeeDecorator implements Coffe {

    protected Coffe coffee;

    public CoffeeDecorator(Coffe coffee) {
        this.coffee = coffee;
    }

    public String getDescription() {
        return coffee.getDescription();
    }

    public double cost() {
        return coffee.cost();
    }
}

class MilkDecorator extends CoffeeDecorator {

    public MilkDecorator(Coffe coffee) {
        super(coffee);
    }

    public String getDescription() {
        return coffee.getDescription() + ", Milk";
    }

    public double cost() {
        return coffee.cost() + 20;
    }
}

class SugarDecorator extends CoffeeDecorator {

    public SugarDecorator(Coffe coffee) {
        super(coffee);
    }

    public String getDescription() {
        return coffee.getDescription() + ", Sugar";
    }

    public double cost() {
        return coffee.cost() + 10;
    }
}

class WhippedCreamDecorator extends CoffeeDecorator {

    public WhippedCreamDecorator(Coffe coffee) {
        super(coffee);
    }

    public String getDescription() {
        return coffee.getDescription() + ", Whipped Cream";
    }

    public double cost() {
        return coffee.cost() + 30;
    }
}


//Bad Design
class Coffee {

    private String type;

    public Coffee(String type) {
        this.type = type;
    }

    public double cost() {

        if(type.equals("MILK_COFFEE"))
            return 100;

        else if(type.equals("SUGAR_COFFEE"))
            return 80;

        else if(type.equals("MILK_SUGAR_COFFEE"))
            return 120;

        return 50;
    }
}
