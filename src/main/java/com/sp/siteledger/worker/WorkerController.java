package com.sp.siteledger.worker;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class WorkerController {

    private final WorkerService service;

    public WorkerController(WorkerService service) {
        this.service = service;
    }

    @PostMapping("/workers")
    @ResponseStatus(HttpStatus.CREATED)
    public WorkerResponse createWorker(@Valid @RequestBody WorkerRequest request){
        return service.createWorker(request);
    }

    @GetMapping("/sites/{siteId}/workers")
    public List<WorkerResponse> findBySite(@PathVariable("siteId") Long siteId){
        return service.findBySite(siteId);
    }

}
