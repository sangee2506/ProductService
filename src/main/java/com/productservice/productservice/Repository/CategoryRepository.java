package com.productservice.productservice.Repository;

import com.productservice.productservice.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository("Category")
public interface CategoryRepository extends JpaRepository<Category, UUID> {
}
