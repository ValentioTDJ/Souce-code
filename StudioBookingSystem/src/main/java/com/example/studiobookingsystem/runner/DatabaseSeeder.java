package com.example.studiobookingsystem.runner;

import com.example.studiobookingsystem.entity.*;
import com.example.studiobookingsystem.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired private PelangganRepository pelangganRepository;
    @Autowired private AdminRepository adminRepository;
    @Autowired private StudioRepository studioRepository;
    @Autowired private AlatMusikRepository alatMusikRepository;
    @Autowired private ReservasiRepository reservasiRepository;

    @Override
    public void run(String... args) throws Exception {

        // 1. Tambah User & Pelanggan (Sesuai DML: budi_gitar)
        if (!pelangganRepository.existsById("USR001")) {
            Pelanggan budi = new Pelanggan();
            budi.setUserID("USR001");
            budi.setUsername("budi_gitar");
            budi.setPassword("password123");
            budi.setNik("3201234567890001");
            budi.setDeposit(new BigDecimal("500000"));
            budi.setIsBlacklisted(false);
            pelangganRepository.save(budi);
            System.out.println("Data Pelanggan Berhasil Disimpan!");
        }

        // 2. Tambah Admin (Sesuai DML: admin_eko)
        if (!adminRepository.existsById("ADM001")) {
            Admin eko = new Admin();
            eko.setUserID("ADM001");
            eko.setUsername("admin_eko");
            eko.setPassword("adminoke123");
            eko.setEmployeeID("EMP-101");
            adminRepository.save(eko);
            System.out.println("Data Admin Berhasil Disimpan!");
        }

        // 3. Tambah Studio (Sesuai DML: Studio Rock)
        if (!studioRepository.existsById("STD-A")) {
            Studio rock = new Studio();
            rock.setStudioID("STD-A");
            rock.setNamaStudio("Studio Rock");
            rock.setHargaPerJam(new BigDecimal("150000"));
            rock.setStatusRuangan("Tersedia");
            studioRepository.save(rock);
            System.out.println("Data Studio Berhasil Disimpan!");
        }

        // 4. Tambah Alat Musik (Sesuai DML: Fender Stratocaster)
        if (!alatMusikRepository.existsById("GTR-01")) {
            Studio studioRock = studioRepository.findById("STD-A").get();

            AlatMusik gitar = new AlatMusik();
            gitar.setAlatID("GTR-01");
            gitar.setStudio(studioRock);
            gitar.setNamaAlat("Fender Stratocaster");
            gitar.setKondisi("Baik");
            gitar.setJadwalServis(LocalDate.of(2026, 6, 1));
            alatMusikRepository.save(gitar);
            System.out.println("Data Alat Musik Berhasil Disimpan!");
        }

        // 5. Membuat Reservasi (Sesuai DML: BKG-2026-001)
        if (!reservasiRepository.existsById("BKG-2026-001")) {
            Reservasi res = new Reservasi();
            res.setBookingID("BKG-2026-001");
            res.setPelanggan(pelangganRepository.findById("USR001").get());
            res.setAdmin(adminRepository.findById("ADM001").get());
            res.setStudio(studioRepository.findById("STD-A").get());
            res.setWaktuMulai(LocalDateTime.of(2026, 5, 10, 14, 0));
            res.setWaktuSelesai(LocalDateTime.of(2026, 5, 10, 16, 0));
            res.setStatusBooking("Confirmed");
            reservasiRepository.save(res);
            System.out.println("Data Reservasi Berhasil Disimpan!");
        }
    }
}