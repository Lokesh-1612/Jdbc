package com.Lokesh.jdbcapps;

public class Student {
    private int empid;
    private String empNme;
    private int salary;
    private Student(){

    }

    public Student(String empNme, int salary, int empid) {
        this.empNme = empNme;
        this.salary = salary;
        this.empid = empid;
    }

    @Override
    public String toString() {
        return "Student{" +
                "empid=" + empid +
                ", empNme='" + empNme + '\'' +
                ", salary=" + salary +
                '}';
    }

    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public String getEmpNme() {
        return empNme;
    }

    public void setEmpNme(String empNme) {
        this.empNme = empNme;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
