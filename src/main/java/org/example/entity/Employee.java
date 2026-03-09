package org.example.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Employee {


    @Id
    private String id;


    private String name;
    private String role;
    private int age;
    private String doj;
    private double salary;
    private boolean married;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;


}
