package com.productservice.productservice.InheritanceRelation.SingleTable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity(name="st_TA")
@DiscriminatorValue(value="1")
public class TA extends User {
    private String ta_Sessions;
}
