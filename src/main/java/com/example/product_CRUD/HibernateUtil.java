package com.example.product_CRUD;


import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static SessionFactory factory;

    static {
        factory = new Configuration()
                    .configure("Hibernate.cfg.xml")
                    .addAnnotatedClass(Product.class)
                    .buildSessionFactory();
    }

    public static SessionFactory getSessionFactory() {
        return factory;
    }

}