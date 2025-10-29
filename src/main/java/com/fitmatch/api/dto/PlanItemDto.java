package com.fitmatch.api.dto;

public record PlanItemDto(Long id, String type, String title, String description, Integer kcal, String targetJson, Boolean checked) {}
