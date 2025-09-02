package ru.mice333.rebook.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Data
public class ReviewDTO {

    private String title;
    private String author;
    private String genre;
    private MultipartFile image;
    private String dateStarted;
    private String dateFinished;
    private String bookType;
    private String quote;
    private String review;
    private int rating;
}
