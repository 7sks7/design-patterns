package com.practice.design_pattern.solid.ISP;

//Clients should not depend on methods they do not use.

interface Machine {
    void print();
    void scan();
    void fax();
}

public class SimplePrinter implements Machine{
    @Override
    public void print() {

    }

    @Override
    public void scan() {

    }

    @Override
    public void fax() {

    }
}


//FIX
interface Scanner {
    void scan();

}

interface Printer {
    void print();

}

class SimplePrinterNew implements Printer {
    public void print(){

    }
}

class OfficePrinter implements Printer, Scanner {

    public void print(){
    }

    public void scan(){
    }
}