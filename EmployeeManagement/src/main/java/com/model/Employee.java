package com.model;

import java.util.Objects;

public class Employee {
private int empid;
private String ename;
private double salary;
private String dept;

public Employee(int empid, String ename, double salary, String dept) {
	super();
	this.empid = empid;
	this.ename = ename;
	this.salary = salary;
	this.dept = dept;
}

public int getEmpid() {
	return empid;
}

public void setEmpid(int empid) {
	this.empid = empid;
}

public String getEname() {
	return ename;
}

public void setEname(String ename) {
	this.ename = ename;
}

public double getSalary() {
	return salary;
}

public void setSalary(double salary) {
	this.salary = salary;
}

public String getDept() {
	return dept;
}

public void setDept(String dept) {
	this.dept = dept;
}

@Override
public int hashCode() {
	return Objects.hash(dept, empid, ename, salary);
}

@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Employee other = (Employee) obj;
	return Objects.equals(dept, other.dept) && empid == other.empid && Objects.equals(ename, other.ename)
			&& Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary);
}

@Override
public String toString() {
	return "Employee [empid=" + empid + ", ename=" + ename + ", salary=" + salary + ", dept=" + dept + "]";
}


}
