package com.sp.siteledger.assignment;

import com.sp.siteledger.comman.NotFoundException;
import com.sp.siteledger.site.Site;
import com.sp.siteledger.site.SiteService;
import com.sp.siteledger.site.SiteStatus;
import com.sp.siteledger.worker.Worker;
import com.sp.siteledger.worker.WorkerRepository;
import com.sp.siteledger.worker.WorkerResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class AssignmentService {

    private final AssignmentRepository repository;
    private final WorkerRepository workers;
    private final SiteService sites;

    public AssignmentService(AssignmentRepository repository, WorkerRepository workers, SiteService sites) {
        this.repository = repository;
        this.workers = workers;
        this.sites = sites;
    }

    public void assignWorker(Long siteId, LocalDate date, List<Long> workerIds){

        Site site = sites.findById(siteId);
        if(site.getStatus() != SiteStatus.ACTIVE){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Site is not active");
        }
        for(Long workerId : workerIds){
            Worker worker = workers.findById(workerId)
                    .orElseThrow(() -> new NotFoundException("Worker Not found: "+ workerId));

            Assignment a = repository.findByWorkerIdAndWorkDate(workerId, date).
                    orElseGet(Assignment::new);
            if(a.getStatus() != null && !a.getSite().getId().equals(siteId)){
                throw  new ResponseStatusException(HttpStatus.CONFLICT, "Attendance already marked at another site");
            }
            a.setWorker(worker);
            a.setSite(site);
            a.setWorkDate(date);
            repository.save(a);
        }
    }


    public List<WorkerResponse> find(Long siteId, LocalDate date){
        sites.findById(siteId);
        return  repository.findBySiteIdAndWorkDate(siteId, date)
                .stream()
                .map(a -> WorkerResponse.from(a.getWorker()))
                .toList();
    }
}
