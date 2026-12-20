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
     "https://github.com/dwiramadbanifadilla5"
);

    // Data keahlian
    private final List<Skill> skills = new ArrayList<>(List.of(
        new Skill("HTML", "Menengah"),
        new Skill("CSS", "Menengah"),
        new Skill("Java", "Dasar"),
        new Skill("Microsoft Office", "Menengah"),
        new Skill("Database", "Dasar")
    ));

    // Data proyek
    private final List<Project> projects = new ArrayList<>(List.of(
        new Project(1L, "Website Portofolio",
            "Website pribadi untuk menampilkan profil dan kemampuan.",
            "HTML, CSS, Java"),

        new Project(2L, "Sistem Informasi Mahasiswa",
            "Aplikasi untuk mengelola data mahasiswa.",
            "Java, Spring Boot"),

        new Project(3L, "Aplikasi Pengolahan Data",
            "Aplikasi sederhana untuk mengolah data.",
            "Java, MySQL")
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

