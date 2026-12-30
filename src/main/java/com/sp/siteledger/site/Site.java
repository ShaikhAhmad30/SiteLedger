package com.sp.siteledger.site;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "sites")
public class Site {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private LocalDate startDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SiteStatus status = SiteStatus.ACTIVE;


    public Long getId() {return id;}
    public String getName() {return name;}
    public String getLocation() {return location;}
    public LocalDate getStartDate() {return startDate;}
    public SiteStatus getStatus() {return status;}


    public void setId(Long id) {this.id = id;}
    public void setName(String name) {this.name = name;}
    public void setLocation(String location) {this.location = location;}
    public void setStartDate(LocalDate startDate) {this.startDate = startDate;}
    public void setStatus(SiteStatus status) {this.status = status;}
}
