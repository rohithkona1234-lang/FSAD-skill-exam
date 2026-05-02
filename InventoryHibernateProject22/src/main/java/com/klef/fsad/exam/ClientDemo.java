package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        Scanner sc = new Scanner(System.in);

        session.beginTransaction();

        Inventory inv = new Inventory();
        inv.setName("Laptop");
        inv.setDescription("Dell Inspiron");
        inv.setDate(new Date());
        inv.setStatus("Available");

        session.save(inv);
        session.getTransaction().commit();

        System.out.println("Record Inserted Successfully. ID: " + inv.getId());

        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        session.beginTransaction();

        Inventory obj = session.get(Inventory.class, id);

        if (obj != null) 
        {
            session.delete(obj);
            System.out.println("Record Deleted Successfully");
        } 
        else 
        {
            System.out.println("Record Not Found");
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
        sc.close();
    }
}
