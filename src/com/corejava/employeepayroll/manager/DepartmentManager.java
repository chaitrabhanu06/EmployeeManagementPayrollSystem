package com.corejava.employeepayroll.manager;

import com.corejava.employeepayroll.model.*;
import com.corejava.employeepayroll.exception.DepartmentNotFoundException;
import java.util.*;

public class DepartmentManager {
    private final Map<Integer,Department> departments=new HashMap<>();
    public synchronized void add(Department d){if(departments.putIfAbsent(d.getId(),d)!=null)throw new IllegalArgumentException("Department ID already exists.");}
    public synchronized Department find(int id)throws DepartmentNotFoundException{
        Department d=departments.get(id);if(d==null)throw new DepartmentNotFoundException("Department not found: "+id);return d;
    }
    public synchronized List<Department> getAll(){return new ArrayList<>(departments.values());}
    public synchronized void remove(int id)throws DepartmentNotFoundException{
        Department d=find(id);if(!d.getEmployees().isEmpty())throw new IllegalStateException("Cannot remove a department that has employees.");
        departments.remove(id);
    }
    public synchronized void assign(Employee e,int departmentId)throws DepartmentNotFoundException{
        Department target=find(departmentId);
        if(e.getDepartment()!=null)e.getDepartment().removeEmployee(e);
        e.setDepartment(target);target.addEmployee(e);
    }
}
