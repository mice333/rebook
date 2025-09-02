package ru.mice333.rebook.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.mice333.rebook.entities.Review;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {


}


