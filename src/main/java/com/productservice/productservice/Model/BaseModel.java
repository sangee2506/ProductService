package com.productservice.productservice.Model;
//Class to store common functionalities

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import org.hibernate.annotations.GenericGenerator;

import java.util.UUID;

@MappedSuperclass
public class BaseModel {
    @Id
    //create generator with any name
    @GeneratedValue(generator = "uuidgenerator")
    //pass name and statergy to create id
    @GenericGenerator(name="uuidgenerator",strategy = "uuid2")
    @Column(name = "id",columnDefinition = "Binary(16)", unique = true, nullable = false, updatable = false)
    protected UUID id;
}
