package collectparts.hiber.interfaces;

import collectparts.hiber.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserDao {

    User add(User user);

    Optional<User> getUserById(Long id);

    void delete(User user);

    List<User> listUsers();

    void edit(User user);

}
