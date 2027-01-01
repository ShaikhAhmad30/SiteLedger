package com.sp.siteledger.assignment;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@RestController
@RequestMapping("/api")
public class AttendanceController {

    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @PutMapping("/sites/{siteId}/assignments/{date}/workers/{workerId}/attendance")
    public BigDecimal mark(@PathVariable("siteId") Long siteId,
                           @PathVariable("date") LocalDate date,
                           @PathVariable("workerId") Long workerId,
                           @Valid @RequestBody AttendanceRequest request
                           ){
        return service.mark(siteId, workerId, date ,request);
    }

    @GetMapping("/workers/{workerId}/wages")
    public BigDecimal wages(@PathVariable("workerId") Long workerId,
                            @PathVariable("from") LocalDate from,
                            @PathVariable("to") LocalDate to){
        return service.totalWages(workerId,from,to);
    }
}
