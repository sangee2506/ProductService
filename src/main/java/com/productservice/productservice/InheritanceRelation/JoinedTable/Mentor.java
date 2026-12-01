package com.productservice.productservice.InheritanceRelation.JoinedTable;

import jakarta.persistence.Entity;

@Entity(name="jt_mentor")
public class Mentor extends User {

    private String MentorRating;
}
