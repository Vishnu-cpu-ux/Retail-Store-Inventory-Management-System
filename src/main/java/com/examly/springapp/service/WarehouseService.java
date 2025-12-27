package com.examly.springapp.service;

import com.examly.springapp.model.Warehouse;
import java.util.List;

public interface WarehouseService {

    Warehouse save(Warehouse warehouse);

    List<Warehouse> findAll();

    Warehouse findById(Long id);

    Warehouse update(Long id, Warehouse warehouse);

    List<Warehouse> findByLocation(String location);

    List<Warehouse> findByLocationAndName(String location, String name);
}
