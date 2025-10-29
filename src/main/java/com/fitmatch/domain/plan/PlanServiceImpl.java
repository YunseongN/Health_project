package com.fitmatch.domain.plan;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Collections;

@Service
public class PlanServiceImpl implements PlanService {
    @Override
    public Long createWeek(Long matchId, LocalDate weekStartDate, String note) {
        throw new UnsupportedOperationException("Implement createWeek");
    }
    @Override
    public Long createDay(Long weekId, LocalDate date) {
        throw new UnsupportedOperationException("Implement createDay");
    }
    @Override
    public Long addItem(Long dayId, PlanItem.Type type, String title, String desc, Integer kcal, String targetJson) {
        throw new UnsupportedOperationException("Implement addItem");
    }
    @Override
    public void setDayStatus(Long dayId, PlanDay.Status status) {
        throw new UnsupportedOperationException("Implement setDayStatus");
    }
    @Override
    public void checkItem(Long itemId, Long userId, boolean checked) {
        throw new UnsupportedOperationException("Implement checkItem");
    }
    @Override
    public List<com.fitmatch.api.dto.PlanWeekDto> getWeeks(Long matchId, String month) {
        return Collections.emptyList();
    }
}
