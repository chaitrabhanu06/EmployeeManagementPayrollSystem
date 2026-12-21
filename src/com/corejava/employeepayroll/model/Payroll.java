package com.corejava.employeepayroll.model;

import java.time.LocalDateTime;

public class Payroll {
    public enum Status { PENDING, PROCESSING, COMPLETED, FAILED }
    private final int payrollId;
    private final Employee employee;
    private volatile Status status = Status.PENDING;
    private final LocalDateTime createdAt = LocalDateTime.now();
    public Payroll(int payrollId, Employee employee){this.payrollId=payrollId;this.employee=employee;}
    public int getPayrollId(){return payrollId;} public Employee getEmployee(){return employee;}
    public Status getStatus(){return status;} public void setStatus(Status status){this.status=status;}
    public LocalDateTime getCreatedAt(){return createdAt;}
}
