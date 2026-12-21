package com.corejava.employeepayroll.model;

public class Intern extends Employee {
    private double stipend, allowance;
    public Intern(int id, String name, int age, String email, String contact,
            Department department, String designation, java.time.LocalDate joiningDate,
            double stipend, double allowance) {
        super(id, name, age, email, contact, department, designation, joiningDate);
        if (stipend < 0 || allowance < 0) throw new IllegalArgumentException("Stipend and allowance cannot be negative.");
        this.stipend=stipend; this.allowance=allowance;
    }
    @Override public double calculateSalary() { return stipend + allowance; }
}
