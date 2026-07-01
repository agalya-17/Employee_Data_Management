package com.kce.Employees.util;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
 private static SessionFactory sessionfactory;
 public static SessionFactory getSession() {
	 if(sessionfactory==null) {
		 sessionfactory=new Configuration().configure("hiber.cfg.xml").buildSessionFactory();
	 }
	 return sessionfactory;
 }
}
