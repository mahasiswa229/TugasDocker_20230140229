package com.tugasdeploy6.deploy.contoller;



import com.tugasdeploy6.deploy.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Controller
public class UserController {

    private List<User> userList = new ArrayList<>();

    @GetMapping("/")
    public String loginPage(HttpSession session) {
        if (session.getAttribute("loggedIn") != null) return "redirect:/home";
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, HttpSession session, Model model) {
        // Login dengan username "admin" dan password "20230140229"
        if ("admin".equals(username) && "20230140229".equals(password)) {
            session.setAttribute("loggedIn", true);
            return "redirect:/home";
        }
        model.addAttribute("error", "Username atau Password salah!");
        return "login";
    }

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        if (session.getAttribute("loggedIn") == null) return "redirect:/";
        model.addAttribute("users", userList);
        return "home";
    }

    @GetMapping("/form")
    public String form(HttpSession session, Model model) {
        if (session.getAttribute("loggedIn") == null) return "redirect:/";
        model.addAttribute("user", new User());
        return "form";
    }

    @PostMapping("/form")
    public String submitForm(@ModelAttribute User user, HttpSession session) {
        if (session.getAttribute("loggedIn") == null) return "redirect:/";
        userList.add(user);
        return "redirect:/home";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
