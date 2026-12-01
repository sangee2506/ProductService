package com.productservice.productservice.Services;

import com.productservice.productservice.dtos.GenericProductDto;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProductEventProducer {

    private final KafkaTemplate<String, GenericProductDto> kafkaTemplate;
    private static final String TOPIC = "product-events";

    public ProductEventProducer(KafkaTemplate<String, GenericProductDto> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishProductCreatedEvent(GenericProductDto genericProductDto) {
        System.out.println(String.format("Producing event to %s: %s", TOPIC, genericProductDto.getTitle()));
        kafkaTemplate.send(TOPIC, genericProductDto);
    }
}
