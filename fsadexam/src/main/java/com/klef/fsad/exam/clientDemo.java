package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class clientDemo
{
 public static void main(String[] args)
 {
  Session s = new Configuration().configure().buildSessionFactory().openSession();

  Transaction t = s.beginTransaction();

  Supplier sup = new Supplier();
  sup.name="ABC";
  sup.description="Supplier";
  sup.date=new Date();
  sup.status="Active";

  s.save(sup);
  t.commit();

  t=s.beginTransaction();
  Supplier x=s.get(Supplier.class,1);
  x.name="Updated";
  x.status="Inactive";
  t.commit();

  s.close();
 }
}