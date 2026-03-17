package com.cauanlagrotta.poi.repository;

import com.cauanlagrotta.poi.entity.PointOfInterest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PointOfInterestRepository extends JpaRepository<PointOfInterest, Long> {
}
