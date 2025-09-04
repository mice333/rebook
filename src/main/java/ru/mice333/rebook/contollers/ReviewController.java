package ru.mice333.rebook.contollers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.mice333.rebook.dto.ReviewDTO;
import ru.mice333.rebook.repositories.ReviewRepository;
import ru.mice333.rebook.repositories.UserRepository;
import ru.mice333.rebook.services.ReviewService;

import java.io.IOException;
import java.security.Principal;

@Slf4j
@Controller
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {


    private final ReviewService reviewService;
    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;

    @GetMapping("/new")
    public String showCreateReviewForm(Model model, Principal principal) {
        model.addAttribute("principal", principal);
        return "book-review";
    }

    @PostMapping("/new")
    public String createReview(@ModelAttribute ReviewDTO reviewDTO, Principal principal) throws IOException {
        log.info("{}", reviewDTO);
        reviewService.createReview(reviewDTO, principal.getName());
        return "redirect:/reviews/new";
    }

    @GetMapping("/my")
    public String showMyReviews(Model model, Principal principal) {
        String user = principal.getName();
        model.addAttribute("principal", principal);
        model.addAttribute("reviews", reviewRepository.findAllByUser(userRepository.findByUsername(user).orElse(null)));
        return "my-reviews";
    }

    @GetMapping("/review/{id}")
    public String showEditReviewForm(Model model,@PathVariable Long id) {
        model.addAttribute("id", id);
        model.addAttribute("review", reviewRepository.findById(id).orElseThrow());
        return "edit-review";
    }

    @PostMapping("/review/{id}")
    public String updateReview(@PathVariable Long id, @ModelAttribute ReviewDTO reviewDTO) {
        reviewService.editReview(id, reviewDTO);
        return "redirect:/reviews/my";
    }
}
