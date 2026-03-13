package com.haftu.jwt_auth.dto;

import com.haftu.jwt_auth.model.Product;

public record UpdateResult(Product product, boolean exists) {}
