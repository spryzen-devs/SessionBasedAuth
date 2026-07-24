package com.example.SpringSecurityDemo.controller;

import com.example.SpringSecurityDemo.entity.User;
import com.example.SpringSecurityDemo.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    @GetMapping("/get")
    public List<User> getUsers(){
        return userService.getusers();
    }

    @GetMapping("/debug")
    public String debug(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        System.out.println(session);

        if (session != null) {
            System.out.println(
                    session.getAttribute("SPRING_SECURITY_CONTEXT")
            );
        }

        return "ok";
    }
}
