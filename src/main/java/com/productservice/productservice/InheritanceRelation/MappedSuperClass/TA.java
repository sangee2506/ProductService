package com.productservice.productservice.InheritanceRelation.MappedSuperClass;

import jakarta.persistence.Entity;

@Entity(name="ms_TA")
public class TA extends User{
    private String ta_Sessions;
}
