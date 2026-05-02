package com.klef.fsad.exam;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx1 = session.beginTransaction();
        Department d = new Department("CSE","Dept",new Date(),"ACTIVE");
        session.save(d);
        tx1.commit();
        System.out.println("Inserted ID: "+d.getId());

        Transaction tx2 = session.beginTransaction();
        Department del = session.get(Department.class,d.getId());
        if(del!=null){
            session.delete(del);
            System.out.println("Deleted ID: "+d.getId());
        }
        tx2.commit();
        session.close();
    }
}