package com.sp.siteledger.worker;

import com.sp.siteledger.site.Site;
import com.sp.siteledger.site.SiteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class WorkerService {

    private final WorkerRepository repository;
    private final SiteService siteService;

    public WorkerService(WorkerRepository repository, SiteService siteService) {
        this.repository = repository;
        this.siteService = siteService;
    }

    public WorkerResponse createWorker(WorkerRequest request){

        Site site = siteService.findById(request.siteId());

        Worker worker = new Worker();
        worker.setName(request.name());
        worker.setPhone(request.phone());
        worker.setDailyWage(request.dailyWage());
        worker.setSite(site);
        return WorkerResponse.from(repository.save(worker));
    }

    public List<WorkerResponse> findBySite(Long siteId){

        siteService.findById(siteId);
        return repository.findBySiteId(siteId).stream()
                .map(WorkerResponse::from)
                .toList();

    }
}
