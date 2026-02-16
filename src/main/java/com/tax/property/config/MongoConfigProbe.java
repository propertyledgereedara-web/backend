package com.tax.property.config;

import com.mongodb.client.MongoClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class MongoConfigProbe implements CommandLineRunner {

    private final Environment env;
    private final MongoClient mongoClient; // will fail to start if no MongoClient bean exists

    public MongoConfigProbe(Environment env, MongoClient mongoClient) {
        this.env = env;
        this.mongoClient = mongoClient;
    }

    @Override
    public void run(String... args) {
        System.out.println(">>> spring.data.mongodb.uri (env) = " + env.getProperty("spring.data.mongodb.uri"));

        // Prove which auto-config classes are present on the classpath (no compile-time dependency)
        String[] candidates = {
                "org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration",
                "org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration",
                "org.springframework.boot.autoconfigure.mongo.MongoProperties",
                "org.springframework.boot.autoconfigure.data.mongo.MongoProperties"
        };

        Arrays.stream(candidates).forEach(cn -> {
            try {
                Class.forName(cn);
                System.out.println(">>> CLASSPATH HAS: " + cn);
            } catch (ClassNotFoundException e) {
                System.out.println(">>> CLASSPATH MISSING: " + cn);
            }
        });

        System.out.println(">>> MongoClient bean type = " + mongoClient.getClass().getName());
    }
}
