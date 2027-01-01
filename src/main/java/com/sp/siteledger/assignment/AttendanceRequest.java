package com.sp.siteledger.assignment;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record AttendanceRequest(@NotNull AttendanceStatus status,
                                @PositiveOrZero BigDecimal extraPay) {

}
