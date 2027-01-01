package com.sp.siteledger.assignment;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    Optional<Assignment> findByWorkerIdAndWorkDate(Long workerId, LocalDate workDate);
    List<Assignment> findBySiteIdAndWorkDate(Long siteId, LocalDate workDate);
    List<Assignment> findByWorkerIdAndWorkDateBetween(Long workerId, LocalDate from, LocalDate to);
}
