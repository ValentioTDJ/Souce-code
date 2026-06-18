package com.example.studiobookingsystem.repository;

import com.example.studiobookingsystem.entity.Reservasi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReservasiRepository extends JpaRepository<Reservasi, String> {

    // Custom query untuk melihat jadwal reservasi (Mirip JOIN di SQL Anda)
    @Query("SELECT r.bookingID, r.pelanggan.username, r.studio.namaStudio, r.waktuMulai, r.waktuSelesai FROM Reservasi r")
    List<Object[]> findJadwalSummary();
}