package com.ecommerce.product_service.service.impl;

import com.ecommerce.product_service.dto.ProductRequestDTO;
import com.ecommerce.product_service.dto.ProductResponseDTO;
import com.ecommerce.product_service.exception.ResourceNotFoundException;
import com.ecommerce.product_service.mapper.ProductMapper;
import com.ecommerce.product_service.model.Product;
import com.ecommerce.product_service.repository.ProductRepository;
import com.ecommerce.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.ecommerce.product_service.client.ImageServiceClient;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl  implements ProductService {

    //inyectamos el repositorio y el mapper
    private final ProductRepository repository;
    private final ProductMapper mapper;

    //inyectamos el cliente de imagenes
    private final ImageServiceClient imageServiceClient;

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {

        // Convertir DTO a Model
        Product product = mapper.toProduct(requestDTO);

        // Guardar en Mongo (genera ID)
        Product savedProduct = repository.save(product);
        log.info("Producto creado: ", savedProduct.getName());

        // Convertir Model a DTO (con ID)
        return mapper.toProductResponseDTO(savedProduct);
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        return repository.findAll()
                .stream()
                .map(mapper::toProductResponseDTO)
                .toList();
    }

    @Override
    public ProductResponseDTO getProductById(String id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto","id", id));
        return mapper.toProductResponseDTO(product);
    }

    @Override
    public ProductResponseDTO updateProduct(String id, ProductRequestDTO productRequestDTO) {
        // Busca producto existente
        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto","id", id));

        // Actualizar con datos del DTO
        mapper.updateProductFromRequest(productRequestDTO, product);
        // Guardar cambios
        Product updatedProduct = repository.save(product);
        log.info("Producto actualizado con ID: {}", updatedProduct.getName());

        // Devolver como DTO
        return mapper.toProductResponseDTO(updatedProduct);
    }

    @Override
    public void deleteProduct(String id) {
        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Producto", "id", id)
                );

        if (product.getImages() != null) {
            product.getImages().forEach(image ->
                    imageServiceClient.deleteImage(image.getImageId())
            );
        }

        repository.delete(product);

        log.info("Producto eliminado con ID: {}", id);
    }


}
