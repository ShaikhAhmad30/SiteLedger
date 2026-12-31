package com.sp.siteledger.worker;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkerRepository extends JpaRepository<Worker, Long> {

    List<Worker> findBySiteId(Long siteId);
}
