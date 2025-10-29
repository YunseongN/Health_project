package com.fitmatch.api.dto;

import java.time.LocalDate;
import java.util.List;

public record PlanWeekDto(Long id, LocalDate weekStartDate, String note, List<PlanDayDto> days) {}
