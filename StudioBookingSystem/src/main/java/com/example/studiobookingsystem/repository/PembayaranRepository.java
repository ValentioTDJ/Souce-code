package com.example.studiobookingsystem.repository;

import com.example.studiobookingsystem.entity.Pembayaran;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PembayaranRepository extends JpaRepository<Pembayaran, String> {
}