package com.inventory.controller;

import com.inventory.model.InventoryItem;
import com.inventory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/")
public class WebController {

    private final InventoryService inventoryService;

    @Autowired
    public WebController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public String home(Model model) {
        model.addAttribute("items", inventoryService.getAllItems());
        return "home";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("item", new InventoryItem());
        return "add-item";
    }

    @PostMapping("/add")
    public String addItem(@Valid @ModelAttribute("item") InventoryItem item, BindingResult result) {
        if (result.hasErrors()) {
            return "add-item";
        }
        try {
            inventoryService.createItem(item);
        } catch (RuntimeException e) {
            result.rejectValue("sku", "error.sku", "SKU already exists");
            return "add-item";
        }
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        inventoryService.getItemById(id).ifPresent(item -> model.addAttribute("item", item));
        return "edit-item";
    }

    @PostMapping("/edit/{id}")
    public String updateItem(@PathVariable Long id, @Valid @ModelAttribute("item") InventoryItem item, BindingResult result) {
        if (result.hasErrors()) {
            return "edit-item";
        }
        try {
            inventoryService.updateItem(id, item);
        } catch (RuntimeException e) {
            return "edit-item";
        }
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        try {
            inventoryService.deleteItem(id);
        } catch (RuntimeException e) {
            // Handle error
        }
        return "redirect:/";
    }
}