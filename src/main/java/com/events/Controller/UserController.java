package com.events.Controller;

import com.events.entity.User;
import com.events.service.UserService;
import com.events.service.eventService;
import org.apache.tomcat.util.modeler.BaseAttributeFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;
import com.events.service.InterestService;
@Controller
public class UserController {

    @Autowired
    private UserService service; // Utilise l'instance 'service' injectée

    // LOGIN PAGE
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // LOGIN PROCESS
    @PostMapping("/login")
    public String loginProcess(@RequestParam String email,
                               @RequestParam String password,
                               HttpSession session,
                               Model model) {

        // Correction : Appel via l'instance 'service' et non la classe
        User user = service.findByEmail(email);

        if (user == null || !user.getPassword().equals(password)) {
            // Le message d'erreur sera capturé par th:if="${error}" dans ton HTML
            model.addAttribute("error", "Email ou mot de passe incorrect");
            return "login";
        }

        // GESTION DE LA SESSION : On stocke l'objet user pour le reconnaître sur les autres pages
        session.setAttribute("user", user);
        return "redirect:/home";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Détruit la session
        return "redirect:/login";
    }

    @GetMapping("/register")
    public String showRegister() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute User user, Model model) {
        String result = service.register(user);

        if (result.equals("exists")) {
            model.addAttribute("error", "Cet email est déjà utilisé !");
            return "register";
        }
        return "redirect:/login";
    }
}