package com.example.studiobookingsystem.service;

import com.example.studiobookingsystem.entity.Reservasi;
import com.example.studiobookingsystem.entity.Pembayaran;
import com.example.studiobookingsystem.entity.AlatMusik;
import com.example.studiobookingsystem.entity.Studio;
import com.example.studiobookingsystem.repository.ReservasiRepository;
import com.example.studiobookingsystem.repository.PembayaranRepository;
import com.example.studiobookingsystem.repository.AlatMusikRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ReservasiService {

    @Autowired
    private ReservasiRepository reservasiRepository;

    @Autowired
    private PembayaranRepository pembayaranRepository;

    @Autowired
    private AlatMusikRepository alatMusikRepository;

    public List<Object[]> getJadwalHarian() {
        return reservasiRepository.findJadwalSummary();
    }

    // NODE 1: Ambil data awal & kalkulasi biaya overhead tetap
    @Transactional
    public void tambahDenda(String invoiceID, BigDecimal jumlahDenda) {
        Pembayaran pembayaran = pembayaranRepository.findById(invoiceID)
                .orElseThrow(() -> new RuntimeException("Invoice tidak ditemukan!"));

        pembayaran.setDenda(pembayaran.getDenda().add(jumlahDenda));
        pembayaran.setTotalBayar(pembayaran.getTotalBayar().add(jumlahDenda));

        pembayaranRepository.save(pembayaran);
    }

    @Transactional
    public void hapusReservasi(String bookingID) {
        reservasiRepository.deleteById(bookingID);
    }

    // --- TAMBAHAN UNTUK FASE 2: EKSEKUSI ALGORITMA ABC & DEPRESIASI REAL-TIME ---

    @Transactional
    public void prosesSelesaiSesiDanHitungABC(String bookingID, String invoiceID) {
        // 1. Ambil data reservasi dan pembayaran terkait
        Reservasi reservasi = reservasiRepository.findById(bookingID)
                .orElseThrow(() -> new RuntimeException("Data reservasi tidak ditemukan!"));
        Pembayaran pembayaran = pembayaranRepository.findById(invoiceID)
                .orElseThrow(() -> new RuntimeException("Data pembayaran tidak ditemukan!"));

        Studio studio = reservasi.getStudio();
        long durasiJam = reservasi.getDurasiJam();
        BigDecimal durasiBigDecimal = BigDecimal.valueOf(durasiJam);

        // 2. Hitung Total Beban Overhead (Listrik + Biaya Tetap) menggunakan formula ABC
        BigDecimal tarifOverheadPerJam = studio.getTotalOverheadPerJam();
        BigDecimal totalBebanOverhead = tarifOverheadPerJam.multiply(durasiBigDecimal);

        // 3. Hitung Total Beban Depresiasi Alat Musik secara real-time berdasarkan durasi pemakaian
        double akumulasiDepresiasiAlat = 0.0;
        List<AlatMusik> daftarAlat = studio.getDaftarAlat();

        if (daftarAlat != null) {
            for (AlatMusik alat : daftarAlat) {
                // Hitung depresiasi alat musik ini untuk sesi sekarang
                double depresiasiAlatIni = alat.getTarifDepresiasiPerJam() * durasiJam;
                akumulasiDepresiasiAlat += depresiasiAlatIni;

                // Update jam pakai alat secara kumulatif di database untuk manajemen aset
                int jamBaru = alat.getAkumulasiJamPakai() + (int) durasiJam;
                alat.setAkumulasiJamPakai(jamBaru);

                // Jika jam pakai melewati lifespan, kondisi otomatis diset butuh servis
                if (jamBaru >= alat.getLifespanJam()) {
                    alat.setKondisi("Butuh Servis/Peremajaan");
                }
                alatMusikRepository.save(alat);
            }
        }
        BigDecimal totalBebanDepresiasi = BigDecimal.valueOf(akumulasiDepresiasiAlat);

        // 4. Hitung Profit Bersih Riil (Pendapatan - [Overhead + Depresiasi])
        BigDecimal pendapatanKotor = pembayaran.getTotalBayar();
        BigDecimal totalBiayaEkonomi = totalBebanOverhead.add(totalBebanDepresiasi);
        BigDecimal profitBersihRiil = pendapatanKotor.subtract(totalBiayaEkonomi);

        // 5. Simpan hasil analisis finansial cerdas ke objek reservasi
        reservasi.setTotalBebanOverhead(totalBebanOverhead);
        reservasi.setTotalBebanDepresiasi(totalBebanDepresiasi);
        reservasi.setProfitBersihRiil(profitBersihRiil);
        reservasi.setStatusBooking("Selesai (ABC Calculated)");

        reservasiRepository.save(reservasi);
    }
}