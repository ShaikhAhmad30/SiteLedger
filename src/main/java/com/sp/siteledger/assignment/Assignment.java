package com.sp.siteledger.assignment;

import com.sp.siteledger.site.Site;
import com.sp.siteledger.worker.Worker;
import jakarta.persistence.*;

import java.math.BigDecimal;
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

    @Enumerated(EnumType.STRING)
    private AttendanceStatus status;

    private BigDecimal extraPay;
    private BigDecimal earned;


    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public Worker getWorker() {return worker;}
    public void setWorker(Worker worker) {this.worker = worker;}

    public Site getSite(){return site;}
    public void setSite(Site site) {this.site = site;}

    public LocalDate getWorkDate() {return workDate;}
    public void setWorkDate(LocalDate workDate) {this.workDate = workDate;}

    public AttendanceStatus getStatus() {
        return status;
    }

    public void setStatus(AttendanceStatus status) {
        this.status = status;
    }

    public BigDecimal getExtraPay() {
        return extraPay;
    }

    public void setExtraPay(BigDecimal extraPay) {
        this.extraPay = extraPay;
    }

    public BigDecimal getEarned() {
        return earned;
    }

    public void setEarned(BigDecimal earned) {
        this.earned = earned;
    }


    public void mark(AttendanceStatus status, BigDecimal extraPay){
        this.status = status;
        this.extraPay = extraPay == null ? BigDecimal.ZERO : extraPay;

        BigDecimal wage = switch (status){
            case PRESENT -> worker.getDailyWage();
            case HALF_DAY -> worker.getDailyWage().divide(BigDecimal.valueOf(2));
            case ABSENT -> BigDecimal.ZERO;
        };
       this.earned = wage.add(this.extraPay);
    }
}
