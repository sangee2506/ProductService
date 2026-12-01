package com.productservice.productservice.InheritanceRelation.JoinedTable;

import jakarta.persistence.Entity;

@Entity(name="jt_TA")
public class TA extends User {
    private String ta_Sessions;
}
