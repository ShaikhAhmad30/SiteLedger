package com.sp.siteledger.worker;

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

}
