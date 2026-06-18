package com.example.studiobookingsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "Admin")
@PrimaryKeyJoinColumn(name = "userID")
@Data
@EqualsAndHashCode(callSuper = true)
public class Admin extends User {

    @Column(name = "employeeID", unique = true, nullable = false, length = 50)
    private String employeeID;
}