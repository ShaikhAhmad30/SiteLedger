package com.sp.siteledger.worker;

import java.math.BigDecimal;

public record WorkerResponse(
        Long id,
        String name,
        String phone,
        BigDecimal dailyWage,
        boolean active,
        Long siteId
) {
    public static  WorkerResponse from(Worker w){
        return new WorkerResponse(w.getId(),
                w.getName(),
                w.getPhone(),
                w.getDailyWage(),
                w.isActive(),
                w.getSite().getId());
    }
}
