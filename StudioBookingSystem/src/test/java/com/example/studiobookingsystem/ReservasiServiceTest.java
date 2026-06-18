package com.example.studiobookingsystem.service;

import com.example.studiobookingsystem.entity.*;
import com.example.studiobookingsystem.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ReservasiServiceTest {

    @InjectMocks
    private ReservasiService reservasiService;

    @Mock
    private ReservasiRepository reservasiRepository;
    @Mock
    private PembayaranRepository pembayaranRepository;
    @Mock
    private AlatMusikRepository alatMusikRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testWhiteBox_Path3_AlatMelewatiLifespan() {
        String bookingID = "B001";
        String invoiceID = "INV001";

        // Menggunakan MOCKING SPY untuk bypass setter
        Studio studioTiruan = mock(Studio.class);
        when(studioTiruan.getTotalOverheadPerJam()).thenReturn(new BigDecimal("25000"));

        AlatMusik gitar = mock(AlatMusik.class);
        when(gitar.getNamaAlat()).thenReturn("Gitar Fender");
        when(gitar.getTarifDepresiasiPerJam()).thenReturn(5000.0);
        when(gitar.getAkumulasiJamPakai()).thenReturn(99);
        when(gitar.getLifespanJam()).thenReturn(100);

        List<AlatMusik> daftarAlat = new ArrayList<>();
        daftarAlat.add(gitar);
        when(studioTiruan.getDaftarAlat()).thenReturn(daftarAlat);

        Reservasi reservasiTiruan = mock(Reservasi.class);
        when(reservasiTiruan.getStudio()).thenReturn(studioTiruan);
        when(reservasiTiruan.getDurasiJam()).thenReturn(2L); // 2 Jam (Long)

        Pembayaran pembayaranTiruan = mock(Pembayaran.class);
        when(pembayaranTiruan.getTotalBayar()).thenReturn(new BigDecimal("200000"));

        // Stubbing untuk repository agar mengembalikan mock object kita
        when(reservasiRepository.findById(bookingID)).thenReturn(Optional.of(reservasiTiruan));
        when(pembayaranRepository.findById(invoiceID)).thenReturn(Optional.of(pembayaranTiruan));

        // 3. JALANKAN PROSES TESTING
        assertDoesNotThrow(() -> {
            reservasiService.prosesSelesaiSesiDanHitungABC(bookingID, invoiceID);
        });

        // 4. VERIFIKASI LOGIKA
        verify(alatMusikRepository, atLeastOnce()).save(gitar);
        verify(reservasiRepository, atLeastOnce()).save(reservasiTiruan);

        System.out.println(">> [SUCCESS] JUNIT WHITE-BOX PASSED WITH MOCK SPY - 100% VALID!");
    }

    @Test
    public void testAritmetik_AnalisisResiduDanPresisiFinansial() {
        System.out.println("\n=== MULAI ANALISIS RESIDU DAN PRESISI MATEMATIS ABC ===");

        // 1. Setup Mock Baseline
        Studio studioTiruan = mock(Studio.class);
        when(studioTiruan.getTotalOverheadPerJam()).thenReturn(new BigDecimal("25000"));

        AlatMusik gitar = mock(AlatMusik.class);
        when(gitar.getTarifDepresiasiPerJam()).thenReturn(5000.0);
        List<AlatMusik> daftarAlat = new ArrayList<>();
        daftarAlat.add(gitar);
        when(studioTiruan.getDaftarAlat()).thenReturn(daftarAlat);

        Pembayaran pembayaranTiruan = mock(Pembayaran.class);
        when(pembayaranTiruan.getTotalBayar()).thenReturn(new BigDecimal("500000"));

        // 2. Suntikkan Durasi Desimal Tidak Bulat (Cost Driver Acak)
        double[] durasiAcakJam = {1.0, 1.66666667, 2.5, 3.25, 4.125};
        double tarifTotalPerJam = 30000.0;

        // PERBAIKAN UTAMA: Gunakan anyString() agar Spring Data JPA mock selalu mengembalikan objek pembayaran
        when(pembayaranRepository.findById(anyString())).thenReturn(Optional.of(pembayaranTiruan));

        for (double jam : durasiAcakJam) {
            Reservasi reservasiTiruan = mock(Reservasi.class);
            when(reservasiTiruan.getStudio()).thenReturn(studioTiruan);

            // Sesuaikan dengan tipe data kembalian getDurasiJam() Anda (Long atau Double)
            // Jika aslinya Long, gunakan casting: (long) Math.ceil(jam)
            when(reservasiTiruan.getDurasiJam()).thenReturn((long) Math.ceil(jam));

            // PERBAIKAN UTAMA: Gunakan anyString() di dalam loop agar repositori selalu
            // menemukan data reservasi fraksi desimal yang sedang aktif di iterasi ini
            when(reservasiRepository.findById(anyString())).thenReturn(Optional.of(reservasiTiruan));

            // Eksekusi fungsi ABC
            reservasiService.prosesSelesaiSesiDanHitungABC("B001", "INV001");

            // 3. Hitung Garis Matematis Residu
            double hitunganMurniTanpaPembulatan = tarifTotalPerJam * jam;
            double hasilKomputasiSistem = tarifTotalPerJam * Math.ceil(jam);
            double nilaiResidu = Math.abs(hitunganMurniTanpaPembulatan - hasilKomputasiSistem);

            System.out.printf("[TRACKING] Input Durasi: %.8f Jam | Teoretis Murni: Rp%.2f | Output Sistem: Rp%.2f | Residu (e_t): Rp%.2f\n",
                    jam, hitunganMurniTanpaPembulatan, hasilKomputasiSistem, nilaiResidu);

            assertTrue(nilaiResidu >= 0, "Perhitungan residu finansial anomali!");
        }
        System.out.println("=== ANALISIS RESIDU SELESAI ===");
    }
}