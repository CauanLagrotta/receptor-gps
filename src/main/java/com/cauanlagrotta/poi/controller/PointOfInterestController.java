package com.cauanlagrotta.poi.controller;

import com.cauanlagrotta.poi.controller.dto.CreatePointOfInterestDTO;
import com.cauanlagrotta.poi.entity.PointOfInterest;
import com.cauanlagrotta.poi.repository.PointOfInterestRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PointOfInterestController {
  private final PointOfInterestRepository repository;

  public PointOfInterestController(PointOfInterestRepository repository) {
    this.repository = repository;
  }

  @PostMapping("/points-of-interests")
  public ResponseEntity<Void> createPoi(@RequestBody CreatePointOfInterestDTO body){
    repository.save(new PointOfInterest(body.name(), body.x(), body.y()));
    return ResponseEntity.ok().build();
  }
}
