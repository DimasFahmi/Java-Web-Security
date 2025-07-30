package com.java_beginner.spring_security.controllers.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/home")
    public String home(Model model, @AuthenticationPrincipal Object principal) {
        if (principal instanceof OAuth2User oauth2User) {
            // Login via Google/Facebook
            model.addAttribute("name", oauth2User.getAttribute("name"));
            model.addAttribute("email", oauth2User.getAttribute("email"));
            model.addAttribute("loginType", "OAuth2 Login");

        } else if (principal instanceof UserDetails userDetails) {
            // Login via form username-password
            model.addAttribute("name", userDetails.getUsername());
            model.addAttribute("email", "N/A");
            model.addAttribute("loginType", "Form Login");

        } else {
            model.addAttribute("name", "Anonymous");
            model.addAttribute("email", "Unknown");
            model.addAttribute("loginType", "Unknown");
        }

        return "home";
    }

}
