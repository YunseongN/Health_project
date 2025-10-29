package com.fitmatch.api.dto;

import java.time.LocalDate;
import java.util.List;

public record PlanDayDto(Long id, LocalDate date, String status, String color, List<PlanItemDto> items) {}
