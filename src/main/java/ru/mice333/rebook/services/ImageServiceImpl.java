package ru.mice333.rebook.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class ImageServiceImpl implements ImageService {

    @Autowired
    private StorageService storageService;

    @Override
    public String getImage(MultipartFile file, Long id) {

        try {
            String fileName = file.getOriginalFilename();

            Path path = Paths.get("uploads/" + fileName);

            Files.createDirectories(path.getParent());
            return storageService.saveFileToBucket(Files.write(path, file.getBytes()).toFile(), id);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
