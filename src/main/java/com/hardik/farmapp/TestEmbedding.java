package com.hardik.farmapp;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class TestEmbedding {

    @Autowired
    private EmbeddingModel embeddingModel;

    @Autowired
    private Environment environment;

    @PostConstruct
    public void init() {

        System.out.println("================================");
        System.out.println("Embedding Bean : " + embeddingModel.getClass().getName());
        System.out.println("Embedding Model Property : "
                + environment.getProperty("spring.ai.google.genai.embedding.options.model"));
        System.out.println("================================");
    }
}
