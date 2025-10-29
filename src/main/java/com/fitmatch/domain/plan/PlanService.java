package com.fitmatch.domain.plan;

import java.time.LocalDate;
import java.util.List;

public interface PlanService {
    Long createWeek(Long matchId, LocalDate weekStartDate, String note);
    Long createDay(Long weekId, LocalDate date);
    Long addItem(Long dayId, PlanItem.Type type, String title, String desc, Integer kcal, String targetJson);
    void setDayStatus(Long dayId, PlanDay.Status status);
    void checkItem(Long itemId, Long userId, boolean checked);
    List<com.fitmatch.api.dto.PlanWeekDto> getWeeks(Long matchId, String month);
}
