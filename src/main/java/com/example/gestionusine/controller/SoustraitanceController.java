package com.example.gestionusine.controller;

import com.example.gestionusine.entity.Soustraitance;
import com.example.gestionusine.service.SoustraitanceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/soustraitances")
public class SoustraitanceController {

    private final SoustraitanceService soustraitanceService;

    public SoustraitanceController(SoustraitanceService soustraitanceService) {
        this.soustraitanceService = soustraitanceService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("soustraitances", soustraitanceService.findAll());
        return "soustraitances/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("soustraitance", new Soustraitance());
        return "soustraitances/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("soustraitance") Soustraitance soustraitance) {
        soustraitanceService.save(soustraitance);
        return "redirect:/soustraitances";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("soustraitance", soustraitanceService.findById(id));
        return "soustraitances/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        soustraitanceService.delete(id);
        return "redirect:/soustraitances";
    }
}