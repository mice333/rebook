package ru.mice333.rebook.services;

import org.springframework.web.multipart.MultipartFile;

public interface ImageService {
    String getImage(MultipartFile file, Long id);
}
