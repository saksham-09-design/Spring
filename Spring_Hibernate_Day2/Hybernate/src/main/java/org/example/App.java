package org.example;

import org.example.product.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;


import java.util.List;

public class App 
{
    public static void main( String[] args )
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        //Adding a Product to DB
//        Product p1 = new Product("Samsung S25 Ultra",149999.0);
//        session.save(p1);

        //For Selecting
//        String hql = "from Product";
//        Query<Product> q = session.createQuery(hql);
//        List<Product> p = q.list();
//        for(Product pp:p){
//            System.out.println(pp);
//        }

        //Update
//        Product p2 = session.get(Product.class,2);
//        System.out.println(p2);
//        p2.setP_price(70000);
//        session.update(p2);


        //Deleting
        Product p3 = session.get(Product.class, 4);
        session.delete(p3);
        System.out.println("Product Deleted!");
        String hql = "from Product";
        Query<Product> q = session.createQuery(hql);
        List<Product> p = q.list();
        for(Product pp:p){
            System.out.println(pp);
        }


        //Deletion, Insertion will only happen on this....
        //For commiting the changes
        session.beginTransaction().commit();

        //Cleanup
        session.close();
        sf.close();

    }
}
