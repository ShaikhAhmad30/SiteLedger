package com.sp.siteledger.worker;

import com.sp.siteledger.site.Site;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "Workers")
public class Worker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String phone;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal dailyWage;

    @Column(nullable = false)
    private boolean active;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "site_id", nullable = false)
    private Site site;


    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getPhone() {return phone;}
    public void setPhone(String phone) {this.phone = phone;}

    public BigDecimal getDailyWage() {return dailyWage;}
    public void setDailyWage(BigDecimal dailyWage) {this.dailyWage = dailyWage;}

    public boolean isActive() {return active;}
    public void setActive(boolean active) {this.active = active;}

    public Site getSite() {return site;}
    public void setSite(Site site) {this.site = site;}
}
