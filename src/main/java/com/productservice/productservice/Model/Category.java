package com.productservice.productservice.Model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Category extends BaseModel{


    //private long id;
    @Basic(fetch = FetchType.LAZY)
    @Column(nullable = false, unique = true)
    private String name;


    @OneToMany(fetch = jakarta.persistence.FetchType.EAGER, mappedBy = "category")
    private List<Product> products;
}
