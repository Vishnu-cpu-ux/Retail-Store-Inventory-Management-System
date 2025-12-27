package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Warehouse;
import java.util.List;

@Repository
public interface WarehouseRepo extends JpaRepository<Warehouse, Long> {

    List<Warehouse> findByLocation(String location);

    @Query("SELECT w FROM Warehouse w WHERE w.location=:location AND w.name=:name")
    List<Warehouse> findByLocationAndName(String location, String name);
}
