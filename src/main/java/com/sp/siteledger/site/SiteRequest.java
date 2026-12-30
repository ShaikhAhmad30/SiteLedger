package com.sp.siteledger.site;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record SiteRequest(@NotBlank String name,
                          @NotBlank String location,
                          @NotNull LocalDate startDate,
                          SiteStatus status){
}
