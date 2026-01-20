package com.model;

public class Employee {
	private int id;
	private String name;
	private String dept;
	private String role;
	private double salary;
	private int experience;
	public Employee(int id, String name, String dept, String role, double salary, int experience) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.role = role;
		this.salary = salary;
		this.experience = experience;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", dept=" + dept + ", role=" + role + ", salary=" + salary
				+ ", experience=" + experience + "]";
	}
	
}
