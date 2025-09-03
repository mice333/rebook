package ru.mice333.rebook.contollers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
public class HelloController {

    @GetMapping({"/", "/hello"})
    public String hello(
            Model model,
            @RequestParam(value = "name", required = false, defaultValue = "World") String name,
            Principal principal) {
        model.addAttribute("principal", principal);
        model.addAttribute("name", name);
        return "hello";
    }
}
