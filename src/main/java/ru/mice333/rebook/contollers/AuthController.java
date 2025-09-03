package ru.mice333.rebook.contollers;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ru.mice333.rebook.dto.LoginRequest;
import ru.mice333.rebook.entities.User;
import ru.mice333.rebook.security.JwtUtils;
import ru.mice333.rebook.services.UserService;

@Slf4j
@Controller
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    @GetMapping("/login")
    public String loginForm(@RequestParam(value = "error", required = false) String error, Model model) {
        if (error != null) {
            switch (error) {
                case "Please login to access this page":
                    model.addAttribute("error", "Пожалуйста, войдите в систему для доступа к этой странице");
                    break;
                case "Please login first":
                    model.addAttribute("error", "Необходима авторизация");
                    break;
                default:
                    model.addAttribute("error", error);
            }
        }
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute LoginRequest request,
                        RedirectAttributes redirectAttributes,
                        HttpServletResponse response) {

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.username(),
                            request.password()
                    )
            );

            String token = jwtUtils.generateToken((UserDetails) authentication.getPrincipal());

            // Сохраняем токен в cookie
            Cookie authCookie = new Cookie("authToken", token);
            authCookie.setPath("/");
            authCookie.setMaxAge(7 * 24 * 60 * 60); // 7 дней
            authCookie.setHttpOnly(true); // Защита от XSS
            response.addCookie(authCookie);

            log.info("Токен выдан пользователю {}", request.username());
            return "redirect:/reviews/my";

        } catch (AuthenticationException e) {
            redirectAttributes.addFlashAttribute("error", "Неверные учетные данные");
            return "redirect:/auth/login";
        }
    }

    @GetMapping("/register")
    public String signUp(@ModelAttribute("error") String error, Model model) {
        if (error != null && !error.isEmpty()) {
            model.addAttribute("error", error);
        }
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String signUp(@ModelAttribute User user, RedirectAttributes redirectAttributes) {
        try {
            userService.signUpUser(user);
            redirectAttributes.addFlashAttribute("message", "Регистрация успешна! Теперь вы можете войти.");
            return "redirect:/auth/login";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/auth/register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpServletResponse response) {
        // Удаляем cookie с токеном
        Cookie authCookie = new Cookie("authToken", null);
        authCookie.setPath("/");
        authCookie.setMaxAge(0);
        response.addCookie(authCookie);

        return "redirect:/auth/login?logout";
    }
}