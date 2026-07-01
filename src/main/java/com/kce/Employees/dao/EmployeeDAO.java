package com.kce.Employees.dao;
import java.util.*;
import org.hibernate.Session;

import com.kce.Employees.entity.Employee;
import com.kce.Employees.util.HibernateUtil;

public class EmployeeDAO {

	
	public void  insert(Employee employee) {
		
		Session session=HibernateUtil.getSession().openSession();
		session.getTransaction().begin();
		session.persist(employee);
		session.getTransaction().commit();	
		
	}
	
	public void update(Employee employee,int id) {
	 
		Session	session=HibernateUtil.getSession().openSession();
		session.getTransaction().begin();
		Employee _employee=session.get(Employee.class,id);
		_employee.setDept(employee.getDept());
		_employee.setDesignation(employee.getDesignation());
		_employee.setName(employee.getName());
		_employee.setSalary(employee.getSalary());
		session.merge(_employee);
		session.getTransaction().commit();	
		
	}
	public void deletebyId(int id){
		Session	session=HibernateUtil.getSession().openSession();
		session.getTransaction().begin();
		Employee _employee=session.get(Employee.class,id);
		session.remove(_employee);
		session.getTransaction().commit();	
}
	public Employee fetchById(int id) {

	    Session session = HibernateUtil.getSession().openSession();

	    Employee employee = session.get(Employee.class, id);

	    session.close();

	    return employee;
	}
	public List<Employee> fetchAll(){
		
		Session	session=HibernateUtil.getSession().openSession();
		List<Employee> emplist=session.createQuery("from Employee").list();
		return emplist;
	}
}

