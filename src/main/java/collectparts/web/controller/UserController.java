package collectparts.web.controller;


import collectparts.hiber.entity.User;
import collectparts.web.interfaces.WebUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/users")
public class UserController {

    private final WebUserService webUserService;

    @Autowired
    public UserController(WebUserService webUserService) {
        this.webUserService = webUserService;
    }

    @GetMapping()
    public String AllUsers(@RequestParam(value = "count", required = false, defaultValue = "100")
                           int count,
                           Model model) {
        if (count < 0) {
            count = 0;
        } else if (count > 1000) {
            count = 1000;
        }
        model.addAttribute("users", webUserService.getUserList(count));
        return "getallusers";
    }

    @GetMapping(value = "/adding")
    public String addUserForm(Model model) {
        model.addAttribute("user", new User());
        return "addform";
    }

    @PostMapping(value = "/adding")
    public String createUser(@ModelAttribute User user) {
        webUserService.add(user);
        return "redirect:/users";
    }

    @GetMapping(value = "/getuserbyid")
    public String getUserById(@RequestParam(required = false) Long id, Model model) {
        if (id == null) {
            return "getuserbyid";
        }

        Optional<User> user = webUserService.getUserById(id);
        model.addAttribute("user", user.orElse(null));
        return "getuserbyid";
    }

    @GetMapping("/deleteuser")
    public String deleteForm() {
        return "deleteuser";
    }

    @PostMapping("/deleteuser")
    public String deleteUser(@RequestParam Long id) {
        Optional<User> user = webUserService.getUserById(id);
        user.ifPresent(webUserService::delete);

        return "redirect:/users";
    }

    @GetMapping("/edituser")
    public String findToEdit(@RequestParam(required = false) Long id, Model model) {
        if (id != null) {
            Optional<User> user = webUserService.getUserById(id);
            model.addAttribute("user", user.orElse(null));
        }
        return "edituser";
    }


    @PostMapping("/edituser")
    public String saveEdit(@ModelAttribute User user) {
        webUserService.edit(user);
        return "redirect:/users";
    }


}
