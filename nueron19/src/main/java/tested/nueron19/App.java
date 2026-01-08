package tested.nueron19;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       Configuration cf1=new Configuration().configure().addAnnotatedClass(Employee.class).addAnnotatedClass(Regularemp.class).addAnnotatedClass(Contractemp.class);
       SessionFactory sf1=cf1.buildSessionFactory();
       Session s2=sf1.openSession();
       Transaction t1=s2.beginTransaction();
       Employee e1=new Employee();
       e1.setEmpid(1);
       e1.setEmpname("naveen");
       s2.save(e1);
       
       Regularemp r=new Regularemp();
       r.setBonus(3000);
       r.setEmpname("venky");
       r.setEmpid(43);
       r.setSlary(40000);
       s2.save(r);
       
       
      Contractemp c1=new Contractemp();
      c1.setPay_per_hour(1200);
      s2.save(c1);
      t1.commit();
      s2.close();
    }
}
