package com.project.realestate.repository;

import com.project.realestate.model.Apartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface ApartmentRepository extends JpaRepository<Apartment, Long> {
    Set<Apartment> findAllByBuilding_BuildingId(Long buildingId);
}
