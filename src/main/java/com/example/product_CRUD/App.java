package com.example.product_CRUD;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        /* -------------------------------
           1. SORT PRODUCTS BY PRICE
        -------------------------------- */
        Query<Product> q1 = session.createQuery(
                "FROM Product ORDER BY price ASC", Product.class);

        List<Product> sorted = q1.list();
        System.out.println("Products sorted by price (Ascending):");
        sorted.forEach(p ->
                System.out.println(p.getName() + " - " + p.getPrice()));

        /* -------------------------------
           2. NAME LIKE SEARCH
        -------------------------------- */
        Query<Product> q2 = session.createQuery(
                "FROM Product WHERE name LIKE :name", Product.class);
        q2.setParameter("name", "%lap%");

        List<Product> nameList = q2.list();
        System.out.println("\nProducts with name containing 'lap':");
        nameList.forEach(p -> System.out.println(p.getName()));

        /* -------------------------------
           3. COUNT PRODUCTS
        -------------------------------- */
        Query<Long> q3 = session.createQuery(
                "SELECT count(p.id) FROM Product p", Long.class);

        System.out.println("\nTotal number of products: " + q3.uniqueResult());

        tx.commit();
        session.close();
        HibernateUtil.getSessionFactory().close();

        System.out.println("\nOperations completed successfully");
    }
}
