package collectparts.web.interfaces;

import collectparts.hiber.entity.User;

import java.util.List;
import java.util.Optional;

public interface WebUserService {

    List<User> getUserList(int count);

    void add(User user);

    Optional<User> getUserById(Long id);

    void delete(User user);

    void edit(User user);
}
