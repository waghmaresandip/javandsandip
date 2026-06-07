package com.controller;
import java.util.ArrayList;

import com.entity.Employee;
import com.service.EmpoyeeService;
public class EmployeeController {
	EmpoyeeService e1=new EmpoyeeService();
      public String insert(Employee employee)
      {
    	  String str=e1.insertEmp(employee);
    	  return str;
      }
      public String getEm(ArrayList<Employee> employee)
      {
       return e1.getEmp(employee);
      }
      public ArrayList<Employee> getAll()
      {
      ArrayList<Employee> employee=e1.getAllEmp();
      return employee;
      }
      public Employee getEmployee(int id)
      {
      Employee employee=e1.getEmployeeBy(id);
      return employee;
      }
      public  String update1(Employee employee)
      {
      return e1.update2(employee);
      }
      public String delete(int id)
      {
     return e1.delete1(id);
      }
}
