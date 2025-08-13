package com.example.patientapi.repository;

import com.example.patientapi.entity.Pasien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PasienRepository extends JpaRepository<Pasien, Long> {
    
    Optional<Pasien> findByNik(String nik);
    
    List<Pasien> findByNamaContainingIgnoreCase(String nama);
    
    List<Pasien> findByJenisKelamin(String jenisKelamin);
    
    boolean existsByNik(String nik);
    
    @Query("SELECT p FROM Pasien p WHERE p.nama LIKE %:keyword% OR p.nik LIKE %:keyword% OR p.alamat LIKE %:keyword%")
    List<Pasien> searchPasien(@Param("keyword") String keyword);
    
    @Query("SELECT COUNT(p) FROM Pasien p WHERE p.jenisKelamin = :jenisKelamin")
    long countByJenisKelamin(@Param("jenisKelamin") String jenisKelamin);
}