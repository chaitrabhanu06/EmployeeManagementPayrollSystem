package com.corejava.employeepayroll.model;

public class ContractEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;
    public ContractEmployee(int id, String name, int age, String email, String contact,
            Department department, String designation, java.time.LocalDate joiningDate,
            double hourlyRate, int hoursWorked) {
        super(id, name, age, email, contact, department, designation, joiningDate);
        if (hourlyRate < 0 || hoursWorked < 0) throw new IllegalArgumentException("Rate and hours cannot be negative.");
        this.hourlyRate=hourlyRate; this.hoursWorked=hoursWorked;
    }
    @Override public double calculateSalary() { return hourlyRate * hoursWorked; }
}
