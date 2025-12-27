package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.repository.WarehouseRepo;
import com.examly.springapp.model.Warehouse;
import java.util.List;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    private WarehouseRepo repo;

    public Warehouse save(Warehouse warehouse) {
        return repo.save(warehouse);
    }

    public List<Warehouse> findAll() {
        return repo.findAll();
    }

    public Warehouse findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Warehouse update(Long id, Warehouse warehouse) {
        Warehouse old = repo.findById(id).orElse(null);
        old.setName(warehouse.getName());
        old.setLocation(warehouse.getLocation());
        return repo.save(old);
    }

    public List<Warehouse> findByLocation(String location) {
        return repo.findByLocation(location);
    }

    public List<Warehouse> findByLocationAndName(String location, String name) {
        return repo.findByLocationAndName(location, name);
    }
}
