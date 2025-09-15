package com.example.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args){

        System.out.println("hello world");

        Student ritesh = new Student();
        ritesh.setId(101);
        ritesh.setName("ritik");
        ritesh.setHobbie("coding");

        SessionFactory factory = new Configuration()
                .addAnnotatedClass(com.example.demo.Student.class)
                .configure()
                .buildSessionFactory();
        Session session = factory.openSession();

//        Transaction transaction = session.beginTransaction();
//        session.persist(ritesh);
//        transaction.commit();

//        Student result = session.get(Student.class, 1);
//        Student result = session.find(Student.class, 1);
//        Student result = session.byId(Student.class).load(100);
        Transaction transaction = session.beginTransaction();
//        session.update(ritesh);
        session.merge(ritesh);
        transaction.commit();

        Student result = session.byId(Student.class).load(ritesh.getId());
        System.out.println(result);

        session.remove(ritesh);

//        result = session.byId(Student.class).load(ritesh.getId());
//        System.out.println(result);

        session.close();

	}

}
