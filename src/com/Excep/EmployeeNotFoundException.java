package com.Excep;

public class EmployeeNotFoundException extends RuntimeException {
	public EmployeeNotFoundException(String msg)
	{
		super(msg);
	}

}
