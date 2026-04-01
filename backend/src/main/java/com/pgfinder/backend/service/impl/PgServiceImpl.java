package com.pgfinder.backend.service.impl;

import com.pgfinder.backend.entity.Pg;
import com.pgfinder.backend.entity.User;
import com.pgfinder.backend.exception.ResourceNotFoundException;
import com.pgfinder.backend.repository.PgRepository;
import com.pgfinder.backend.repository.UserRepository;
import com.pgfinder.backend.service.PgService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PgServiceImpl implements PgService {

    private final PgRepository pgRepository;
    private final UserRepository userRepository;

    @Override
    public Pg createPg(Long ownerId, Pg pg) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + ownerId));
        
        pg.setOwner(owner);
        return pgRepository.save(pg);
    }

    @Override
    public Pg getPgById(Long id) {
        return pgRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PG not found with id: " + id));
    }

    @Override
    public List<Pg> getAllPgs() {
        return pgRepository.findAll();
    }

    @Override
    public Pg updatePg(Long id, Pg pgDetails) {
        Pg pg = pgRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PG not found with id: " + id));

        pg.setName(pgDetails.getName());
        pg.setDescription(pgDetails.getDescription());
        pg.setAddress(pgDetails.getAddress());
        pg.setLocation(pgDetails.getLocation());
        pg.setRules(pgDetails.getRules());
        pg.setFacilities(pgDetails.getFacilities());

        return pgRepository.save(pg);
    }

    @Override
    public void deletePg(Long id) {
        if (!pgRepository.existsById(id)) {
            throw new ResourceNotFoundException("PG not found with id: " + id);
        }
        pgRepository.deleteById(id);
    }
}
