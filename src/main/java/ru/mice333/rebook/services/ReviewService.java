package ru.mice333.rebook.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mice333.rebook.dto.ReviewDTO;
import ru.mice333.rebook.entities.Review;
import ru.mice333.rebook.repositories.ReviewRepository;
import ru.mice333.rebook.repositories.UserRepository;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ImageServiceImpl imageService;
    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;

    public Review createReview(ReviewDTO reviewDTO, String user) {
        Review review = new Review();
        review.setTitle(reviewDTO.getTitle());
        review.setAuthor(reviewDTO.getAuthor());
        review.setGenre(reviewDTO.getGenre());
        review.setImageUrl(imageService.getImage(reviewDTO.getImage()));
        review.setDateStarted(reviewDTO.getDateStarted());
        review.setDateFinished(reviewDTO.getDateFinished());
        review.setQuote(reviewDTO.getQuote());
        review.setReview(reviewDTO.getReview());
        review.setRating(reviewDTO.getRating());
        review.setUser(userRepository.findByUsername(user).orElse(null));

        return reviewRepository.save(review);
    }

    public Review editReview(Long id, ReviewDTO reviewDTO) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("review not found"));
        if (!reviewDTO.getTitle().equals(review.getTitle())) {
            review.setTitle(reviewDTO.getTitle());
        }
        if (!reviewDTO.getAuthor().equals(review.getAuthor())) {
            review.setAuthor(reviewDTO.getAuthor());
        }
        if (!reviewDTO.getGenre().equals(review.getGenre())) {
            review.setGenre(reviewDTO.getGenre());
        }
        if (!reviewDTO.getImage().isEmpty()) {
            review.setImageUrl(imageService.getImage(reviewDTO.getImage()));
        }
        if (!reviewDTO.getDateStarted().equals(review.getDateStarted())) {
            review.setDateStarted(reviewDTO.getDateStarted());
        }
        if (!reviewDTO.getDateFinished().equals(review.getDateFinished())) {
            review.setDateFinished(reviewDTO.getDateFinished());
        }
        if (!reviewDTO.getBookType().equals(review.getBookType())) {
            review.setBookType(reviewDTO.getBookType());
        }
        if (!reviewDTO.getQuote().equals(review.getQuote())) {
            review.setQuote(reviewDTO.getQuote());
        }
        if (!reviewDTO.getReview().equals(review.getReview())) {
            review.setReview(reviewDTO.getReview());
        }
        if (reviewDTO.getRating() != review.getRating()) {
            review.setRating(reviewDTO.getRating());
        }

        return reviewRepository.save(review);
    }
}
