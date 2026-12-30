package com.sp.siteledger.site;

import com.sp.siteledger.comman.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;



@Service
@Transactional
public class SiteService {

    private final SiteRepository repository;

    public SiteService(SiteRepository repository) {
        this.repository = repository;
    }

    public Site createSite(SiteRequest request){
        Site site = new Site();
        apply(site, request);
        return repository.save(site);
    }

    public List<Site> findAll(){
        return repository.findAll();
    }

    public Site findById(Long id){
        return repository.findById(id).orElseThrow(()-> new NotFoundException("Site not found: "+ id));
    }

    public Site updateSite(Long id, SiteRequest request){
        Site site = findById(id);
        apply(site, request);
        return site;
    }
    public Site closeSite(Long id){
        Site site = findById(id);
        site.setStatus(SiteStatus.COMPLETED);
        return site;
    }

    private void apply(Site site, SiteRequest request){
        site.setName(request.name());
        site.setLocation(request.location());
        site.setStartDate(request.startDate());
        if(request.status() != null){
            site.setStatus(request.status());
        }

    }
}
