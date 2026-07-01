package com.ecommerce.product_service.dto;
import com.ecommerce.product_service.model.ProductImage;
import java.util.List;

public record ProductResponseDTO(
        String id,
        String name,
        String description,
        String price,
        List<ProductImage> images

) {
}
