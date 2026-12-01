package com.productservice.productservice.Services;

import com.productservice.productservice.Adapter.FakeStoreClient.FakeStoreAdapter;
import com.productservice.productservice.Exception.ProductNotFoundException;
import com.productservice.productservice.Repository.CategoryRepository;
import com.productservice.productservice.dtos.FakeStoreProductDtos;
import com.productservice.productservice.dtos.GenericProductDto;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service("fakeStoreProductService")
public class FakeStoreProductService implements ProductService{


    private FakeStoreAdapter fakeStoreAdapter;
    private final ProductEventProducer productEventProducer;

    FakeStoreProductService(FakeStoreAdapter fakeStoreAdapter, ProductEventProducer productEventProducer)
    {
        this.fakeStoreAdapter = fakeStoreAdapter;
        this.productEventProducer = productEventProducer;
    }

    private static GenericProductDto convertToGenericProduct(FakeStoreProductDtos fakeStoreProductDtos)
    {
        GenericProductDto genericProductDto=new GenericProductDto();
        genericProductDto.setId(fakeStoreProductDtos.getId());
        genericProductDto.setImage(fakeStoreProductDtos.getImage());
        genericProductDto.setCategory(fakeStoreProductDtos.getCategory());
        genericProductDto.setDescription(fakeStoreProductDtos.getDescription());
        genericProductDto.setPrice(fakeStoreProductDtos.getPrice());
        genericProductDto.setTitle(fakeStoreProductDtos.getTitle());

        return genericProductDto;
    }
    @Override
    public GenericProductDto getProductByID(long id) throws ProductNotFoundException {
        return  convertToGenericProduct( fakeStoreAdapter.getProductByID(id));
    }

    @Override
    public List<GenericProductDto> getAllProducts() {

        List<GenericProductDto> result=new ArrayList<>();

        List<FakeStoreProductDtos> fakeStoreProductDtos= fakeStoreAdapter.getAllProducts();
        for (  FakeStoreProductDtos fakeStoreProductDto : fakeStoreProductDtos) {

            result.add(convertToGenericProduct(fakeStoreProductDto));


        }


        return result;

    }

    @Override
    public GenericProductDto deleteProductByID(long id) {

        return convertToGenericProduct(fakeStoreAdapter.deleteProductByID(id));
    }

    @Override
    public GenericProductDto createProduct(GenericProductDto genericProductDto) {

        GenericProductDto createdProduct = convertToGenericProduct(fakeStoreAdapter.createProduct(genericProductDto));
        
        // Publish event to Kafka
        productEventProducer.publishProductCreatedEvent(createdProduct);
        
        return createdProduct;
    }

    @Override
    public GenericProductDto updateProductById(long id,GenericProductDto genericProductDto) {

        return convertToGenericProduct( fakeStoreAdapter.updateProductById(id,genericProductDto)  );

//        RestTemplate restTemplate = restTemplateBuilder.build();
//
//        ResponseEntity<FakeStoreProductDtos> responseEntity=
//                restTemplate.postForEntity(getProductURL, genericProductDto, FakeStoreProductDtos.class,id);
//                //restTemplate.getForEntity(getProductURL, FakeStoreProductDtos.class,id);
//
//        //convert fakestore Dto to generic dto
//        // Generic Product DTO we will use for internal processing so even if
//        // fakestore changes API we will not modify our logic we will only change fakestoreDTO
//
//        FakeStoreProductDtos fakeStoreProductDtos=responseEntity.getBody();
//        GenericProductDto genericProductDtoReturn=convertToGenericProduct(fakeStoreProductDtos);
//
//        return genericProductDtoReturn;
    }
}
