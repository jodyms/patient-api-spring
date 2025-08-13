package com.example.patientapi.service;

import com.example.patientapi.entity.Pasien;
import com.example.patientapi.repository.PasienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PasienService {
    
    @Autowired
    private PasienRepository pasienRepository;
    
    public List<Pasien> getAllPasien() {
        return pasienRepository.findAll();
    }
    
    public Page<Pasien> getAllPasienPaginated(Pageable pageable) {
        return pasienRepository.findAll(pageable);
    }
    
    public Optional<Pasien> getPasienById(Long id) {
        return pasienRepository.findById(id);
    }
    
    public Optional<Pasien> getPasienByNik(String nik) {
        return pasienRepository.findByNik(nik);
    }
    
    public Pasien savePasien(Pasien pasien) {
        if (pasienRepository.existsByNik(pasien.getNik())) {
            throw new RuntimeException("NIK sudah terdaftar: " + pasien.getNik());
        }
        return pasienRepository.save(pasien);
    }
    
    public Pasien updatePasien(Long id, Pasien pasienDetails) {
        return pasienRepository.findById(id)
                .map(pasien -> {
                    if (!pasien.getNik().equals(pasienDetails.getNik()) && 
                        pasienRepository.existsByNik(pasienDetails.getNik())) {
                        throw new RuntimeException("NIK sudah terdaftar: " + pasienDetails.getNik());
                    }
                    
                    pasien.setNama(pasienDetails.getNama());
                    pasien.setNik(pasienDetails.getNik());
                    pasien.setTanggalLahir(pasienDetails.getTanggalLahir());
                    pasien.setJenisKelamin(pasienDetails.getJenisKelamin());
                    pasien.setAlamat(pasienDetails.getAlamat());
                    pasien.setNomorTelepon(pasienDetails.getNomorTelepon());
                    pasien.setEmail(pasienDetails.getEmail());
                    
                    return pasienRepository.save(pasien);
                })
                .orElseThrow(() -> new RuntimeException("Pasien tidak ditemukan dengan id: " + id));
    }
    
    public void deletePasien(Long id) {
        if (!pasienRepository.existsById(id)) {
            throw new RuntimeException("Pasien tidak ditemukan dengan id: " + id);
        }
        pasienRepository.deleteById(id);
    }
    
    public List<Pasien> searchPasienByNama(String nama) {
        return pasienRepository.findByNamaContainingIgnoreCase(nama);
    }
    
    public List<Pasien> getPasienByJenisKelamin(String jenisKelamin) {
        return pasienRepository.findByJenisKelamin(jenisKelamin);
    }
    
    public List<Pasien> searchPasien(String keyword) {
        return pasienRepository.searchPasien(keyword);
    }
    
    public long getTotalPasien() {
        return pasienRepository.count();
    }
    
    public long getTotalPasienByJenisKelamin(String jenisKelamin) {
        return pasienRepository.countByJenisKelamin(jenisKelamin);
    }
    
    public boolean existsByNik(String nik) {
        return pasienRepository.existsByNik(nik);
    }
}