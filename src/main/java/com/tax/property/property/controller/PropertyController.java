package com.tax.property.property.controller;

import com.tax.property.common.RequestUser;
import com.tax.property.property.dto.PropertyCreateRequest;
import com.tax.property.property.dto.PropertyResponse;
import com.tax.property.property.dto.PropertyUpdateRequest;
import com.tax.property.property.service.PropertyService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyService propertyService;
    private final RequestUser requestUser;

    public PropertyController(PropertyService propertyService, RequestUser requestUser) {
        this.propertyService = propertyService;
        this.requestUser = requestUser;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PropertyResponse create(@Valid @RequestBody PropertyCreateRequest req,
                                   HttpServletRequest httpReq) {
        String userId = requestUser.requireUserId(httpReq);
        return propertyService.create(userId, req);
    }

    @GetMapping
    public List<PropertyResponse> list(HttpServletRequest httpReq) {
        String userId = requestUser.requireUserId(httpReq);
        return propertyService.list(userId);
    }

    @GetMapping("/{id}")
    public PropertyResponse get(@PathVariable String id, HttpServletRequest httpReq) {
        String userId = requestUser.requireUserId(httpReq);
        return propertyService.get(userId, id);
    }

    @PutMapping("/{id}")
    public PropertyResponse update(@PathVariable String id,
                                   @Valid @RequestBody PropertyUpdateRequest req,
                                   HttpServletRequest httpReq) {
        String userId = requestUser.requireUserId(httpReq);
        return propertyService.update(userId, id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id, HttpServletRequest httpReq) {
        String userId = requestUser.requireUserId(httpReq);
        propertyService.delete(userId, id);
    }
}
