package com.ecommerce.product_service.client;

import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class ImageServiceClient {

    private final DiscoveryClient discoveryClient;

    public void deleteImage(String imageId) {
        ServiceInstance imageServiceInstance = discoveryClient
                .getInstances("IMAGEN-SERVICE")
                .stream()
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "IMAGEN-SERVICE no está disponible"
                        )
                );

        RestClient.create()
                .delete()
                .uri(
                        imageServiceInstance.getUri()
                                + "/api/images/{imageId}",
                        imageId
                )
                .retrieve()
                .toBodilessEntity();
    }
}