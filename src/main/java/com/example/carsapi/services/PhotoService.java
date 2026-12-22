package com.example.carsapi.services;

import com.example.carsapi.exceptions.InvalidPhotoException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.UUID;

@Service
public class PhotoService
{
    private static final long MAX_SIZE = 5 * 1024 * 1024;
    private static final Logger log = LoggerFactory.getLogger(PhotoService.class);
    private static final Map<String, String> TYPES = Map.of(
            "image/jpeg", "jpg",
            "image/png", "png",
            "image/webp", "webp");

    private final Path dir = Paths.get("photos");

    public String save(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return null;
        }
        if (file.getSize() > MAX_SIZE) {
            throw new InvalidPhotoException("Photo must not exceed 5 MB");
        }
        String extension = TYPES.get(file.getContentType());
        if (extension == null) {
            throw new InvalidPhotoException("Photo must be a JPEG, PNG or WebP image");
        }
        String name = UUID.randomUUID() + "." + extension;
        try (InputStream in = file.getInputStream()) {
            Files.createDirectories(dir);
            Files.copy(in, dir.resolve(name));
        } catch (IOException e) {
            throw new IllegalStateException("Failed to save the photo", e);
        }
        return name;
    }

    public void delete(String name)
    {
        if (name == null) {
            return;
        }
        try {
            Files.deleteIfExists(dir.resolve(name));
        } catch (IOException e) {
            log.warn("Failed to delete photo {}: {}", name, e.getMessage());
        }
    }
}

