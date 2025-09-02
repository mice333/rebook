package ru.mice333.rebook.contollers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.mice333.rebook.dto.ReviewDTO;
import ru.mice333.rebook.repositories.ReviewRepository;
import ru.mice333.rebook.services.ImageServiceImpl;
import ru.mice333.rebook.services.ReviewService;

import java.io.*;

@Slf4j
@Controller
@RequestMapping("/reviews")
public class ReviewController {
    @Autowired
    private ImageServiceImpl imageService;
    @Autowired
    private ReviewService reviewService;
    @Autowired
    private ReviewRepository reviewRepository;

    @GetMapping("/new")
    public String showCreateReviewForm() {
        return "book-review";
    }

    @PostMapping("/new")
    public String createReview(@ModelAttribute ReviewDTO reviewDTO) throws IOException {
        log.info("{}", reviewDTO);
        String imageUrl = imageService.getImage(reviewDTO.getImage(), 1L);
        reviewService.createReview(reviewDTO, imageUrl);
        return "redirect:/reviews/new";
    }

    @GetMapping("/my")
    public String showMyReviews(Model model) {
        model.addAttribute("reviews", reviewRepository.findAll());
        return "my-reviews";
    }
}
