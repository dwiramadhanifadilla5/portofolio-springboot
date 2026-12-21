package com.portofolio.fadilla.service;

import com.portofolio.fadilla.model.Profile;
import com.portofolio.fadilla.model.Skill;
import com.portofolio.fadilla.model.Project;
import com.portofolio.fadilla.model.ContactMessage;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PortofolioService {

    // Data profil mahasiswa
    private final Profile profile = new Profile(
    "Fadilla Dwi Ramadhani",
    "202515023",
    "Teknologi Rekayasa Perangkat Lunak (TRPL)",
    "/images/profile.jpg",
    "Saya adalah mahasiswa yang tertarik pada teknologi dan pengembangan aplikasi web.",
    "dwiramadhanifadilla5@gmail.com",
     "https://github.com/dwiramadhanifadilla5/portofolio-springboot"
);

    
    // Data keahlian
    private final List<Skill> skills = new ArrayList<>(List.of(
        new Skill("HTML & CSS", "Dasar"),
        new Skill("Java", "Dasar"),
        new Skill("PHP", "Dasar"),
        new Skill("Spring Boot", "Dasar"),
        new Skill("MySQL", "Dasar"),
        new Skill("Figma dan UI/UX", "Dasar"),
        new Skill("Microsoft Word", "Baik"),
        new Skill("Microsoft Excel", "Dasar"),
        new Skill("Pengolahan Data", "Dasar"),
        new Skill("Jaringan Komputer", "Dasar"),
        new Skill("Komunikasi", "Baik"),
        new Skill("Kerja Sama Tim", "Baik"),
        new Skill("Manajemen Waktu", "Baik"),
        new Skill("Tanggung Jawab", "Baik")
    ));


    
    // Data proyek
    private final List<Project> projects = new ArrayList<>(List.of(
        new Project(1L, "SAWITRA",
            "Konsep desain UI/UX aplikasi sistem informasi perkebunan kelapa sawit yang mencakup data panen, lahan, dan pekerja.",
            "Figma, UI/UX, Design Thinking"),

        new Project(2L, "Website Peminjaman Inventaris Kampus",
            "Pengembangan website untuk membantu proses peminjaman dan pengembalian barang inventaris kampus.",
            "PHP, MySQL, HTML, CSS"),

        new Project(3L, "Aplikasi Inventori Java",
            "Aplikasi sederhana untuk mengelola data staff dan barang menggunakan konsep pemrograman berorientasi objek.",
            "Java, OOP, NetBeans"),

        new Project(4L, "Website Portofolio",
            "Website pribadi untuk menampilkan profil, keahlian, dan hasil pengerjaan proyek.",
            "Java, Spring Boot, Thymeleaf")
    ));

    // Data pesan kontak
    private final List<ContactMessage> messages = new ArrayList<>();

    public Profile getProfile() {
        return profile;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public List<Project> getProjects() {
        return projects;
    }

    // Mencari proyek berdasarkan ID
    public Optional<Project> getProjectById(Long id) {
        return projects.stream()
                .filter(project -> project.getId().equals(id))
                .findFirst();
    }

    // Menambahkan proyek
    public Project addProject(Project project) {
        Long newId = projects.stream()
                .mapToLong(Project::getId)
                .max()
                .orElse(0) + 1;

        project.setId(newId);
        projects.add(project);

        return project;
    }

    // Mengubah proyek
    public Optional<Project> updateProject(Long id, Project updatedProject) {
        Optional<Project> existingProject = getProjectById(id);

        if (existingProject.isPresent()) {
            Project project = existingProject.get();

            project.setJudul(updatedProject.getJudul());
            project.setDeskripsi(updatedProject.getDeskripsi());
            project.setTeknologi(updatedProject.getTeknologi());

            return Optional.of(project);
        }

        return Optional.empty();
    }

    // Menghapus proyek
    public boolean deleteProject(Long id) {
        return projects.removeIf(project -> project.getId().equals(id));
    }

    // Menyimpan pesan kontak
    public void addContactMessage(ContactMessage message) {
        messages.add(message);
    }

    public List<ContactMessage> getMessages() {
        return messages;
    }
}

