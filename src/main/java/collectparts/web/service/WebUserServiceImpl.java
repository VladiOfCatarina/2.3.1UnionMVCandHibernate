package collectparts.web.service;

import collectparts.hiber.entity.User;
import collectparts.hiber.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import collectparts.web.interfaces.WebUserService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class WebUserServiceImpl implements WebUserService {

    private final UserService userService;

    @Autowired
    public WebUserServiceImpl(UserService userService) {
        this.userService = userService;
    }

    @Override
    public List<User> getUserList(int count) {
        List<User> tempList = userService.listUsers();
        return tempList.stream().limit(Math.max(0, count)).collect(Collectors.toList());
    }

    @Override
    public void add(User user) {
        userService.add(user);
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userService.getUserById(id);
    }

    @Override
    public void delete(User user) {
        userService.delete(user);
    }

    @Override
    public void edit(User user) {
        userService.edit(user);
    }

}
