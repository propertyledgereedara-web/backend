package com.tax.property.property.repository;

import com.tax.property.property.model.Property;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface PropertyRepository extends MongoRepository<Property, String> {

    List<Property> findAllByUserIdOrderByCreatedAtDesc(String userId);

    Optional<Property> findByIdAndUserId(String id, String userId);

    long countByUserId(String userId);
}
