package com.practice.design_pattern.solid.SRP;

//A class should have only one reason to change.
public class Employee{
    private String name;
    private int age;
    private int salary;

    // Responsibility 1: Employee data
    public double calculateSalary() { return salary; }

    // Responsibility 2: Database logic ⚠️
    public void saveToDatabase() {
        // JDBC code to save employee
    }

    // Responsibility 3: Reporting logic ⚠️
    public void generateReport() {
        // formatting & printing report
    }

    // Responsibility 4: Email logic ⚠️
    public void sendEmail() {
        // SMTP email sending
    }
}


//Fix

class EmployeeRepository {       // ONLY database
    public void save(Employee emp) { /* JDBC */ }
}

class EmployeeReportService {    // ONLY reporting
    public void generateReport(Employee emp) { /* report */ }
}

class EmailService {             // ONLY email
    public void sendEmail(Employee emp) { /* SMTP */ }
}