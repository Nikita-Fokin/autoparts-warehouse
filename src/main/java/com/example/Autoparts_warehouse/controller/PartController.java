package com.example.Autoparts_warehouse.controller;

import com.example.Autoparts_warehouse.dto.CreatePartRequest;
import com.example.Autoparts_warehouse.entity.Part;
import com.example.Autoparts_warehouse.service.PartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/parts")
public class PartController {
    private final PartService partService;

    @GetMapping()
    public List<Part> getAllParts() {
        return partService.getAllParts();
    }

    @GetMapping("/by-brand")
    public List<Part> getAllPartsByBrand(@RequestParam String brand) {
        return partService.getAllPartsByBrand(brand);
    }

    @GetMapping("/by-category")
    public List<Part> getAllPartsByCategory(@RequestParam String category) {
        return partService.getAllPartsByCategory(category);
    }

    @GetMapping("/by-brand-and-article")
    public Part getByBrandAndArticle(@RequestParam String brand, @RequestParam String article) {
        return partService.getPartByBrandAndArticle(brand, article);
    }

    @PostMapping
    public Part addPart(@Valid @RequestBody CreatePartRequest request) {
        return partService.addPart(request);
    }
}


