package com.ecommerce.product_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import com.ecommerce.product_service.model.ProductImage;
import java.util.List;

public record ProductRequestDTO(
        @NotBlank(message = "Name is required")
        String name,

        String description,
        @NotNull(message = "Price is required")
        @Positive(message = "Price must be more than zero")
        String price,

        List<ProductImage> images

) {
}
