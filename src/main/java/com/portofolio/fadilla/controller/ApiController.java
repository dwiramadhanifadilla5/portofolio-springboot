package com.portofolio.fadilla.controller;

import com.portofolio.fadilla.model.ContactMessage;
import com.portofolio.fadilla.model.Project;
import com.portofolio.fadilla.service.PortofolioService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final PortofolioService portofolioService;

    public ApiController(PortofolioService portofolioService) {
        this.portofolioService = portofolioService;
    }

    // Menampilkan data profil
    @GetMapping("/profile")
    public ResponseEntity<?> getProfile() {
        return ResponseEntity.ok(
                portofolioService.getProfile()
        );
    }

    // Menampilkan semua keahlian
    @GetMapping("/skills")
    public ResponseEntity<?> getSkills() {
        return ResponseEntity.ok(
                portofolioService.getSkills()
        );
    }

    // Menampilkan semua proyek
    @GetMapping("/projects")
    public ResponseEntity<List<Project>> getProjects() {
        return ResponseEntity.ok(
                portofolioService.getProjects()
        );
    }

    // Menampilkan proyek berdasarkan ID
    @GetMapping("/projects/{id}")
    public ResponseEntity<?> getProjectById(@PathVariable Long id) {

        return portofolioService.getProjectById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Menambahkan proyek baru
    @PostMapping("/projects")
    public ResponseEntity<Project> addProject(
        @Valid @RequestBody Project project) {

        Project newProject =
                portofolioService.addProject(project);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(newProject);
    }

    // Mengubah data proyek
    @PutMapping("/projects/{id}")
    public ResponseEntity<?> updateProject(
            @PathVariable Long id,
            @RequestBody Project project) {

        return portofolioService.updateProject(id, project)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Menghapus proyek
    @DeleteMapping("/projects/{id}")
    public ResponseEntity<Void> deleteProject(
            @PathVariable Long id) {

        boolean deleted =
                portofolioService.deleteProject(id);

        if (deleted) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    // Menerima pesan kontak
    @PostMapping("/contact")
    public ResponseEntity<?> sendContact(
            @Valid @RequestBody ContactMessage message) {

        portofolioService.addContactMessage(message);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of(
                        "message",
                        "Pesan berhasil dikirim"
                ));
    }
        // Menampilkan semua pesan kontak
    @GetMapping("/contact")
    public ResponseEntity<List<ContactMessage>> getContacts() {
        return ResponseEntity.ok(
                portofolioService.getMessages()
        );
    }
}

