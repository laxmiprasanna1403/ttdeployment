package com.pgfinder.backend.repository;

import com.pgfinder.backend.entity.Pg;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PgRepository extends JpaRepository<Pg, Long> {
    List<Pg> findByLocationContainingIgnoreCase(String location);
}
