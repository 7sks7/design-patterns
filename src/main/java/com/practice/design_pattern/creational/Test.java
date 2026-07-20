package com.practice.design_pattern.creational;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;


//Breaking the Singleton
public class Test {
    public static void main(String[] args) throws Exception {
//        LoggerSingleton obj1 = LoggerSingleton.getInstance();

        //1. Reflection
//        Constructor<LoggerSingleton> constructor =
//                LoggerSingleton.class.getDeclaredConstructor();
//
//
//        constructor.setAccessible(true);
//
//        LoggerSingleton obj2 = constructor.newInstance();
//        System.out.println(obj1 == obj2);

        //Serialization
//        ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("file.ser"));
//        outputStream.writeObject(LoggerSingleton.getInstance());
//        outputStream.close();
//
//        ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("file.ser"));
//        LoggerSingleton obj = (LoggerSingleton) inputStream.readObject();
//
//        System.out.println(obj == LoggerSingleton.getInstance());

        //Cloning
//        LoggerSingleton obj2 = (LoggerSingleton) obj1.clone();
//        System.out.println(obj2 == obj1);

        //Multi threading
        Runnable task = () -> {
            LoggerSingleton singleton = LoggerSingleton.getInstance();
            System.out.println(
                    Thread.currentThread().getName() +
                            " -> " + System.identityHashCode(singleton)
            );
        };

        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");

        t1.start();
        t2.start();

//        LoggerSingleton obj1 = LoggerSingleton.getInstanceEager();
//        LoggerSingleton obj2 = LoggerSingleton.getInstanceEager();
//        System.out.println(obj2 == obj1);

        LoggerSingleton object1 = LoggerSingleton.getInstanceBillPugh();
        LoggerSingleton object2 = LoggerSingleton.getInstanceBillPugh();
        System.out.println(object1 == object2);

        EnumSingleton o1 = EnumSingleton.INSTANCE;
        EnumSingleton o2 = EnumSingleton.INSTANCE;
        System.out.println(o1 == o2);
    }
}
