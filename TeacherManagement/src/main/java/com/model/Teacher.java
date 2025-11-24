package com.model;

import java.util.Objects;

public class Teacher {
	private int teacher_id;
	private String teacher_name;
	private String subject;
	private double salary;
	
	public Teacher(int teacher_id, String teacher_name, String subject, double salary) {
		super();
		this.teacher_id = teacher_id;
		this.teacher_name = teacher_name;
		this.subject = subject;
		this.salary = salary;
	}

	public int getTeacher_id() {
		return teacher_id;
	}

	public void setTeacher_id(int teacher_id) {
		this.teacher_id = teacher_id;
	}

	public String getTeacher_name() {
		return teacher_name;
	}

	public void setTeacher_name(String teacher_name) {
		this.teacher_name = teacher_name;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public int hashCode() {
		return Objects.hash(salary, subject, teacher_id, teacher_name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Teacher other = (Teacher) obj;
		return Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary)
				&& Objects.equals(subject, other.subject) && teacher_id == other.teacher_id
				&& Objects.equals(teacher_name, other.teacher_name);
	}

	@Override
	public String toString() {
		return "Teacher [teacher_id=" + teacher_id + ", teacher_name=" + teacher_name + ", subject=" + subject
				+ ", salary=" + salary + "]";
	}
	
	

}
