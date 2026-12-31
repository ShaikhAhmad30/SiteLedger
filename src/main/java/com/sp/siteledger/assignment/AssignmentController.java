package com.sp.siteledger.assignment;

import com.sp.siteledger.worker.WorkerResponse;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/sites/{siteId}/assignments")
public class AssignmentController {

    private  final AssignmentService service;

    public AssignmentController(AssignmentService service) {
        this.service = service;
    }

    @PutMapping("/{date}")
    public void assignWorker(@PathVariable("siteId") Long siteId,
                       @PathVariable("date")LocalDate date,
                       @RequestBody List<Long> WorkerIds){
        service.assignWorker(siteId, date, WorkerIds);
    }

    public List<WorkerResponse> find(@PathVariable("siteId") Long siteId,
                                     @PathVariable("date") LocalDate date){
        return service.find(siteId,date);
    }
}
