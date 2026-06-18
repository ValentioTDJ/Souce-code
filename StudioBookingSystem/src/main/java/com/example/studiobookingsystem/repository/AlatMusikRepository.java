package com.example.studiobookingsystem.repository;

import com.example.studiobookingsystem.entity.AlatMusik;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AlatMusikRepository extends JpaRepository<AlatMusik, String> {
    // Mencari alat musik berdasarkan ID Studio
    List<AlatMusik> findByStudio_StudioID(String studioID);
}