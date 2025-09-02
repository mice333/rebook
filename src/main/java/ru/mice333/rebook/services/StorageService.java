package ru.mice333.rebook.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.File;

@Slf4j
@Service
public class StorageService {

    private final S3Client s3Client;
    private final String bucketName;

    public StorageService(S3Client s3Client, @Value("${s3.bucket-name}") String bucketName) {
        this.s3Client = s3Client;
        this.bucketName = bucketName;
    }

    public String saveFileToBucket(File file, Long id) {

        log.info("Загрузка изображения в S3");
        s3Client.putObject(PutObjectRequest.builder()
                .bucket(bucketName)
                .key(file.getName())
                .build(), RequestBody.fromFile(file));
        log.info("Изображение успешно сохранено");
        log.info(file.getName());
        return "https://0bb1ce11-e878-46ee-93ed-6c7eb6bbe3ac.selstorage.ru/" + file.getName();
    }
}
