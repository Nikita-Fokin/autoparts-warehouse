package com.example.Autoparts_warehouse.service;

import com.example.Autoparts_warehouse.dto.CreatePartRequest;
import com.example.Autoparts_warehouse.entity.Brand;
import com.example.Autoparts_warehouse.entity.Category;
import com.example.Autoparts_warehouse.entity.Part;
import com.example.Autoparts_warehouse.exceptions.PartNotFoundException;
import com.example.Autoparts_warehouse.repository.PartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class PartService {

    private final PartRepository partRepository;

    @Transactional
    public Part addPart(CreatePartRequest request) {
        int quantity = request.quantity() != null ? request.quantity() : 1;

        String normArt = normalize(request.article());

        return partRepository.findByBrandAndArticle(request.brand(), normArt)
                .map(existing -> {
                    int current = existing.getQuantity() != null ? existing.getQuantity() : 0;
                    existing.setQuantity(current + quantity);
                    return existing;
                })
                .orElseGet(() -> {
                    Part part = new Part();
                    part.setArticle(normArt);
                    part.setBrand(request.brand());
                    part.setCategory(request.category());
                    part.setPrice(request.price());
                    part.setQuantity(quantity);
                    part.setLocation(request.location());
                    return partRepository.save(part);
                });
    }

    public List<Part> getAllParts() {
        return partRepository.findAll();
    }

    public List<Part> getAllPartsByBrand(String brand) {
        Brand parsedBrand = parseEnum(Brand.class, brand, "brand");
        return partRepository.findAllByBrand(parsedBrand);
    }

    public Part getPartByBrandAndArticle(String brand, String article) {
        Brand parseBrand = parseEnum(Brand.class, brand, "brand");
        return findPart(parseBrand, article);
    }

    public List<Part> getAllPartsByCategory(String category) {
        Category parsedCategory = parseEnum(Category.class, category, "category");
        return partRepository.findAllByCategory(parsedCategory);
    }

    @Transactional
    public Part updateCount(String brand, String article, int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Count must not to be zero or negative");
        }

        Brand parsedBrand = parseEnum(Brand.class, brand, "brand");
        Part part = findPart(parsedBrand, article);
        part.setQuantity(count);
        return part;
    }

    // Принимает String и парсит его в Enum
    private <E extends Enum<E>> E parseEnum(Class<E> enumType, String rawValue, String fieldName) {
        if(rawValue == null || rawValue.isBlank()) {
            throw new IllegalArgumentException("Parameter " + fieldName + " must not be blank");
        }

        try {
            return Enum.valueOf(enumType, rawValue.strip().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unknown " + fieldName + ": " + rawValue, e);
        }
    }

    // Принимает и выводит артикулы исключительно в верхнем регистре
    private String normalize(String article) {
        return article.strip().toUpperCase(Locale.ROOT);
    }

    // Ищет детали по бренду и артикулу и вывода исключения в случае не находа этой детали
    private Part findPart(Brand brand, String article) {
        String normArt = normalize(article);
        return partRepository.findByBrandAndArticle(brand, normArt)
                .orElseThrow(() -> new PartNotFoundException(
                        "Part not found: brand: " + brand + ", article: " + normArt
                ));
    }
}
