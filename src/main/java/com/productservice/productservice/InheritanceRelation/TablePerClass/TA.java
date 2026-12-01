package com.productservice.productservice.InheritanceRelation.TablePerClass;

import jakarta.persistence.Entity;

@Entity(name="tpc_TA")
public class TA extends User {
    private String ta_Sessions;
}
