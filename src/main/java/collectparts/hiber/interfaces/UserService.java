package collectparts.hiber.interfaces;

import collectparts.hiber.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User add(User user);

    Optional<User> getUserById(Long id);

    List<User> listUsers();

    void delete(User user);

    void edit(User user);
}
