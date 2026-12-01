package com.productservice.productservice.InheritanceRelation.SingleTable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity(name="st_mentor")
@DiscriminatorValue(value="3")
public class Mentor extends User {

    private String MentorRating;
}
