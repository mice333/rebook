package ru.mice333.rebook.contollers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ru.mice333.rebook.entities.User;
import ru.mice333.rebook.exceptions.ResourceNotFoundException;
import ru.mice333.rebook.repositories.UserRepository;
import ru.mice333.rebook.services.UserService;

import java.nio.file.AccessDeniedException;

@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;

    @GetMapping("/{id}")
    public String showUserProfile(Model model, @PathVariable Long id, Authentication authentication) {
        User user = userService.getUserById(id);

        // Добавляем флаг, является ли текущий пользователь владельцем
        if (authentication != null && authentication.isAuthenticated()) {
            User userDetails = (User) authentication.getPrincipal();
            model.addAttribute("principal", userDetails.getUsername());
            model.addAttribute("isOwner", id.equals(userDetails.getId()));
        } else {
            model.addAttribute("isOwner", false);
        }

        model.addAttribute("user", user);
        return "profile";
    }

    @GetMapping("/{userId}/settings/info")
    public String showUpdateUserProfile(Model model,
                                        @PathVariable Long userId,
                                        Authentication authentication) {

        checkUserOwnership(userId, authentication);

        User user = userService.getUserById(userId);
        model.addAttribute("user", user);
        model.addAttribute("id", userId);

        return "edit-profile";
    }


    @PostMapping("/{userId}/settings/info")
    public String updateUserProfile(@PathVariable Long userId,
                                    @ModelAttribute User user,
                                    Authentication authentication,
                                    RedirectAttributes redirectAttributes) throws AccessDeniedException {

        checkUserOwnership(userId, authentication);
        userService.updateUser(userId, user);
        redirectAttributes.addFlashAttribute("success", "Profile updated successfully");

        return "redirect:/user/" + userId + "/settings/info";
    }

    private void checkUserOwnership(Long userId, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new ResourceNotFoundException("User not found");
        }

        User userDetails = (User) authentication.getPrincipal();
        if (!userId.equals(userDetails.getId())) {
            throw new ResourceNotFoundException("User not found");
        }
    }
}
