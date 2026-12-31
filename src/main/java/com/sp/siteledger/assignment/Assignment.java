package com.sp.siteledger.assignment;

import com.sp.siteledger.site.Site;
import com.sp.siteledger.worker.Worker;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "assignments",
uniqueConstraints = @UniqueConstraint(columnNames = {"worker_id", "work_date"}))
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Worker worker;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Site site;

    @Column(name = "work_date", nullable = false)
    private LocalDate workDate;


    public Worker getWorker() {return worker;}
    public void setWorker(Worker worker) {this.worker = worker;}
    public void setSite(Site site) {this.site = site;}
    public void setWorkDate(LocalDate workDate) {this.workDate = workDate;}
}
