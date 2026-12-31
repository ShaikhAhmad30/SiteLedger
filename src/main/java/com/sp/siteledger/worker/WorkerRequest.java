package com.sp.siteledger.worker;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record WorkerRequest(
        @NotBlank String name,
        String phone,
        @NotNull @Positive BigDecimal dailyWage,
        @NotNull Long siteId
        ) {
}
