package org.example.springmvc.DAO;



import org.example.springmvc.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import javax.transaction.Transactional;
import java.util.List;

@Repository
public class StudentDAOImpl implements StudentDAO{
    @Autowired
    SessionFactory sessionFactory;

    @Override
    @Transactional
    public void save(Student s){
        Session session = sessionFactory.openSession();
        session.save(s);
        session.close();
    }
    @Transactional
    public List<Student> getAllStudents(){
        System.out.println(sessionFactory.getCurrentSession().createQuery("from Student").list().size());
        return sessionFactory.getCurrentSession().createQuery("from Student").list();
    }
}
