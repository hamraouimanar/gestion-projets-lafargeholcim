package com.example.gestionusine.controller;

import com.example.gestionusine.entity.Resource;
import com.example.gestionusine.service.ResourceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/resources")
public class ResourceController {

    private final ResourceService resourceService;

    public ResourceController(ResourceService resourceService) {
        this.resourceService = resourceService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("resources", resourceService.getAllResources());
        return "ressources/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("resource", new Resource());
        return "ressources/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("resource") Resource resource) {
        resourceService.saveResource(resource);
        return "redirect:/resources";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("resource", resourceService.getResourceById(id));
        return "ressources/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        resourceService.deleteResource(id);
        return "redirect:/resources";
    }
}