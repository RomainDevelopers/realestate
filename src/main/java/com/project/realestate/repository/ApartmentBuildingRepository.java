package com.project.realestate.repository;

import com.project.realestate.model.ApartmentBuilding;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApartmentBuildingRepository extends JpaRepository<ApartmentBuilding,Long> {
}
