package com.productservice.productservice.Controller;

import com.productservice.productservice.Exception.ProductNotFoundException;
import com.productservice.productservice.Services.ProductService;
import com.productservice.productservice.dtos.GenericProductDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products") // Common prefix for all apis of this class
public class ProductController {

    private ProductService productService;

    //constructor injection
@Autowired
    ProductController(@Qualifier("fakeStoreProductService") ProductService productService)
    {
        this.productService = productService;
    }

    //localhost:8080/products/123
    @GetMapping("/{id}")
    public GenericProductDto getProductById(@PathVariable("id") long id) throws ProductNotFoundException {

        //call the fakestore product service method
        return     productService.getProductByID(id);   //    "Product with ID"+id;

    }

    public void getProductByName(String name) {}

    @DeleteMapping("/{id}")
    public GenericProductDto deleteProduct(@PathVariable("id") int id) {

    return productService.deleteProductByID(id);
    }

    @GetMapping
    public List<GenericProductDto> getAllProducts() {

    return productService.getAllProducts();
    }
   @PostMapping
    public GenericProductDto createProduct(@RequestBody GenericProductDto genericProductDto) {


    return productService.createProduct(genericProductDto);

   }
    @PutMapping("/{id}")
    public GenericProductDto updateProduct(@PathVariable("id") long id,@RequestBody GenericProductDto genericProductDto) {

        return productService.updateProductById(id, genericProductDto);



    }

//    @ExceptionHandler(ProductNotFoundException.class)
//    private ResponseEntity<ExceptionDto> handleProductNotFoundException(ProductNotFoundException productNotFoundException) {
//    ExceptionDto exceptionDto=new ExceptionDto();
//
//    exceptionDto.setMessage(productNotFoundException.getMessage());
//    exceptionDto.setHttpStatus(HttpStatus.NOT_FOUND);
//
////    System.out.println(productNotFoundException.getMessage());
//
//        return new ResponseEntity<>(
//                exceptionDto,
//                HttpStatus.NOT_FOUND
//
//        //productNotFoundException.getMessage()
//                );
//                //exceptionDto;
//                //exceptionDto;
//
//    }


}
