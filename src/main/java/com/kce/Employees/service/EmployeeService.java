package com.kce.Employees.service;

import com.kce.Employees.dao.EmployeeDAO;
import com.kce.Employees.entity.Employee;
import java.util.*;
public class EmployeeService {
   
	
	public String insert(Employee employee) {
		if((!employee.getName().trim().isEmpty())&& employee.getName().length()>2&&employee.getSalary()>500.00&&employee.getDept()!=null&&employee.getDesignation()!=null&&employee.getSalary()!=null) {
				EmployeeDAO EmployeeDao=new EmployeeDAO();
				EmployeeDao.insert(employee);
				return "Employee Added Successfully!";
	}
		return "Fail";
}
	public void update(Employee employee,int id) {
		EmployeeDAO EmployeeDao=new EmployeeDAO();
	  Employee _emp= EmployeeDao.fetchById(id);
	  if(employee!=null&&_emp!=null) {
		  EmployeeDao.update(employee,id);
		}
	  else {
		  System.out.println("Error!You Entered Incorrect Data");
	  }
	}
	public void deletebyId(int id) {
		EmployeeDAO EmployeeDao=new EmployeeDAO();
		  Employee _emp= EmployeeDao.fetchById(id);
		  if(_emp!=null)
	        EmployeeDao.deletebyId(id);
		  else {
	    	  System.out.println("Matching Records Didn't Exist");
	      }
	}
	public Employee fetchbyid(int id) {

	    EmployeeDAO dao = new EmployeeDAO();

	    return dao.fetchById(id);
	}
	public List<Employee> fetchAll(){
		EmployeeDAO EmployeeDao=new EmployeeDAO();
		return EmployeeDao.fetchAll();
	
	}
}