package com.productservice.productservice.InheritanceRelation.MappedSuperClass;

import jakarta.persistence.Entity;

@Entity(name="ms_mentor")
public class Mentor extends User{

    private String MentorRating;
}
