package com.example.studiobookingsystem.service;

import com.example.studiobookingsystem.entity.Studio;
import com.example.studiobookingsystem.entity.AlatMusik;
import com.example.studiobookingsystem.repository.StudioRepository;
import com.example.studiobookingsystem.repository.AlatMusikRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudioService {

    @Autowired
    private StudioRepository studioRepository;

    @Autowired
    private AlatMusikRepository alatMusikRepository;

    // Logika UPDATE status studio menjadi 'Digunakan'
    @Transactional
    public void perbaruiStatusStudio(String studioID, String statusBaru) {
        Studio studio = studioRepository.findById(studioID)
                .orElseThrow(() -> new RuntimeException("Studio tidak ditemukan!"));
        studio.setStatusRuangan(statusBaru);
        studioRepository.save(studio);
    }

    // Melihat daftar alat musik di studio tertentu
    public List<AlatMusik> getAlatMusikByStudio(String studioID) {
        return alatMusikRepository.findByStudio_StudioID(studioID);
    }

    // Update kondisi alat musik (Contoh: Rusak Ringan)
    @Transactional
    public void updateKondisiAlat(String alatID, String kondisiBaru) {
        alatMusikRepository.findById(alatID).ifPresent(alat -> {
            alat.setKondisi(kondisiBaru);
            alatMusikRepository.save(alat);
        });
    }
}