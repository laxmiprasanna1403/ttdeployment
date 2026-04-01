package com.pgfinder.backend.service;

import com.pgfinder.backend.entity.Pg;
import java.util.List;

public interface PgService {
    Pg createPg(Long ownerId, Pg pg);
    Pg getPgById(Long id);
    List<Pg> getAllPgs();
    Pg updatePg(Long id, Pg pgDetails);
    void deletePg(Long id);
}
