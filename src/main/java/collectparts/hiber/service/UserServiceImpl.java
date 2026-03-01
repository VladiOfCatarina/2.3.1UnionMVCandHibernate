package collectparts.hiber.service;

import collectparts.hiber.entity.User;
import collectparts.hiber.interfaces.UserDao;
import collectparts.hiber.interfaces.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Transactional
    @Override
    public User add(User user) {
        return userDao.add(user);
    }

    @Transactional
    @Override
    public Optional<User> getUserById(Long id) {
        return userDao.getUserById(id);
    }


    @Transactional
    @Override
    public void delete(User user) {
        userDao.delete(user);
    }

    @Transactional
    @Override
    public void edit(User user) {
        userDao.edit(user);
    }

    @Transactional
    @Override
    public List<User> listUsers() {
        return userDao.listUsers();
    }
}
