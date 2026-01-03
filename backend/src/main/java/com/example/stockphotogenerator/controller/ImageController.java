package com.example.stockphotogenerator.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.stockphotogenerator.model.GeneratedImage;
import com.example.stockphotogenerator.repository.ImageRepository;
import com.example.stockphotogenerator.service.ImageService;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/images")
@CrossOrigin(origins = "http://localhost:3000")
public class ImageController {

    private final ImageService imageService;
    private final ImageRepository repository;

    public ImageController(ImageService imageService, ImageRepository repository) {
        this.imageService = imageService;
        this.repository = repository;
    }

    @PostMapping("/generate")
    public ResponseEntity<byte[]> generateImage(@RequestBody Map<String, String> body) throws Exception {
        String prompt = body.get("prompt");

        byte[] imageBytes = imageService.generateImage(prompt);

        // Save image locally
        String fileName = UUID.randomUUID() + ".png";
        Path path = Path.of("generated-images", fileName);
        Files.createDirectories(path.getParent());
        Files.write(path, imageBytes);

        // Save metadata to MongoDB
        GeneratedImage image = new GeneratedImage(prompt, path.toString());
        repository.save(image);

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(imageBytes);
    }

    @GetMapping
    public List<GeneratedImage> getAllImages() {
        return repository.findAll();
    }
}
