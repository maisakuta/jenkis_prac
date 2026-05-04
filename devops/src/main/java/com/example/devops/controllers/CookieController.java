package com.example.devops.controllers;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CookieController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/cookies")
    public String cookiesDemo(
            @RequestParam(value = "usernm", required = false) String username,
            HttpServletRequest request,
            HttpServletResponse response,
            org.springframework.ui.Model model) {

        Cookie[] cookies = request.getCookies();
        int visitCount = 0;
        boolean userExists = false;

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("visitCount".equals(cookie.getName())) {
                    visitCount = Integer.parseInt(cookie.getValue());
                }
                if ("username".equals(cookie.getName())) {
                    userExists = true;
                }
            }
        }

        visitCount++;

        Cookie visitCookie = new Cookie("visitCount", String.valueOf(visitCount));
        visitCookie.setMaxAge(60 * 60 * 24);
        response.addCookie(visitCookie);

        if (!userExists && username != null) {
            Cookie userCookie = new Cookie("username", username);
            userCookie.setMaxAge(60 * 60 * 24);
            response.addCookie(userCookie);
        }

        model.addAttribute("username", username != null ? username : "Guest");
        model.addAttribute("visitCount", visitCount);

        return "cookies";
    }
}