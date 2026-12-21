package com.corejava.employeepayroll.main;

import com.corejava.employeepayroll.model.*;
import com.corejava.employeepayroll.manager.*;
import com.corejava.employeepayroll.exception.*;
import com.corejava.employeepayroll.util.InputValidator;
import java.time.LocalDate;
import java.util.*;

public class EmployeeManagementApplication {
    private final Scanner sc=new Scanner(System.in);
    private final EmployeeManager employeeManager=new EmployeeManager();
    private final DepartmentManager departmentManager=new DepartmentManager();
    private final PayrollManager payrollManager=new PayrollManager();

    public static void main(String[] args){new EmployeeManagementApplication().run();}
    private void run(){
        boolean running=true;
        while(running){
            System.out.println("\\n=== EMPLOYEE MANAGEMENT & PAYROLL SYSTEM ===");
            System.out.println("1 Add employee  2 List employees  3 Search employee  4 Update name");
            System.out.println("5 Remove employee  6 Activate/deactivate  7 Add department  8 List departments");
            System.out.println("9 Assign department  10 Manage skills  11 Enqueue payroll  12 Process next payroll");
            System.out.println("13 Bulk payroll  14 Reports  15 Payroll history  0 Exit");
            int choice=InputValidator.readInt(sc,"Choose: ");
            try{
                switch(choice){
                    case 1->addEmployee(); case 2->employeeManager.getAll().forEach(System.out::println);
                    case 3->searchEmployee(); case 4->employeeManager.updateName(InputValidator.readInt(sc,"Employee ID: "),InputValidator.readText(sc,"New name: "));
                    case 5->employeeManager.remove(InputValidator.readInt(sc,"Employee ID: "));
                    case 6->{int id=InputValidator.readInt(sc,"Employee ID: ");boolean active=InputValidator.readText(sc,"Active? (y/n): ").equalsIgnoreCase("y");employeeManager.setActive(id,active);}
                    case 7->addDepartment(); case 8->departmentManager.getAll().forEach(System.out::println);
                    case 9->assignDepartment(); case 10->manageSkills(); case 11->enqueuePayroll();
                    case 12->System.out.println(payrollManager.processNext());
                    case 13->payrollManager.processBulk(employeeManager.getAll()).forEach(System.out::println);
                    case 14->reports(); case 15->payrollManager.getHistory().forEach(System.out::println);
                    case 0->running=false; default->System.out.println("Invalid option.");
                }
            }catch(Exception e){System.out.println("Error: "+e.getMessage());}
        }
        payrollManager.close();System.out.println("Application closed.");
    }
    private void addEmployee()throws Exception{
        int id=InputValidator.readInt(sc,"ID: ");String name=InputValidator.readText(sc,"Name: ");
        int age=InputValidator.readInt(sc,"Age: ");String email=InputValidator.readText(sc,"Email: ");
        String contact=InputValidator.readText(sc,"Contact: ");String designation=InputValidator.readText(sc,"Designation: ");
        int deptId=InputValidator.readInt(sc,"Department ID (0 for none): ");
        Department dept=deptId==0?null:departmentManager.find(deptId);
        String dateText=InputValidator.readText(sc,"Joining date (YYYY-MM-DD, blank=today): ");
        LocalDate date=dateText.isBlank()?LocalDate.now():LocalDate.parse(dateText);
        System.out.println("1 Permanent  2 Contract  3 Intern");
        int type=InputValidator.readInt(sc,"Type: ");Employee e;
        if(type==1)e=new PermanentEmployee(id,name,age,email,contact,dept,designation,date,
                InputValidator.readDouble(sc,"Basic salary: "),InputValidator.readDouble(sc,"HRA: "),
                InputValidator.readDouble(sc,"DA: "),InputValidator.readDouble(sc,"Allowances: "),InputValidator.readDouble(sc,"Deductions: "));
        else if(type==2)e=new ContractEmployee(id,name,age,email,contact,dept,designation,date,
                InputValidator.readDouble(sc,"Hourly rate: "),InputValidator.readInt(sc,"Hours worked: "));
        else if(type==3)e=new Intern(id,name,age,email,contact,dept,designation,date,
                InputValidator.readDouble(sc,"Stipend: "),InputValidator.readDouble(sc,"Allowance: "));
        else throw new IllegalArgumentException("Invalid employee type.");
        employeeManager.addEmployee(e);System.out.println("Employee added.");
    }
    private void searchEmployee()throws Exception{
        int id=InputValidator.readInt(sc,"Search by ID (enter -1 for name): ");
        if(id!=-1)System.out.println(employeeManager.findById(id));
        else employeeManager.searchByName(InputValidator.readText(sc,"Name contains: ")).forEach(System.out::println);
    }
    private void addDepartment(){
        int id=InputValidator.readInt(sc,"Department ID: ");
        departmentManager.add(new Department(id,InputValidator.readText(sc,"Name: "),
                InputValidator.readText(sc,"Department head: "),InputValidator.readText(sc,"Location: ")));
        System.out.println("Department added.");
    }
    private void assignDepartment()throws Exception{
        Employee e=employeeManager.findById(InputValidator.readInt(sc,"Employee ID: "));
        departmentManager.assign(e,InputValidator.readInt(sc,"Department ID: "));System.out.println("Department assigned.");
    }
    private void manageSkills()throws Exception{
        Employee e=employeeManager.findById(InputValidator.readInt(sc,"Employee ID: "));
        String action=InputValidator.readText(sc,"Add or remove skill (a/r): ");
        String skill=InputValidator.readText(sc,"Skill: ");
        if(action.equalsIgnoreCase("a"))System.out.println(e.addSkill(skill)?"Skill added.":"Skill already exists.");
        else System.out.println(e.removeSkill(skill)?"Skill removed.":"Skill not found.");
        System.out.println("Skills: "+e.getSkills());
    }
    private void enqueuePayroll()throws Exception{
        Employee e=employeeManager.findById(InputValidator.readInt(sc,"Employee ID: "));
        payrollManager.enqueue(e);System.out.println("Payroll queued. Pending requests: "+payrollManager.pendingCount());
    }
    private void reports(){
        System.out.println("-- Department-wise --");
        employeeManager.groupByDepartment().forEach((k,v)->System.out.println(k+" : "+v.size()));
        System.out.println("-- Designation counts --");employeeManager.countByDesignation().forEach((k,v)->System.out.println(k+" : "+v));
        employeeManager.highestPaid().ifPresent(e->System.out.println("Highest paid: "+e.getName()+" = "+e.calculateSalary()));
        employeeManager.lowestPaid().ifPresent(e->System.out.println("Lowest paid: "+e.getName()+" = "+e.calculateSalary()));
    }
}
