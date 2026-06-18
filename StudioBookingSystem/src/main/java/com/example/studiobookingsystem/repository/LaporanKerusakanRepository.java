package com.example.studiobookingsystem.repository;

import com.example.studiobookingsystem.entity.LaporanKerusakan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LaporanKerusakanRepository extends JpaRepository<LaporanKerusakan, String> {
}