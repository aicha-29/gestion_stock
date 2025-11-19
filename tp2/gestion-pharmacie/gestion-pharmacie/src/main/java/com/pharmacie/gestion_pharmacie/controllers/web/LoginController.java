package com.pharmacie.gestion_pharmacie.controllers.web;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Collection;
import java.util.stream.Collectors;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/redirect-by-role")
    public String redirectByRole() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.isAuthenticated()) {
            for (GrantedAuthority authority : authentication.getAuthorities()) {
                String role = authority.getAuthority();

                if (role.equals("ROLE_ADMIN")) {
                    return "redirect:/admin/dashboard";
                } else if (role.equals("ROLE_PHARMACIEN")) {
                    return "redirect:/pharmacien/dashboard";
                } else if (role.equals("ROLE_CAISSIER")) {
                    return "redirect:/caissier/dashboard";
                } else if (role.equals("ROLE_CLIENT")) {
                    return "redirect:/client/dashboard";
                }
            }
        }

        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.isAuthenticated()) {
            String username = authentication.getName();
            Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

            String roles = authorities.stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.joining(", "));

            model.addAttribute("username", username);
            model.addAttribute("roles", roles);

            // Redirection basée sur le rôle principal
            for (GrantedAuthority authority : authorities) {
                String role = authority.getAuthority();
                if (role.equals("ROLE_ADMIN")) {
                    return "redirect:/admin/dashboard";
                } else if (role.equals("ROLE_PHARMACIEN")) {
                    return "redirect:/pharmacien/dashboard";
                } else if (role.equals("ROLE_CAISSIER")) {
                    return "redirect:/caissier/dashboard";
                } else if (role.equals("ROLE_CLIENT")) {
                    return "redirect:/client/dashboard";
                }
            }
        }

        return "dashboard";
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/redirect-by-role";
    }

    @GetMapping("/access-denied")
    public String accessDenied(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null) {
            model.addAttribute("username", authentication.getName());
        }
        return "access-denied";
    }

    @GetMapping("/profile")
    public String profile(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            String username = authentication.getName();
            Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

            String roles = authorities.stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.joining(", "));

            model.addAttribute("username", username);
            model.addAttribute("roles", roles);
        }
        return "profile";
    }
}