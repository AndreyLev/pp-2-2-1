package hiber.dao;

import hiber.model.User;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class UserDaoImp implements UserDao {

   @Autowired
   private SessionFactory sessionFactory;

   @Override
   public void add(User user) {
      sessionFactory.getCurrentSession().save(user);
   }

   @Override
   @SuppressWarnings("unchecked")
   public List<User> listUsers() {
      TypedQuery<User> query=sessionFactory.getCurrentSession().createQuery("from User");
      return query.getResultList();
   }
    
    @Override
    public List<User> getUsers(String carModel, int carSeries) {
       StringBuilder hql = new StringBuilder();
       hql.append("SELECT u FROM User u ");
       hql.append("INNER JOIN u.car c ");
       hql.append("WHERE c.model = :model AND c.series = :series");
       TypedQuery<User> query = sessionFactory.getCurrentSession().createQuery(hql.toString(), User.class);
       query.setParameter("model", carModel);
       query.setParameter("series", carSeries);
       return query.getResultList();
    }
    
    
}
