package com.coffee.controller;

import com.coffee.entity.Account;
import com.coffee.service.AccountService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private AccountService accountService;

    @GetMapping({"/", "/login", "/coffee"})
    public String showLoginPage() {
        return "login"; //login.html
    }

    @GetMapping("/logout")
    public String doLogout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    public String doLogin(@RequestParam("email") String email, @RequestParam("pass") String password, Model model, HttpSession session) {
        Account acc = accountService.authenticate(email, password);
        return "redirect:/products/";
    }
}
