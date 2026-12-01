package com.productservice.productservice.Services;

import com.productservice.productservice.dtos.GenericProductDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ProductEventConsumer {

    @KafkaListener(topics = "product-events", groupId = "product-service-group")
    public void consumeProductEvent(GenericProductDto genericProductDto) {
        System.out.println(String.format("Consumed Product Event! Product Created: ID=%d, Title=%s, Price=%s",
                genericProductDto.getId(),
                genericProductDto.getTitle(),
                genericProductDto.getPrice()));
    }
}
