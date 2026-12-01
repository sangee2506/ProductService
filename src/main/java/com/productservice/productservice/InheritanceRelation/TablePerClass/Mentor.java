package com.productservice.productservice.InheritanceRelation.TablePerClass;

import jakarta.persistence.Entity;

@Entity(name="tpc_mentor")
public class Mentor extends User {

    private String MentorRating;
}
