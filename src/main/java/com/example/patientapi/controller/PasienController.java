package com.example.patientapi.controller;

import com.example.patientapi.entity.Pasien;
import com.example.patientapi.service.PasienService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/pasien")
@CrossOrigin(origins = "*")
public class PasienController {
    
    @Autowired
    private PasienService pasienService;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllPasien(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        try {
            Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                       Sort.by(sortBy).descending() : 
                       Sort.by(sortBy).ascending();
            
            Pageable pageable = PageRequest.of(page, size, sort);
            Page<Pasien> pasienPage = pasienService.getAllPasienPaginated(pageable);
            
            Map<String, Object> response = new HashMap<>();
            response.put("pasien", pasienPage.getContent());
            response.put("currentPage", pasienPage.getNumber());
            response.put("totalItems", pasienPage.getTotalElements());
            response.put("totalPages", pasienPage.getTotalPages());
            response.put("pageSize", pasienPage.getSize());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Gagal mengambil data pasien");
            error.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getPasienById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Optional<Pasien> pasien = pasienService.getPasienById(id);
            if (pasien.isPresent()) {
                response.put("success", true);
                response.put("data", pasien.get());
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "Pasien tidak ditemukan");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Gagal mengambil data pasien");
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    @GetMapping("/nik/{nik}")
    public ResponseEntity<Map<String, Object>> getPasienByNik(@PathVariable String nik) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Optional<Pasien> pasien = pasienService.getPasienByNik(nik);
            if (pasien.isPresent()) {
                response.put("success", true);
                response.put("data", pasien.get());
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "Pasien dengan NIK " + nik + " tidak ditemukan");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Gagal mengambil data pasien");
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createPasien(@Valid @RequestBody Pasien pasien) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Pasien savedPasien = pasienService.savePasien(pasien);
            response.put("success", true);
            response.put("message", "Pasien berhasil ditambahkan");
            response.put("data", savedPasien);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Gagal menambahkan pasien");
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updatePasien(@PathVariable Long id, @Valid @RequestBody Pasien pasienDetails) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Pasien updatedPasien = pasienService.updatePasien(id, pasienDetails);
            response.put("success", true);
            response.put("message", "Data pasien berhasil diperbarui");
            response.put("data", updatedPasien);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Gagal memperbarui data pasien");
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deletePasien(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            pasienService.deletePasien(id);
            response.put("success", true);
            response.put("message", "Pasien berhasil dihapus");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Gagal menghapus pasien");
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchPasien(@RequestParam String keyword) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<Pasien> pasienList = pasienService.searchPasien(keyword);
            response.put("success", true);
            response.put("data", pasienList);
            response.put("total", pasienList.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Gagal mencari pasien");
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    @GetMapping("/jenis-kelamin/{jenisKelamin}")
    public ResponseEntity<Map<String, Object>> getPasienByJenisKelamin(@PathVariable String jenisKelamin) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<Pasien> pasienList = pasienService.getPasienByJenisKelamin(jenisKelamin);
            response.put("success", true);
            response.put("data", pasienList);
            response.put("total", pasienList.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Gagal mengambil data pasien berdasarkan jenis kelamin");
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    @GetMapping("/statistik")
    public ResponseEntity<Map<String, Object>> getStatistik() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Map<String, Object> statistik = new HashMap<>();
            statistik.put("totalPasien", pasienService.getTotalPasien());
            statistik.put("totalLakiLaki", pasienService.getTotalPasienByJenisKelamin("L"));
            statistik.put("totalPerempuan", pasienService.getTotalPasienByJenisKelamin("P"));
            
            response.put("success", true);
            response.put("data", statistik);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Gagal mengambil statistik");
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}