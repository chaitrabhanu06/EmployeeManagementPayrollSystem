package com.corejava.employeepayroll.model;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

public class Department {
    private final int id;
    private String name, head, location;
    private final Set<Employee> employees = new LinkedHashSet<>();
    public Department(int id, String name, String head, String location) {
        if (id <= 0 || name == null || name.isBlank()) throw new IllegalArgumentException("Valid department ID and name required.");
        this.id=id; this.name=name.trim(); this.head=head; this.location=location;
    }
    public int getId(){return id;} public String getName(){return name;}
    public void setName(String name){if(name==null||name.isBlank())throw new IllegalArgumentException("Name required.");this.name=name.trim();}
    public String getHead(){return head;} public String getLocation(){return location;}
    public boolean addEmployee(Employee e){return employees.add(e);}
    public void removeEmployee(Employee e){employees.remove(e);}
    public Set<Employee> getEmployees(){return Collections.unmodifiableSet(employees);}
    @Override public String toString(){return "Department ID="+id+", Name="+name+", Head="+head+", Location="+location+", Employees="+employees.size();}
}
