package com.example.studiobookingsystem.repository;

import com.example.studiobookingsystem.entity.Pelanggan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PelangganRepository extends JpaRepository<Pelanggan, String> {
    // Spring akan otomatis membuatkan fungsi findById, save, delete, dll.
}