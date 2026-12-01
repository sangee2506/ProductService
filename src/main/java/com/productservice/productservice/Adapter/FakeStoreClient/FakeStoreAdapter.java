package com.productservice.productservice.Adapter.FakeStoreClient;

import com.productservice.productservice.Exception.ProductNotFoundException;
import com.productservice.productservice.dtos.FakeStoreProductDtos;
import com.productservice.productservice.dtos.GenericProductDto;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Component
public class FakeStoreAdapter {


    
    private RestTemplateBuilder restTemplateBuilder;

    private String getProductURL="https://fakestoreapi.com/products/{id}";
    private String genericProductURL ="https://fakestoreapi.com/products";

    FakeStoreAdapter(RestTemplateBuilder restTemplateBuilder)
    {
        this.restTemplateBuilder = restTemplateBuilder;
    }

//    private static GenericProductDto convertToGenericProduct(FakeStoreProductDtos fakeStoreProductDtos)
//    {
//        GenericProductDto genericProductDto=new GenericProductDto();
//
//        genericProductDto.setId(fakeStoreProductDtos.getId());
//        genericProductDto.setImage(fakeStoreProductDtos.getImage());
//        genericProductDto.setCategory(fakeStoreProductDtos.getCategory());
//        genericProductDto.setDescription(fakeStoreProductDtos.getDescription());
//        genericProductDto.setPrice(fakeStoreProductDtos.getPrice());
//        genericProductDto.setTitle(fakeStoreProductDtos.getTitle());
//
//        return genericProductDto;
//    }
    public FakeStoreProductDtos getProductByID(long id) throws ProductNotFoundException {
        //calling rest APIs
        RestTemplate restTemplate = restTemplateBuilder.build();

        ResponseEntity<FakeStoreProductDtos> responseEntity= restTemplate.getForEntity(getProductURL, FakeStoreProductDtos.class,id);

        //convert fakestore Dto to generic dto
        // Generic Product DTO we will use for internal processing so even if
        // fakestore changes API we will not modify our logic we will only change fakestoreDTO

        FakeStoreProductDtos fakeStoreProductDtos=responseEntity.getBody();

        if(fakeStoreProductDtos==null)
        {
            throw new ProductNotFoundException("Product with id "+id+" not found");
        }
        return fakeStoreProductDtos;
       // GenericProductDto genericProductDto=convertToGenericProduct(fakeStoreProductDtos);
//
//        genericProductDto.setId(fakeStoreProductDtos.getId());
//        genericProductDto.setImage(fakeStoreProductDtos.getImage());
//        genericProductDto.setCategory(fakeStoreProductDtos.getCategory());
//        genericProductDto.setDescription(fakeStoreProductDtos.getDescription());
//        genericProductDto.setPrice(fakeStoreProductDtos.getPrice());


//        return genericProductDto;
    }

    public List<FakeStoreProductDtos> getAllProducts() {

        RestTemplate restTemplate = restTemplateBuilder.build();

        ResponseEntity<FakeStoreProductDtos[]> responseEntity= restTemplate.getForEntity(genericProductURL, FakeStoreProductDtos[].class);

        List<GenericProductDto> result=new ArrayList<>();

        List<FakeStoreProductDtos> fakeStoreProductDtos = List.of( responseEntity.getBody());
        return fakeStoreProductDtos;
//        for (  FakeStoreProductDtos fakeStoreProductDto : fakeStoreProductDtos) {
//
//            result.add(convertToGenericProduct(fakeStoreProductDto));
//
//
//        }
//
//
//        return result;

    }

    public FakeStoreProductDtos deleteProductByID(long id) {

        RestTemplate restTemplate = restTemplateBuilder.build();

//        ResponseEntity<FakeStoreProductDtos[]> responseEntity= restTemplate.getForEntity(genericProductURL, FakeStoreProductDtos[].class);
        // go to get for entity method and then copy code logic to hit the api to return the object of class while deleting
        RequestCallback requestCallback = restTemplate.acceptHeaderRequestCallback(FakeStoreProductDtos.class);
        ResponseExtractor<ResponseEntity<FakeStoreProductDtos>> responseExtractor = restTemplate.responseEntityExtractor(FakeStoreProductDtos.class);

        ResponseEntity<FakeStoreProductDtos> responseEntity=  restTemplate.execute(getProductURL, HttpMethod.DELETE, requestCallback, responseExtractor, id);
        return responseEntity.getBody();
        //return convertToGenericProduct(responseEntity.getBody());
    }


    public FakeStoreProductDtos createProduct(GenericProductDto genericProductDto) {

        RestTemplate restTemplate = restTemplateBuilder.build();

        ResponseEntity<FakeStoreProductDtos> responseEntity=
                restTemplate.postForEntity(genericProductURL, genericProductDto, FakeStoreProductDtos.class);
        return responseEntity.getBody();
        //        return convertToGenericProduct(responseEntity.getBody());
    }

    public FakeStoreProductDtos updateProductById(long id,GenericProductDto genericProductDto) {

        RestTemplate restTemplate = restTemplateBuilder.build();

        ResponseEntity<FakeStoreProductDtos> responseEntity=
                restTemplate.postForEntity(getProductURL, genericProductDto, FakeStoreProductDtos.class,id);
        //restTemplate.getForEntity(getProductURL, FakeStoreProductDtos.class,id);

        //convert fakestore Dto to generic dto
        // Generic Product DTO we will use for internal processing so even if
        // fakestore changes API we will not modify our logic we will only change fakestoreDTO

        FakeStoreProductDtos fakeStoreProductDtos=responseEntity.getBody();
        return fakeStoreProductDtos;
        //GenericProductDto genericProductDtoReturn=convertToGenericProduct(fakeStoreProductDtos);

        //return genericProductDtoReturn;
    }

}
