package com.service;
import java.util.ArrayList;
import com.Excep.EmployeeNotFoundException;

import com.dao.EmployeeDao;
import com.entity.Employee;
public class EmpoyeeService {
	EmployeeDao dao=new EmployeeDao();
    public String insertEmp(Employee employee)
    {
    	String msg=dao.insertData(employee);
    return  msg;	
    }
    public String getEmp(ArrayList<Employee> employee)
    {
   return dao.getEmployee(employee);
    }
    public ArrayList<Employee> getAllEmp()
    {
    ArrayList<Employee> employee=dao.getAllEmployee();
    return employee;
    }
    public Employee getEmployeeBy(int id)
    {
    Employee employee=dao.getEmployeeById(id);
    if(employee==null)
    {
    	throw new EmployeeNotFoundException("employee not found for id"+id);
    }
    return employee;
    }
    public String update2(Employee employee)
    {
   return dao.update3(employee);
    }
    public String delete1(int id)
    {
   return  dao.delete2(id);
    }
}