package org.example.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class Employee {


    @Id
    private String id;


    private String name;
    private String role;
    private int age;
    private Date doj;
    private double salary;
    private boolean married;

    @OneToOne
    private Address address;


}
