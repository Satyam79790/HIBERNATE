package com.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.hibernate.entities.User;

public class App 
{
    public static void main( String[] args )
    {
    	User user1 = new User();
    	
    
    	user1.setName("Veronica");
    	user1.setEmail("veronica@gmail.com");
    	user1.setPassword("12345");
    	user1.setGender("Female");
    	user1.setCity("Hawkins");
    	
        Configuration cfg = new Configuration(); 
        cfg.configure("/com/hibernate/config/hibernate.cfg.xml");
       
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession() ;
        Transaction transaction = session.beginTransaction();
       
 //======================== I N S E R T  Operation ==================================================================================  
        try {
        session.save(user1);
        transaction.commit();
        }
        catch(Exception e){
        	transaction.rollback();
        	e.printStackTrace();
        }
        
    }
}
