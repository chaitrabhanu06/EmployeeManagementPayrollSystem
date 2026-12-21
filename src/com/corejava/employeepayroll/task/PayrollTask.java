package com.corejava.employeepayroll.task;

import com.corejava.employeepayroll.model.*;
import java.util.concurrent.Callable;

public class PayrollTask implements Callable<PayrollResult> {
    private final Payroll payroll;
    public PayrollTask(Payroll payroll){this.payroll=payroll;}
    @Override public PayrollResult call() {
        Employee e=payroll.getEmployee();
        payroll.setStatus(Payroll.Status.PROCESSING);
        if(!e.isActive()){payroll.setStatus(Payroll.Status.FAILED);
            return new PayrollResult(payroll.getPayrollId(),e,0,Payroll.Status.FAILED,"Inactive employee; payroll skipped.");}
        double salary=e.calculateSalary();
        if(!Double.isFinite(salary)||salary<0){payroll.setStatus(Payroll.Status.FAILED);
            return new PayrollResult(payroll.getPayrollId(),e,0,Payroll.Status.FAILED,"Invalid calculated salary.");}
        payroll.setStatus(Payroll.Status.COMPLETED);
        return new PayrollResult(payroll.getPayrollId(),e,salary,Payroll.Status.COMPLETED,"Processed successfully.");
    }
}
