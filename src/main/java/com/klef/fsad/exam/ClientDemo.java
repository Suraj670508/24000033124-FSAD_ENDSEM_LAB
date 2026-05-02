package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
 public static void main(String[] args) {

  Configuration cfg=new Configuration();
  cfg.configure("hibernate.cfg.xml");

  SessionFactory sf=cfg.buildSessionFactory();
  Session s=sf.openSession();

  // INSERT
  Transaction t=s.beginTransaction();

  Payment p=new Payment(1,"Online","2026","Paid");
  s.save(p);

  t.commit();

  // DELETE using HQL named parameter
  Transaction t2=s.beginTransaction();

  Query q=s.createQuery("delete from Payment where id=:i");
  q.setParameter("i",1);

  q.executeUpdate();

  t2.commit();

  System.out.println("Deleted successfully");

  s.close();
  sf.close();
 }
}