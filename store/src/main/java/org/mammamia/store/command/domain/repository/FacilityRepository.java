package org.mammamia.store.command.domain.repository;

import org.mammamia.store.command.domain.entity.Facility;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface FacilityRepository extends JpaRepository<Facility, Long> {
    List<Facility> findByCodeIn(Collection<String> code);
}
