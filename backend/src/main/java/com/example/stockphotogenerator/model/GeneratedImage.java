package com.example.stockphotogenerator.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "images")
public class GeneratedImage {

    @Id
    private String id;

    private String prompt;
    private String imagePath;
    private LocalDateTime createdAt;

    public GeneratedImage() {
        this.createdAt = LocalDateTime.now();
    }

    public GeneratedImage(String prompt, String imagePath) {
        this.prompt = prompt;
        this.imagePath = imagePath;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getPrompt() {
        return prompt;
    }

    public String getImagePath() {
        return imagePath;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
