package com.productservice.productservice.InheritanceRelation.MappedSuperClass;

import jakarta.persistence.Entity;

@Entity(name="ms_student")
public class Student extends User{

    private String PSP;

}
