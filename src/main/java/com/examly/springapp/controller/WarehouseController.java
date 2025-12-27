package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import com.examly.springapp.service.WarehouseService;
import com.examly.springapp.model.Warehouse;
import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    @Autowired
    private WarehouseService service;

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Warehouse warehouse) {
        return new ResponseEntity<>(service.save(warehouse), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<Warehouse> list = service.findAll();
        if (list.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Warehouse w = service.findById(id);
        if (w == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(w);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @RequestBody Warehouse warehouse) {
        return ResponseEntity.ok(service.update(id, warehouse));
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<?> getByLocation(@PathVariable String location) {
        List<Warehouse> list = service.findByLocation(location);
        if (list.isEmpty())
            return ResponseEntity.status(204)
                    .body("No warehouses found at location: " + location);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/location/{location}/name/{name}")
    public ResponseEntity<?> getByLocationAndName(
            @PathVariable String location,
            @PathVariable String name) {
        return ResponseEntity.ok(
                service.findByLocationAndName(location, name));
    }
}
