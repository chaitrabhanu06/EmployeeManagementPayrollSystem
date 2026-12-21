package com.corejava.employeepayroll.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public abstract class Employee {
    private final int id;
    private String name;
    private int age;
    private String email;
    private String contactNumber;
    private Department department;
    private String designation;
    private LocalDate joiningDate;
    private final Set<String> skills = new HashSet<>();
    private boolean active = true;

    protected Employee(int id, String name, int age, String email, String contactNumber,
                       Department department, String designation, LocalDate joiningDate) {
        this.id = id;
        setName(name);
        setAge(age);
        setEmail(email);
        setContactNumber(contactNumber);
        this.department = department;
        this.designation = designation;
        this.joiningDate = joiningDate == null ? LocalDate.now() : joiningDate;
    }

    public abstract double calculateSalary();

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be empty.");
        this.name = name.trim();
    }
    public int getAge() { return age; }
    public void setAge(int age) {
        if (age < 18 || age > 100) throw new IllegalArgumentException("Age must be between 18 and 100.");
        this.age = age;
    }
    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
            throw new IllegalArgumentException("Enter a valid email.");
        this.email = email;
    }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || contactNumber.isBlank()) throw new IllegalArgumentException("Contact number required.");
        this.contactNumber = contactNumber;
    }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
    public LocalDate getJoiningDate() { return joiningDate; }
    public Set<String> getSkills() { return new HashSet<>(skills); }
    public boolean addSkill(String skill) {
        if (skill == null || skill.isBlank()) throw new IllegalArgumentException("Skill cannot be empty.");
        return skills.add(skill.trim());
    }
    public boolean removeSkill(String skill) { return skills.remove(skill); }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Employee other)) return false;
        return id == other.id;
    }
    @Override public int hashCode() { return Objects.hash(id); }
    @Override public String toString() {
        return "ID=" + id + ", Name=" + name + ", Type=" + getClass().getSimpleName()
                + ", Designation=" + designation + ", Department="
                + (department == null ? "Unassigned" : department.getName())
                + ", Active=" + active + ", Skills=" + skills;
    }
}
