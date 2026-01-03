package com.example.stockphotogenerator.service;

import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.stereotype.Service;

@Service
public class ImageService {

    private final HuggingFaceImageClient imageClient;

    public ImageService(HuggingFaceImageClient imageClient) {
        this.imageClient = imageClient;
    }

    public byte[] generateImage(String prompt) {
        ImageResponse response = imageClient.call(
                new ImagePrompt(prompt)
        );

        return response.getResult().getOutput();
    }
}
