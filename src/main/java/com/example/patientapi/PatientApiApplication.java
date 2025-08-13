package com.example.patientapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PatientApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(PatientApiApplication.class, args);
        System.out.println("========================================");
        System.out.println("Patient Management API berhasil dijalankan!");
        System.out.println("Server berjalan di: http://localhost:8080");
        System.out.println("H2 Console: http://localhost:8080/h2-console");
        System.out.println("API Documentation:");
        System.out.println("- GET    /api/pasien - Dapatkan semua pasien");
        System.out.println("- GET    /api/pasien/{id} - Dapatkan pasien berdasarkan ID");
        System.out.println("- GET    /api/pasien/nik/{nik} - Dapatkan pasien berdasarkan NIK");
        System.out.println("- POST   /api/pasien - Tambah pasien baru");
        System.out.println("- PUT    /api/pasien/{id} - Update pasien");
        System.out.println("- DELETE /api/pasien/{id} - Hapus pasien");
        System.out.println("- GET    /api/pasien/search?keyword= - Cari pasien");
        System.out.println("- GET    /api/pasien/statistik - Statistik pasien");
        System.out.println("========================================");
    }
}