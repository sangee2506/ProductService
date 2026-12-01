package com.productservice.productservice.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Product extends BaseModel{

    //private long id;
    private String title;
    private String description;
    //private int price;
    private String image;
    @OneToOne(cascade = jakarta.persistence.CascadeType.PERSIST, optional = false)
    @JoinColumn(nullable = false, unique = true)
    private Price price;
    @ManyToOne
    private Category category;

}
