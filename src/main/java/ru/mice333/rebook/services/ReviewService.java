package ru.mice333.rebook.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.mice333.rebook.dto.ReviewDTO;
import ru.mice333.rebook.entities.Review;
import ru.mice333.rebook.repositories.ReviewRepository;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    public Review createReview(ReviewDTO reviewDTO, String imageUrl) {
        Review review = new Review();
        review.setTitle(reviewDTO.getTitle());
        review.setAuthor(reviewDTO.getAuthor());
        review.setGenre(reviewDTO.getGenre());
        review.setImageUrl(imageUrl);
        review.setDateStarted(reviewDTO.getDateStarted());
        review.setDateFinished(reviewDTO.getDateFinished());
        review.setQuote(reviewDTO.getQuote());
        review.setReview(reviewDTO.getReview());
        review.setRating(reviewDTO.getRating());

        return reviewRepository.save(review);
    }

}
