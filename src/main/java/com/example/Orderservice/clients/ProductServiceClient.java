package com.example.Orderservice.clients;

import com.example.Orderservice.dto.ProductDTO;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductServiceClient {

//    private final RestTemplateBuilder restTemplateBuilder;
//
//    public ProductServiceClient(RestTemplateBuilder restTemplateBuilder){
//        this.restTemplateBuilder = restTemplateBuilder;
//    }

    private final RestTemplate restTemplate;

    public ProductServiceClient(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    public ProductDTO getProductById(Long productId){
//        RestTemplate restTemplate = restTemplateBuilder.build();
//        //not the best way > Service Discovery > Netflix Eureka
//        String url = "http://localhost:9090/api/products/"+productId;
        String url = "http://ECOMMERCESPRING/api/products/"+productId;
        ResponseEntity<ProductDTO> response = restTemplate.getForEntity(url,ProductDTO.class);
        return response.getBody();
    }
}
