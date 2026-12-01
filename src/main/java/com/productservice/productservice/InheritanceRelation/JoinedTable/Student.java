package com.productservice.productservice.InheritanceRelation.JoinedTable;

import jakarta.persistence.Entity;

@Entity(name="jt_student")
public class Student extends User {

    private String PSP;

}
