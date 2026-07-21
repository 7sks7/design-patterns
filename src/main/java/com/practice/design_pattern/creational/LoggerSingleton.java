package com.practice.design_pattern.creational;

import java.io.Serializable;

public class LoggerSingleton implements Serializable, Cloneable {

    //The volatile keyword prevents instruction reordering
    // and ensures all threads see the fully initialized object.
    private static volatile LoggerSingleton instance;

    //add check to get rid of breaking through reflection
//    private LoggerSingleton(){
//        if(instance != null){
//            throw new RuntimeException("Use getInstance()");
//        }
//    }

    private LoggerSingleton(){
        System.out.println("Constructor called by " + Thread.currentThread().getName());
    }

    //add synchronized but performance will be degraded we can add synchronized  block
    public static  LoggerSingleton getInstance(){
        if (instance == null) {
            synchronized (LoggerSingleton.class) {
                if (instance == null) {
                    instance = new LoggerSingleton();
                }
            }
        }
        return instance;
    }

    //add method to fix breaking through Serialization
    protected Object readResolve(){
        return instance;
    }

    //breaks singleton
//    @Override
//    public Object clone() throws CloneNotSupportedException {
//        return super.clone();
//    }

    //fix for cloning
    @Override
    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Singleton cannot be cloned");
    }

    //Eager initialization
    //Thread-safe because class initialization in Java is thread-safe
    private static final LoggerSingleton INSTANCE =
            new LoggerSingleton();

    public static LoggerSingleton getInstanceEager() {
        return INSTANCE;
    }

    //Bill Pugh Singleton
    //Advantages:
    //Lazy initialization
    //Thread-safe
    //No synchronization overhead
    private static class Holder{
        private static final LoggerSingleton INSTANCE =
                new LoggerSingleton();
    }

    public static LoggerSingleton getInstanceBillPugh(){
        return Holder.INSTANCE;
    }

    public static void main(String[] args) {
        LoggerSingleton loggerSingleton1 = LoggerSingleton.getInstance();
        LoggerSingleton loggerSingleton2 = LoggerSingleton.getInstance();
        System.out.println(loggerSingleton2 == loggerSingleton1);
    }
}
