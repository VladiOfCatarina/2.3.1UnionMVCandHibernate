package collectparts.hiber.interfaces;

import collectparts.hiber.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User add(User user);

    Optional<User> getUserById(Long id);

    User update(User user);

    void delete(User user);

    List<User> listUsers();

    Optional<User> getUserByFullname(String name, String surname);

}
