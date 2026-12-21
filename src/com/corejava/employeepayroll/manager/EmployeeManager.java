package com.corejava.employeepayroll.manager;

import com.corejava.employeepayroll.model.Employee;
import com.corejava.employeepayroll.exception.*;
import java.util.*;

public class EmployeeManager {
    private final List<Employee> employees = new ArrayList<>();
    private final Map<Integer,Employee> byId = new HashMap<>();

    public synchronized void addEmployee(Employee e) throws DuplicateEmployeeException {
        if(byId.containsKey(e.getId())) throw new DuplicateEmployeeException("Employee ID already exists: "+e.getId());
        employees.add(e); byId.put(e.getId(),e);
        if(e.getDepartment()!=null)e.getDepartment().addEmployee(e);
    }
    public synchronized Employee findById(int id) throws EmployeeNotFoundException {
        Employee e=byId.get(id); if(e==null)throw new EmployeeNotFoundException("Employee not found: "+id); return e;
    }
    public synchronized List<Employee> getAll(){return new ArrayList<>(employees);}
    public synchronized List<Employee> searchByName(String name){
        return employees.stream().filter(e->e.getName().toLowerCase().contains(name.toLowerCase())).toList();
    }
    public synchronized void remove(int id) throws EmployeeNotFoundException {
        Employee e=findById(id); employees.remove(e);byId.remove(id);
        if(e.getDepartment()!=null)e.getDepartment().removeEmployee(e);
    }
    public synchronized void updateName(int id,String name) throws EmployeeNotFoundException {findById(id).setName(name);}
    public synchronized void setActive(int id,boolean active)throws EmployeeNotFoundException{findById(id).setActive(active);}
    public synchronized List<Employee> findBySkill(String skill){return employees.stream().filter(e->e.getSkills().contains(skill)).toList();}
    public synchronized Map<String,List<Employee>> groupByDepartment(){
        Map<String,List<Employee>> result=new LinkedHashMap<>();
        for(Employee e:employees){String key=e.getDepartment()==null?"Unassigned":e.getDepartment().getName();
            result.computeIfAbsent(key,k->new ArrayList<>()).add(e);}
        return result;
    }
    public synchronized Map<String,Long> countByDesignation(){
        Map<String,Long> result=new TreeMap<>();
        for(Employee e:employees)result.merge(e.getDesignation(),1L,Long::sum);
        return result;
    }
    public synchronized Optional<Employee> highestPaid(){return employees.stream().max(Comparator.comparingDouble(Employee::calculateSalary));}
    public synchronized Optional<Employee> lowestPaid(){return employees.stream().min(Comparator.comparingDouble(Employee::calculateSalary));}
}
