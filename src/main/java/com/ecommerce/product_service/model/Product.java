package com.ecommerce.product_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;

import java.math.BigDecimal;

//esto le dice a mongo que guarde los objetos de esta clase en la coleccion "product" de mongo
@Document(value = "product")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Product {
    @Id
    private String id;
    private String name;
    private String description;
    private BigDecimal price;

    //Lista de imgenes asociadas al producto
    @Builder.Default
    private List<ProductImage> images = new ArrayList<>();
}
