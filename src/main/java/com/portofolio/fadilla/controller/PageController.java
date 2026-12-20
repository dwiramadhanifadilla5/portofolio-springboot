package com.portofolio.fadilla.controller;

import com.portofolio.fadilla.model.ContactMessage;
import com.portofolio.fadilla.service.PortofolioService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class PageController {

    private final PortofolioService portofolioService;

    public PageController(PortofolioService portofolioService) {
        this.portofolioService = portofolioService;
    }

    // Menampilkan halaman utama
    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("profile",
                portofolioService.getProfile());

        model.addAttribute("skills",
                portofolioService.getSkills());

        model.addAttribute("projects",
                portofolioService.getProjects());

        model.addAttribute("contactMessage",
                new ContactMessage());

        return "index";
    }

    // Memproses formulir kontak
    @PostMapping("/contact")
    public String contact(
            @Valid @ModelAttribute("contactMessage")
            ContactMessage contactMessage,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {

            model.addAttribute("profile",
                    portofolioService.getProfile());

            model.addAttribute("skills",
                    portofolioService.getSkills());

            model.addAttribute("projects",
                    portofolioService.getProjects());

            return "index";
        }

        portofolioService.addContactMessage(contactMessage);

        return "redirect:/?success";
    }
}
