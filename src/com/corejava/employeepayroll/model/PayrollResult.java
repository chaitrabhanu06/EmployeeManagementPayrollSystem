package com.corejava.employeepayroll.model;

import java.time.LocalDateTime;

public class PayrollResult {
    private final int payrollId, employeeId;
    private final String employeeName, payBasis;
    private final double grossSalary, deductions, netSalary;
    private final Payroll.Status status;
    private final String message;
    private final LocalDateTime processedAt = LocalDateTime.now();

    public PayrollResult(int payrollId, Employee employee, double gross, Payroll.Status status, String message) {
        this.payrollId=payrollId; this.employeeId=employee.getId(); this.employeeName=employee.getName();
        this.payBasis=employee.getClass().getSimpleName(); this.grossSalary=gross; this.deductions=0;
        this.netSalary=gross; this.status=status; this.message=message;
    }
    public int getPayrollId(){return payrollId;} public int getEmployeeId(){return employeeId;}
    public String getEmployeeName(){return employeeName;} public double getGrossSalary(){return grossSalary;}
    public double getNetSalary(){return netSalary;} public Payroll.Status getStatus(){return status;}
    public LocalDateTime getProcessedAt(){return processedAt;}
    @Override public String toString(){return "Payroll#"+payrollId+" | Employee="+employeeName+" ("+employeeId+") | Type="+payBasis+
            " | Gross="+grossSalary+" | Net="+netSalary+" | Status="+status+" | "+message+" | "+processedAt;}
}
