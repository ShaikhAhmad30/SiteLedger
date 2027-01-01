package com.sp.siteledger.assignment;

import com.sp.siteledger.comman.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

@Service
@Transactional
public class AttendanceService {

    private final AssignmentRepository repository;

    public AttendanceService(AssignmentRepository repository) {
        this.repository = repository;
    }

    public BigDecimal mark(Long siteId, Long workerId, LocalDate date, AttendanceRequest r){
        Assignment a = repository.findByWorkerIdAndWorkDate(workerId, date)
                .filter(x -> x.getSite().getId().equals(siteId))
                .orElseThrow(() -> new NotFoundException("Worker is not assigned to this site on "+ date));
        a.mark(r.status(), r.extraPay());
        return a.getEarned();
    }

    public BigDecimal totalWages(Long workerId, LocalDate from, LocalDate to){
        return  repository.findByWorkerIdAndWorkDateBetween(workerId, from, to).stream()
                .filter(Objects::nonNull)
                .map(Assignment::getEarned)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
