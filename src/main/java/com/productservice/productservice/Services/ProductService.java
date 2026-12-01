package com.productservice.productservice.Services;

import com.productservice.productservice.Exception.ProductNotFoundException;
import com.productservice.productservice.dtos.GenericProductDto;

import java.util.List;

public interface ProductService {

    public GenericProductDto getProductByID(long id) throws ProductNotFoundException;

    public List<GenericProductDto> getAllProducts();

    public GenericProductDto deleteProductByID(long id);

    public GenericProductDto createProduct(GenericProductDto genericProductDto);

    public GenericProductDto updateProductById(long id, GenericProductDto genericProductDto);

}
