package com.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.model.Employee;

public class EmployeeService {
	
	private List<Employee> empList;
	private Map<Integer, Employee> empMap;
	
	public EmployeeService(List<Employee> empList, Map<Integer, Employee> empMap) {
		super();
		this.empList = empList;
		this.empMap = empMap;
	}
	
	public EmployeeService() {
		empList= new ArrayList<Employee>();
		empMap= new HashMap<Integer, Employee>();
	}
	
	public void addEmployee(Employee e) {
		if (e != null) {
			empList.add(e);
			empMap.put(e.getId(), e);
		}
	}
	public List<Employee> getAllEmployees() {
	    return empList;
	}
	public Optional<Employee> getEmployeeById(int id) {
		Optional<Employee> e=Optional.ofNullable(empMap.get(id));
		return e;
	}
	public void deleteEmployeeById(int id) {
		Employee m=empMap.remove(id);
		if(m != null) {
			empList.remove(m);
		}
	}
	public List<Employee> filterByDepartment(String dept) {
		List<Employee> emp=empList.stream()
		.filter(e -> e.getDept().equalsIgnoreCase(dept))
		.collect(Collectors.toList());
		return emp;
	}
	public List<Employee> filterBySalaryGreaterThan(double sal) {
		List<Employee> emp = empList.stream()
		.filter(e -> e.getSalary() > sal)
		.collect(Collectors.toList());
		return emp;    /// v r using collect method to convert it into list and return that
	}
	public List<Employee> filterByExperienceGreaterThan(int exp) {
		List<Employee> emp=empList.stream()
		.filter(e -> e.getExperience() > exp)
		.collect(Collectors.toList());
		return emp;
	}
	public List<Employee> sortBySalaryAscending() {
		List<Employee> s = empList.stream()
//				.sorted((a,b) -> a.getSalary()>b.getSalary())   /// works only for integer
				.sorted(Comparator.comparingDouble(e -> e.getSalary()))   /// or Employee::getSalary()
				.collect(Collectors.toList());
		return s;
	}
	public List<Employee> sortBySalaryDescending() {
		List<Employee> s = empList.stream()
				.sorted(Comparator.comparingDouble(Employee::getSalary).reversed())   /// or Employee::getSalary()
				.collect(Collectors.toList());
		return s;
	}
	public List<Employee> sortByExperience() {
		List<Employee> e = empList.stream()
				.sorted(Comparator.comparingInt(Employee::getExperience))
				.collect(Collectors.toList());
		return e;
	}
	public Optional<Employee> getHighestPaidEmployee() {
		Optional<Employee> e = empList.stream()
//				.mapToDouble(Comparator.comparingDouble(Employee::getSalary))   ///v should not use mtd bcoz when v want number result then v shopuld use, but v want obj 
				.max(Comparator.comparingDouble(Employee::getSalary));
		return e;
	}
	public double getTotalSalary() {
		return empList.stream()
				.mapToDouble(Employee::getSalary)
				.sum();
	}
	public Map<String, List<Employee>> groupByDepartment() {
		return empList.stream()
				.collect(Collectors.groupingBy(Employee::getDept));
	}
	public Map<String, Long> countByDepartment() {
		return empList.stream()
				.collect(Collectors.groupingBy(Employee::getDept,Collectors.counting()));
				
	}
	public List<Employee> top3HighestPaidEmployeeByDepartment(String dept) {
		return empList.stream()
				.filter(e -> e.getDept().equalsIgnoreCase(dept))
				.sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
				.limit(3)
				.collect(Collectors.toList());
				
	}
}
