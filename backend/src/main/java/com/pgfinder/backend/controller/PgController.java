package com.pgfinder.backend.controller;

import com.pgfinder.backend.entity.Pg;
import com.pgfinder.backend.service.PgService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pgs")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PgController {

    private final PgService pgService;

    @PostMapping("/owner/{ownerId}")
    public ResponseEntity<Pg> createPg(@PathVariable Long ownerId, @RequestBody Pg pg) {
        Pg createdPg = pgService.createPg(ownerId, pg);
        return new ResponseEntity<>(createdPg, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pg> getPgById(@PathVariable Long id) {
        Pg pg = pgService.getPgById(id);
        return ResponseEntity.ok(pg);
    }

    @GetMapping
    public ResponseEntity<List<Pg>> getAllPgs() {
        return ResponseEntity.ok(pgService.getAllPgs());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pg> updatePg(@PathVariable Long id, @RequestBody Pg pgDetails) {
        Pg updatedPg = pgService.updatePg(id, pgDetails);
        return ResponseEntity.ok(updatedPg);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePg(@PathVariable Long id) {
        pgService.deletePg(id);
        return ResponseEntity.ok("PG deleted successfully!");
    }
}
