package com.example.patientapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "pasien")
public class Pasien {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nama tidak boleh kosong")
    @Size(max = 100, message = "Nama maksimal 100 karakter")
    @Column(name = "nama", nullable = false, length = 100)
    private String nama;
    
    @NotBlank(message = "NIK tidak boleh kosong")
    @Size(min = 16, max = 16, message = "NIK harus 16 digit")
    @Column(name = "nik", nullable = false, unique = true, length = 16)
    private String nik;
    
    @Past(message = "Tanggal lahir harus di masa lalu")
    @NotNull(message = "Tanggal lahir tidak boleh kosong")
    @Column(name = "tanggal_lahir", nullable = false)
    private LocalDate tanggalLahir;
    
    @NotBlank(message = "Jenis kelamin tidak boleh kosong")
    @Pattern(regexp = "L|P", message = "Jenis kelamin harus L (Laki-laki) atau P (Perempuan)")
    @Column(name = "jenis_kelamin", nullable = false, length = 1)
    private String jenisKelamin;
    
    @Size(max = 500, message = "Alamat maksimal 500 karakter")
    @Column(name = "alamat", length = 500)
    private String alamat;
    
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Format nomor telepon tidak valid")
    @Column(name = "nomor_telepon", length = 15)
    private String nomorTelepon;
    
    @Email(message = "Format email tidak valid")
    @Column(name = "email", length = 100)
    private String email;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    // Default constructor
    public Pasien() {}
    
    // Constructor dengan parameter
    public Pasien(String nama, String nik, LocalDate tanggalLahir, String jenisKelamin) {
        this.nama = nama;
        this.nik = nik;
        this.tanggalLahir = tanggalLahir;
        this.jenisKelamin = jenisKelamin;
    }
    
    // Getters dan Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNama() {
        return nama;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public String getNik() {
        return nik;
    }
    
    public void setNik(String nik) {
        this.nik = nik;
    }
    
    public LocalDate getTanggalLahir() {
        return tanggalLahir;
    }
    
    public void setTanggalLahir(LocalDate tanggalLahir) {
        this.tanggalLahir = tanggalLahir;
    }
    
    public String getJenisKelamin() {
        return jenisKelamin;
    }
    
    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }
    
    public String getAlamat() {
        return alamat;
    }
    
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
    
    public String getNomorTelepon() {
        return nomorTelepon;
    }
    
    public void setNomorTelepon(String nomorTelepon) {
        this.nomorTelepon = nomorTelepon;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}