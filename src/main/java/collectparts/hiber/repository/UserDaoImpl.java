package collectparts.hiber.repository;

import collectparts.hiber.entity.User;
import collectparts.hiber.interfaces.UserDao;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserDaoImpl implements UserDao {

    @PersistenceContext
    private EntityManager entityManager;

    public UserDaoImpl() {

    }


    @Override
    public User add(User user) {
        if (user.getId() == null) {
            entityManager.persist(user);
            return user;
        } else {
            User mergedUser = entityManager.merge(user);
            return mergedUser;
        }
    }

    @Override
    public Optional<User> getUserById(Long id) {
        User user = entityManager.find(User.class, id);
        return Optional.ofNullable(user);
    }

    @Override
    public User update(User user) {
        return entityManager.merge(user);
    }

    @Override
    public void delete(User user) {
        entityManager.remove(entityManager.contains(user) ? user : entityManager.merge(user));
    }

    @Override
    public List<User> listUsers() {
        TypedQuery<User> query = entityManager.createQuery("FROM User", User.class);
        return query.getResultList();
    }
    //Этот метод

    @Override
    public Optional<User> getUserByFullname(String name, String surname) {
        String hql = "FROM User u WHERE u.name = :name AND u.surname = :surname";
        TypedQuery<User> query = entityManager.createQuery(hql, User.class);
        query.setParameter("name", name);
        query.setParameter("surname", surname);
        List<User> result = query.getResultList();

        return result.stream().findFirst();
    }


}
