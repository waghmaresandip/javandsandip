package com.main;
import java.util.ArrayList;

import com.Excep.EmployeeNotFoundException;
import com.controller.EmployeeController;
import com.entity.Employee;

public class Main {
	/**
	 * @param args
	 */
	/**
	 * @param args
	 */
	public static void main(String[] args)
	{
	/*EmployeeController e=new EmployeeController();
	Employee e1=new Employee();
	e1.setId(4);;
	e1.setName("nilesh");
	e1.setSalary(5000);
	e1.setDep("IT");
	String m=e.insert(e1);	
	System.out.println(m);*/
		/*EmployeeController e0=new EmployeeController();
		Employee e1=new Employee(4,"nilesh",5000,"hr");
		Employee e2=new Employee(5,"suresh",6000,"civil");
		Employee e3=new Employee(6,"rajesh",7000,"it");
		ArrayList<Employee> employee=new ArrayList<Employee>();
		employee.add(e1);
		employee.add(e2);
		employee.add(e3);
		String str=e0.getEm(employee);
		System.out.println(str);*/
		EmployeeController t1=new EmployeeController();
		String msg=t1.delete(2);
		System.out.println(msg);
		/*ArrayList<Employee> employee=t1.getAll();
		for(Employee emp:employee)
		{
			System.out.println(emp.getId());
			System.out.println(emp.getName());
			System.out.println(emp.getSalary());
			System.out.println(emp.getDep());
		}*/
		/*try
		{
		Employee employee=t1.getEmployee(7);
		System.out.println(employee.getId());
		System.out.println(employee.getName());
		System.out.println(employee.getSalary());
		System.out.println(employee.getDep());
		}
		catch(EmployeeNotFoundException e)
		{
			System.out.println(e.getMessage());
		}*/
		
		//System.out.println(t1.update1(new Employee(2,"sunny",9000.0,"hr")));
		
	
	
	}

}
