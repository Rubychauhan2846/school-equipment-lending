package com.school.lending.controller;

import com.school.lending.model.Equipment;
import com.school.lending.repository.EquipmentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {
    private final EquipmentRepository repo;

    public EquipmentController(EquipmentRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Equipment> listAll() {
        return repo.findAll();
    }

    @PostMapping
    public Equipment create(@RequestBody Equipment e) {
        if (e.getAvailableQuantity() == null) e.setAvailableQuantity(e.getQuantity());
        return repo.save(e);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Equipment> update(@PathVariable Long id, @RequestBody Equipment updated) {
        return repo.findById(id).map(e -> {
            e.setName(updated.getName());
            e.setCategory(updated.getCategory());
            e.setConditionStatus(updated.getConditionStatus());
            e.setQuantity(updated.getQuantity());
            e.setAvailableQuantity(updated.getAvailableQuantity());
            repo.save(e);
            return ResponseEntity.ok(e);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/search")
    public List<Equipment> search(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Boolean available) {
        List<Equipment> all = repo.findAll();
        return all.stream()
                .filter(e -> (category == null || e.getCategory().equalsIgnoreCase(category)))
                .filter(e -> (available == null || (available ? e.getAvailableQuantity() > 0 : e.getAvailableQuantity() == 0)))
                .toList();
    }

}
