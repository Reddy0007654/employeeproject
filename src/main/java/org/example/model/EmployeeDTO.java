package org.example.model;

import lombok.Data;

import java.util.Date;

@Data
public class EmployeeDTO {

    private String id;
    private String name;
    private String role;
    private int age;
    private Date doj;
    private double salary;
    private boolean married;
    private boolean active=true;
    private AddressDTO address;


}
