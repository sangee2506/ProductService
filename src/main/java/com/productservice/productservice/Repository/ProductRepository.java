package com.productservice.productservice.Repository;

import com.productservice.productservice.Model.Product;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository("Product")
public interface ProductRepository extends JpaRepository<Product, UUID> {

    @Override
    List<Product> findAll();

    @Override
    List<Product> findAllById(Iterable<UUID> uuids);

   // Write Query after find All by
    // we can write our  on query in context of function
    List<Product> findAllByTitleAndDescription(String title, String Description);

    // getting price object and then comparing its value to price paramter
    List<Product> findAllByPrice_ValueGreaterThan(double price);
    // price is not direct attribute its object of class so we are using _Value to access value attribute of that class
    List<Product> findAllByPrice_Value(double price);

    // writing our own query
    @Query(value = "select * from Product",nativeQuery = true)
    List<Product> findAllProducts();


}
