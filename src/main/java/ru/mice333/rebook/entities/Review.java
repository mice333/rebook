package ru.mice333.rebook.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "reviews")
@Data
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private String genre;
    private String imageUrl;
    private String dateStarted;
    private String dateFinished;
    private String bookType;
    private String quote;
    private String review;
    private int rating;

    @ManyToOne
    private User user;
}
