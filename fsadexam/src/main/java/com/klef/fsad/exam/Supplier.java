package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
public class Supplier
{
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 public int id;

 public String name;
 public String description;

 @Temporal(TemporalType.DATE)
 public Date date;

 public String status;
}