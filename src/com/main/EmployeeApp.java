package com.main;

import java.util.List;
import java.util.Scanner;

import com.model.Employee;
import com.service.EmployeeService;

public class EmployeeApp {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		EmployeeService service=new EmployeeService();
		boolean flag=true;
		while(flag) {
			System.out.println("""
				1. Add Employee
				2. View All Employees
				3. Get Employee By ID
				4. Delete Employee
				5. Filter By Department
				6. Filter By Salary
				7. Sort By Salary Ascending
				8. Sort By Salary Descending
				9. Sort By Experience
				10. Highest Paid Employee
				11. Total Salary
				12. Group By Department
				13. Count By Department
				14. Top 3 Highest Paid By Department
				0. Exit	""");
			System.out.println("________________________________");
			System.out.println("Enter the choice to perform operation from the menu: ");
			int choice=sc.nextInt();
			switch (choice) {
			case 1:
				System.out.println("Enter the employee id: ");
				int id=sc.nextInt();
				sc.nextLine();
				
				System.out.println("Enter employee name: ");
				String name=sc.nextLine();
				
				System.out.println("Enter department name: ");
				String dept=sc.nextLine();
				
				System.out.println("Enter the role: ");
				String role=sc.nextLine();
				
				System.out.println("Enter salary: ");
				double sal=sc.nextDouble();
				
				System.out.println("Enter experience of employee: ");
				int exp=sc.nextInt();
				
				Employee emp= new Employee(id, name, dept, role, sal, exp);
				service.addEmployee(emp);
				System.out.println("^^^^^^^^^  Employee added successfully  ^^^^^^^");
				System.out.println("_________________________________________________");
				
				break;
				
			case 2:
				List<Employee> empList=service.getAllEmployees();
				System.out.println("====================================");
				empList.stream()
				.forEach((e) ->{
				System.out.println("\tEId: " + e.getId() + "\n\tEName: "+e.getName() + "\n\tDepartment: " + e.getDept()+ "\n\tRole: "+e.getRole()+"\n\tSalary: "+e.getSalary()+"\n\tExperience: "+e.getExperience());
				System.out.println("-------------------------------------------");
				});
				
				break;
				
			case 3:
			    System.out.print("Enter Employee ID: ");
			    int searchId = sc.nextInt();

			    service.getEmployeeById(searchId)
			           .ifPresentOrElse(
			               e -> System.out.println(e),
			               () -> System.out.println("Employee not found")
			           );
			    break;
			    
			case 4:
			    System.out.print("Enter Employee ID to delete: ");
			    int delId = sc.nextInt();

			    service.deleteEmployeeById(delId);
			    System.out.println("If employee existed, it has been deleted.");
			    break;
			    
			case 5:
			    sc.nextLine();
			    System.out.print("Enter Department: ");
			    String deptName = sc.nextLine();

			    List<Employee> deptList = service.filterByDepartment(deptName);
			    if (deptList.isEmpty()) {
			        System.out.println("No employees found in this department.");
			    } else {
			        deptList.forEach(System.out::println);
			    }
			    break;

			case 6:
			    System.out.print("Enter minimum salary: ");
			    double minSalary = sc.nextDouble();

			    List<Employee> salaryList = service.filterBySalaryGreaterThan(minSalary);
			    if (salaryList.isEmpty()) {
			        System.out.println("No employees found.");
			    } else {
			        salaryList.forEach(System.out::println);
			    }
			    break;

			case 7:
			    service.sortBySalaryAscending()
			           .forEach(System.out::println);
			    break;

			case 8:
			    service.sortBySalaryDescending()
			           .forEach(System.out::println);
			    break;

			case 9:
			    service.sortByExperience()
			           .forEach(System.out::println);
			    break;

			case 10:
			    service.getHighestPaidEmployee()
			           .ifPresentOrElse(
			               e -> System.out.println("Highest Paid Employee:\n" + e),
			               () -> System.out.println("No employees available.")
			           );
			    break;

			case 11:
			    double totalSalary = service.getTotalSalary();
			    System.out.println("Total Salary of All Employees: " + totalSalary);
			    break;

			case 12:
			    service.groupByDepartment().forEach((d, list) -> {
			        System.out.println("\nDepartment: " + d);
			        list.forEach(System.out::println);
			    });
			    break;

			case 13:
			    service.countByDepartment().forEach((d, count) ->
			        System.out.println(d + " : " + count)
			    );
			    break;

			case 14:
			    sc.nextLine();
			    System.out.print("Enter Department: ");
			    String deptTop = sc.nextLine();

			    List<Employee> top3 = service.top3HighestPaidEmployeeByDepartment(deptTop);
			    if (top3.isEmpty()) {
			        System.out.println("No employees found.");
			    } else {
			        top3.forEach(System.out::println);
			    }
			    break;

			case 0:
				System.out.println("<<<<< THANK YOU >>>>>");
				flag=false;
				break;

			default:
				break;
			}
		}
	}

}
