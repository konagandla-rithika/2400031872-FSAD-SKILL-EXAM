package com.klef.fsad.exams;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo
{

 public static void main(String[] args)
 {

  Configuration cfg = new Configuration();
  cfg.configure("hibernate.cfg.xml");

  SessionFactory sf = cfg.buildSessionFactory();

  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  // Insert Record

  Vehicle v = new Vehicle("Car","Electric Car",new Date(),"Available");

  session.save(v);

  tx.commit();

  System.out.println("Vehicle inserted successfully");

  session.close();

  // Update Record

  Session session2 = sf.openSession();
  Transaction tx2 = session2.beginTransaction();

  Vehicle v2 = session2.get(Vehicle.class,1);

  if(v2!=null)
  {
   v2.setName("Updated Car");
   v2.setStatus("Sold");

   session2.update(v2);

   System.out.println("Vehicle updated successfully");
  }

  tx2.commit();

  session2.close();
  sf.close();

 }

}
