package com.example.studiobookingsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "Manajer")
@PrimaryKeyJoinColumn(name = "userID")
@Data
@EqualsAndHashCode(callSuper = true)
public class Manajer extends User {
    // Manajer hanya mewarisi field dari User tanpa field tambahan sesuai DDL
}