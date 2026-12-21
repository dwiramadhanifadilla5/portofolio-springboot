
package com.portofolio.fadilla.controller;

import com.portofolio.fadilla.model.ContactMessage;
import com.portofolio.fadilla.service.PortofolioService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class PageController {

    private final PortofolioService portofolioService;

    public PageController(PortofolioService portofolioService) {
        this.portofolioService = portofolioService;
    }

    // HALAMAN HOME
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("profile", portofolioService.getProfile());
        model.addAttribute("skills", portofolioService.getSkills());
        model.addAttribute("projects", portofolioService.getProjects());
        model.addAttribute("contactMessage", new ContactMessage());
        return "index";
    }

    // HALAMAN ABOUT
    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("profile", portofolioService.getProfile());
        return "about";
    }

    // HALAMAN SKILLS
    @GetMapping("/skills")
    public String skills(Model model) {
        model.addAttribute("skills", portofolioService.getSkills());
        return "skills";
    }

    // HALAMAN PROJECTS
    @GetMapping("/projects")
    public String projects(Model model) {
        model.addAttribute("projects", portofolioService.getProjects());
        return "projects";
    }

    // DETAIL PROJECT
    @GetMapping("/projects/{id}")
    public String projectDetail(@PathVariable Long id, Model model) {
        var project = portofolioService.getProjectById(id);

        if (project.isEmpty()) {
            return "redirect:/projects";
        }

        model.addAttribute("project", project.get());
        return "projectdetail";
    }

    // HALAMAN CONTACT
    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("profile", portofolioService.getProfile());
        model.addAttribute("contactMessage", new ContactMessage());
        model.addAttribute("contactMessages", portofolioService.getMessages());
        return "contact";
    }

    // PROSES KIRIM PESAN
    @PostMapping("/contact")
    public String sendContact(
            @Valid @ModelAttribute("contactMessage")
            ContactMessage contactMessage,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("profile", portofolioService.getProfile());
            model.addAttribute("contactMessages", portofolioService.getMessages());
            return "contact";
        }

        portofolioService.addContactMessage(contactMessage);

        return "redirect:/contact?success";
    }
}
