package org.example;

import org.example.employee.Employee;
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

        //Inserting Values
        //Creating Objects
        System.out.println("==========Employee CRUD==========");
        System.out.println("==========CREATE==========");
        Employee e1 = new Employee("Rahul", 50000);
        Employee e2 = new Employee("Raman", 50000);
        Employee e3 = new Employee("Raj", 50000);
        Employee e4 = new Employee("Reeta", 60000);
        session.save(e1);
        session.save(e2);
        session.save(e3);
        session.save(e4);
        session.beginTransaction().commit();
        System.out.println("4 Employees Saved!");

        //Displaying Employees
        String query = "from Employee where emp_sal=50000";
        Query<Employee> q = session.createQuery(query);
        List<Employee> emp = q.list();
        for(Employee e: emp){
            System.out.println(e);
            System.out.println("-------------------");
        }

        //Updating Employees
        Employee empUp = session.get(Employee.class,3);
        empUp.setEmp_sal(70000);
        session.update(empUp);
        session.beginTransaction().commit();
        Employee empAfUp = session.get(Employee.class,3);
        System.out.println("Updated Employee: ");
        System.out.println(empAfUp);

        //Deleting Employee
        Employee empDel = session.get(Employee.class,3);
        session.delete(empDel);
        session.beginTransaction().commit();
        System.out.println("Employee with ID 3 deleted successfully! Remaining employees: ");
        String query1 = "from Employee";
        Query<Employee> q1 = session.createQuery(query1);
        List<Employee> emp1 = q1.list();
        for(Employee e: emp1){
            System.out.println(e);
            System.out.println("-------------------");
        }
    }
}
