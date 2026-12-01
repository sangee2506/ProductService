package com.productservice.productservice.InheritanceRelation.TablePerClass;

import jakarta.persistence.Entity;

@Entity(name="tpc_student")
public class Student extends User {

    private String PSP;

}
