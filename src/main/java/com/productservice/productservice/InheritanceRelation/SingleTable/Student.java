package com.productservice.productservice.InheritanceRelation.SingleTable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity(name="st_student")
@DiscriminatorValue(value="2")
public class Student extends User {

    private String PSP;

}
