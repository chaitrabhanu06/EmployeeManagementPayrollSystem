package com.corejava.employeepayroll.model;

public class PermanentEmployee extends Employee {
    private double basicSalary, hra, da, allowances, deductions;

    public PermanentEmployee(int id, String name, int age, String email, String contact,
            Department department, String designation, java.time.LocalDate joiningDate,
            double basicSalary, double hra, double da, double allowances, double deductions) {
        super(id, name, age, email, contact, department, designation, joiningDate);
        setAmounts(basicSalary, hra, da, allowances, deductions);
    }
    private void setAmounts(double basic, double hra, double da, double allowances, double deductions) {
        if (basic < 0 || hra < 0 || da < 0 || allowances < 0 || deductions < 0)
            throw new IllegalArgumentException("Salary components cannot be negative.");
        this.basicSalary=basic; this.hra=hra; this.da=da; this.allowances=allowances; this.deductions=deductions;
    }
    @Override public double calculateSalary() { return basicSalary + hra + da + allowances - deductions; }
}
