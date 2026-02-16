package com.tax.property.property.service;

import com.tax.property.auth.model.User;
import com.tax.property.auth.repository.UserRepository;
import com.tax.property.property.dto.PropertyCreateRequest;
import com.tax.property.property.dto.PropertyResponse;
import com.tax.property.property.dto.PropertyUpdateRequest;
import com.tax.property.property.model.Property;
import com.tax.property.property.repository.PropertyRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    public PropertyService(PropertyRepository propertyRepository, UserRepository userRepository) {
        this.propertyRepository = propertyRepository;
        this.userRepository = userRepository;
    }

    public PropertyResponse create(String userId, PropertyCreateRequest req) {
        // MVP monetisation gate: FREE users can have 1 property
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        boolean isFree = "FREE".equalsIgnoreCase(user.getSubscriptionTier());
        if (isFree) {
            long count = propertyRepository.countByUserId(userId);
            if (count >= 1) {
                throw new IllegalArgumentException("FREE plan allows 1 property. Upgrade to add more.");
            }
        }

        if (req.ownershipPercentage() <= 0 || req.ownershipPercentage() > 100) {
            throw new IllegalArgumentException("ownershipPercentage must be between 0 and 100");
        }

        Property p = Property.builder()
                .userId(userId)
                .address(req.address().trim())
                .purchaseDate(req.purchaseDate())
                .purchasePrice(req.purchasePrice())
                .ownershipPercentage(req.ownershipPercentage())
                .createdAt(Instant.now())
                .build();

        p = propertyRepository.save(p);
        return toResponse(p);
    }

    public List<PropertyResponse> list(String userId) {
        return propertyRepository.findAllByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public PropertyResponse get(String userId, String propertyId) {
        Property p = propertyRepository.findByIdAndUserId(propertyId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Property not found"));
        return toResponse(p);
    }

    public PropertyResponse update(String userId, String propertyId, PropertyUpdateRequest req) {
        if (req.ownershipPercentage() <= 0 || req.ownershipPercentage() > 100) {
            throw new IllegalArgumentException("ownershipPercentage must be between 0 and 100");
        }

        Property p = propertyRepository.findByIdAndUserId(propertyId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Property not found"));

        p.setAddress(req.address().trim());
        p.setPurchaseDate(req.purchaseDate());
        p.setPurchasePrice(req.purchasePrice());
        p.setOwnershipPercentage(req.ownershipPercentage());

        p = propertyRepository.save(p);
        return toResponse(p);
    }

    public void delete(String userId, String propertyId) {
        Property p = propertyRepository.findByIdAndUserId(propertyId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Property not found"));
        propertyRepository.delete(p);
    }

    private PropertyResponse toResponse(Property p) {
        return new PropertyResponse(
                p.getId(),
                p.getAddress(),
                p.getPurchaseDate(),
                p.getPurchasePrice(),
                p.getOwnershipPercentage(),
                p.getCreatedAt()
        );
    }
}
