package com.example.stockphotogenerator.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.stockphotogenerator.model.GeneratedImage;

public interface ImageRepository extends MongoRepository<GeneratedImage, String> {
}
