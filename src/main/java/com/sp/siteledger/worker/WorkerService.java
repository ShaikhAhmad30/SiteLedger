package com.sp.siteledger.worker;

import com.sp.siteledger.comman.NotFoundException;
import com.sp.siteledger.site.Site;
import com.sp.siteledger.site.SiteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class WorkerService {

    private final WorkerRepository repository;
    public WorkerService(WorkerRepository repository) {
        this.repository = repository;
    }

    public WorkerResponse createWorker(WorkerRequest request){
        Worker worker = new Worker();
        worker.setName(request.name());
        worker.setPhone(request.phone());
        worker.setDailyWage(request.dailyWage());
        return WorkerResponse.from(repository.save(worker));
    }

    public List<WorkerResponse> findAll(){
        return  repository.findAll().stream()
                .map(WorkerResponse::from)
                .toList();
    }

    public WorkerResponse updateWorker(Long id, WorkerRequest request){
        Worker worker = repository.findById(id).orElseThrow(() -> new NotFoundException("Worker Not Found: "+id));

        worker.setName(request.name());
        worker.setPhone(request.phone());
        worker.setDailyWage(request.dailyWage());
        return WorkerResponse.from(worker);
    }
}
