package com.sp.siteledger.site;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sites")
public class SiteController {

    private final SiteService service;

    public SiteController(SiteService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Site createSite(@Valid @RequestBody SiteRequest request){
        return service.createSite(request);
    }

    @GetMapping
    public List<Site> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public  Site findById(@PathVariable("id") Long id){
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Site updateSite(@PathVariable("id") Long id, @Valid @RequestBody SiteRequest request){
        return service.updateSite(id, request);
    }

    @DeleteMapping("/{id}/close")
    public Site closeSite(@PathVariable("id") Long id){
        return service.closeSite(id);
    }
}
