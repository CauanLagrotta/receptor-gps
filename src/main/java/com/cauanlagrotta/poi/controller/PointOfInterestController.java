package com.cauanlagrotta.poi.controller;

import com.cauanlagrotta.poi.controller.dto.CreatePointOfInterestDTO;
import com.cauanlagrotta.poi.entity.PointOfInterest;
import com.cauanlagrotta.poi.repository.PointOfInterestRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

  @GetMapping("/points-of-interests")
  public ResponseEntity<Page<PointOfInterest>> listPoi(@RequestParam(name = "page", defaultValue = "0") Integer page,
                                                       @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize){

    var body = repository.findAll(PageRequest.of(page, pageSize));
    return ResponseEntity.ok(body);
  }
}
