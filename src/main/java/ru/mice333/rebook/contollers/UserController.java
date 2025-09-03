package ru.mice333.rebook.contollers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.mice333.rebook.entities.User;
import ru.mice333.rebook.repositories.UserRepository;

import java.security.Principal;

@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    @GetMapping("/{id}")
    public String showUserProfile(Model model, @PathVariable Long id, Principal principal) {
        User user = userRepository.findById(id).orElse(null);
        model.addAttribute("principal", principal);
        model.addAttribute("user", user);
        return "profile";
    }
}
